#include <functional>
#include <iostream>
#include <vector>
#include <queue>
#include <set>
using namespace std;

/*
===========================================================
QUESTION: CORPORATE RESTRUCTURING

There are N employees in a company, numbered from 1 to N.

For each employee i (1-indexed), you are given arr[i-1] = {P[i], C[i]}:
  - P[i] = direct supervisor of employee i (-1 if CEO/root)
  - C[i] = compliance status:
           0 -> COMPLIANT     (Good — NEVER removed, blocks their boss)
           1 -> NON-COMPLIANT (Bad  — CAN be removed)

Rules:
1. A NON-COMPLIANT (1) employee can be removed ONLY if they
   have ZERO COMPLIANT (0) direct subordinates.
2. If multiple employees can be removed at the same time,
   always remove the one with the SMALLEST ID first.
3. When employee x is removed, all of x's direct subordinates
   become direct subordinates of x's supervisor (P[x]).
4. COMPLIANT (0) employees are NEVER removed.
5. Repeat until no more employees can be removed.

Return a vector containing the IDs of removed employees
in the exact order they are removed. Return {} if none.
===========================================================
*/


// ========================================================
//                 IMPLEMENT YOUR SOLUTION
// ========================================================

vector<int> solve(int n, vector<vector<int>>& arr) {
    // Write your code here
    // //remove 1 wale
    // 
    vector<int> parent(n+1,0);
    vector<int> complaint(n+1,0);
    vector<vector<int>> children(n+1);
    for(int i = 1 ; i <= n ; i++){
        parent[i] = arr[i-1][0];
        complaint[i] = arr[i-1][1];

        if(parent[i]!=-1){
            children[parent[i]].push_back(i);
        }
    }

    vector<int> direct(n+1,0); //non removable

    for(int i = 1 ;i <= n ; i++){
        if(complaint[i] == 0){
            int p = parent[i];
            if(p!=-1){
                direct[p]++;
            }
        }
    }

    priority_queue<int,vector<int>,greater<int>> pq;

    for(int i = 1; i <= n ; i++){
        if(complaint[i] == 1 && direct[i] == 0) pq.push(i) ;
    }

    vector<int> res;
    set<int> visited;

    while(!pq.empty()){
        int node = pq.top();
        pq.pop();

        if(visited.count(node)) continue;

        visited.insert(node);
        res.push_back(node);

        int p = parent[node];
        for(int child : children[node]){

            if(visited.count(child)) continue;

            if(p!=-1){
                children[p].push_back(child);

                if(complaint[child]== 0) direct[p]++;
            }
        }

        children[node].clear();

        if(p!=-1 && !visited.count(p) && direct[p] == 0 && complaint[p] == 1) pq.push(p);
    }
    return res;
}


// ========================================================
//                       TEST RUNNER
// ========================================================

int main() {
    vector<vector<vector<int>>> tests = {
        // TEST CASE 1: Chain of non-compliant employees
        // 4(0) -> 3(0) -> 2(1) -> 1(1)
        // Both 1 and 2 have no compliant children; remove smallest ID first.
        // Expected: 1 2
        {
            {2, 1},
            {3, 1},
            {4, 0},
            {-1, 0}
        },

        // TEST CASE 2: Multiple branches
        // 2(0) -> {1(1), 3(0), 4(1)}, 3(0) -> {5(1)}
        // Expected: 1 4 5
        {
            {2, 1},
            {-1, 0},
            {2, 0},
            {2, 1},
            {3, 1}
        },

        // TEST CASE 3: All compliant (nobody can be removed)
        // Expected: empty
        {
            {-1, 0},
            {1, 0},
            {2, 0}
        },

        // TEST CASE 4: Non-compliant boss blocked by a compliant child
        // 1(0) -> {2(1), 3(1)}, 2(1) -> {4(0)}
        // Employee 2 is blocked by compliant child 4, so only 3 is removed.
        // Expected: 3
        {
            {-1, 0},
            {1, 1},
            {1, 1},
            {2, 0}
        },

        // TEST CASE 5: Edge case — CEO is non-compliant with no compliant children
        // 1(1) -> {2(1), 3(1)}
        // Expected: 1 2 3
        {
            {-1, 1},
            {1, 1},
            {1, 1}
        }
    };

    vector<vector<int>> expected = {
        {1, 2},
        {1, 4, 5},
        {},
        {3},
        {1, 2, 3}
    };

    for (int tc = 0; tc < tests.size(); tc++) {
        int n = tests[tc].size();
        vector<int> result = solve(n, tests[tc]);

        cout << "Test Case " << tc + 1 << ": ";
        if (result == expected[tc]) {
            cout << "PASS\n";
        } else {
            cout << "FAIL\n";
            cout << "Expected: ";
            if (expected[tc].empty()) cout << "empty";
            else for (int x : expected[tc]) cout << x << " ";

            cout << "\nGot:      ";
            if (result.empty()) cout << "empty";
            else for (int x : result) cout << x << " ";
            cout << "\n";
        }
        cout << "-----------------------------\n";
    }

    return 0;
}