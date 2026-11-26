# Hackathon Question: Ticketing System

## Problem Statement

There are $N$ clients (indexed $1$ to $N$), and each client subscribes to write events on a specific database table by registering a filter query.

Each client's filter query is represented as a rooted **expression tree** with $M_i$ nodes (1-indexed, with node $1$ as the root):

- **Internal Nodes (`AND` / `OR`):** Represent logical operators applied to $K$ child nodes.
- **Leaf Nodes (`COND`):** Represent a single column condition of the form `<COLUMN> <OP> <VALUE>`, where `<OP>` is one of `=`, `!=`, `<`, `>`, `<=`, `>=` (values can be integers or strings).

Following the client registrations, $Q$ database write events occur sequentially. Each event is one of three types:

1. **`INSERT <table>`**: A new row is added to `<table>`. Notify a subscribed client if the **new row** satisfies their query.
2. **`DELETE <table>`**: An existing row is removed from `<table>`. Notify a subscribed client if the **deleted row** satisfied their query.
3. **`UPDATE <table>`**: An existing row in `<table>` is modified from an old state (`OLD`) to a new state (`NEW`). Notify a subscribed client if **either the old row or the new row** (or both) satisfies their query.

> [!NOTE]
> - A client is only evaluated for events on the specific table they subscribed to.
> - If multiple clients qualify for an event, output their 1-based client IDs in ascending order, separated by a single space.
> - If no clients qualify, output `-1`.

---

## Input Format

- The first line contains two space-separated integers $N$ and $Q$ — the number of clients and the number of database write events.
- Next, $N$ client specification blocks follow, describing the $i$-th client ($1 \le i \le N$):
  - **Line 1:** A string $T_i$ — the table name client $i$ subscribes to (e.g., `orders`, `payments`).
  - **Line 2:** An integer $M_i$ — the number of nodes in client $i$'s expression tree.
  - **Next $M_i$ lines** (for node $j = 1$ to $M_i$):
    - Either `AND K c_1 c_2 ... c_K` (or `OR K c_1 c_2 ... c_K`), where $K$ is the number of children and $c_1 \dots c_K$ are their 1-based node indices.
    - Or `COND <COLUMN> <OP> <VALUE>`, representing a leaf condition.
- Next, $Q$ event blocks follow, describing each database write event:
  - **`INSERT`:**
    ```text
    INSERT <table> <col_1>=<val_1> <col_2>=<val_2> ...
    ```
  - **`DELETE`:**
    ```text
    DELETE <table> <col_1>=<val_1> <col_2>=<val_2> ...
    ```
  - **`UPDATE`:**
    ```text
    UPDATE <table>
    OLD <col_1>=<val_1> <col_2>=<val_2> ...
    NEW <col_1>=<val_1> <col_2>=<val_2> ...
    ```

---

## Output Format

For each of the $Q$ events, print a single line containing the space-separated 1-based IDs of all clients that must be notified in ascending order. If no client needs to be notified, print `-1`.

---

## Constraints

- $1 \le N \le 10^4$
- $1 \le Q \le 10^4$
- $1 \le M_i \le 15$ (tree depth / root-to-leaf height bounded)
- String values contain no spaces; numeric values fit in a 64-bit signed integer (`long long`).

---

## Sample

### Sample Input

```text
3 4
orders
3
AND 2 2 3
COND AMOUNT > 300
COND STATUS = Delivered
payments
1
COND STATUS = APPROVED
orders
4
OR 3 2 3 4
COND AMOUNT < 200
COND AMOUNT > 500
COND STATUS != Delivered
INSERT orders AMOUNT=600 STATUS=Delivered
UPDATE orders
OLD AMOUNT=400 STATUS=Delivered
NEW AMOUNT=600 STATUS=Pending
DELETE payments AMOUNT=100 STATUS=DECLINED
UPDATE orders
OLD AMOUNT=250 STATUS=Delivered
NEW AMOUNT=300 STATUS=Delivered
```

### Sample Output

```text
1 3
1 3
-1
-1
```

---

## Explanation

### Expression Trees Visualization

<div align="center">

![Client Subscription Expression Trees](./image.png)

*Figure: Visual representation of expression trees registered by Clients 1, 2, and 3.*

</div>

### Client Filter Queries

- **Client 1 (`orders`):** Matches if `AMOUNT > 300 AND STATUS = Delivered`.
- **Client 2 (`payments`):** Matches if `STATUS = APPROVED`.
- **Client 3 (`orders`):** Matches if `AMOUNT < 200 OR AMOUNT > 500 OR STATUS != Delivered`.

---

### Step-by-Step Event Evaluation

1. **Event 1 (`INSERT` on `orders`):**
   - **New row:** `{AMOUNT: 600, STATUS: Delivered}`
   - **Client 1:** `600 > 300` (True) and `Delivered == Delivered` (True) $\to$ **Satisfied**
   - **Client 2:** Subscribed to `payments` $\to$ **Ignored**
   - **Client 3:** `600 > 500` (True) $\to$ **Satisfied**
   - **Output:** `1 3`

2. **Event 2 (`UPDATE` on `orders`):**
   - **`OLD` row:** `{AMOUNT: 400, STATUS: Delivered}` satisfies Client 1.
   - **`NEW` row:** `{AMOUNT: 600, STATUS: Pending}` satisfies Client 3 (`600 > 500` and `Pending != Delivered`).
   - **Client 2:** Subscribed to `payments` $\to$ **Ignored**
   - Since at least one of `OLD` or `NEW` matches for both Client 1 and Client 3, both are notified.
   - **Output:** `1 3`

3. **Event 3 (`DELETE` on `payments`):**
   - **Deleted row:** `{AMOUNT: 100, STATUS: DECLINED}`
   - **Clients 1 & 3:** Subscribed to `orders` $\to$ **Ignored**
   - **Client 2:** `DECLINED == APPROVED` (False) $\to$ **Not Satisfied**
   - **Output:** `-1`

4. **Event 4 (`UPDATE` on `orders`):**
   - **`OLD` row:** `{AMOUNT: 250, STATUS: Delivered}`
   - **`NEW` row:** `{AMOUNT: 300, STATUS: Delivered}`
   - **Client 1:** Neither `250 > 300` nor `300 > 300` is true $\to$ **Not Satisfied**
   - **Client 3:** Neither row satisfies any condition ($200 \le \text{AMOUNT} \le 500$ and `STATUS == Delivered`) $\to$ **Not Satisfied**
   - **Client 2:** Subscribed to `payments` $\to$ **Ignored**
   - **Output:** `-1`
