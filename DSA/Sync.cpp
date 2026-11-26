#include <iostream>
#include <string>
#include <unordered_map>
#include <utility>
#include <vector>

class Order {
public:
    std::string status;
    int amount;

    Order(std::string s = "", int a = 0)
        : status(std::move(s)), amount(a) {}
};

class ExprNode {
public:
    std::string type;   // "AND", "OR", or "COND"
    ExprNode* left = nullptr;
    ExprNode* right = nullptr;

    // Leaf condition fields
    std::string field;  // "status" or "amount"
    std::string op;     // "==", "!=", ">", ">=", "<", "<="
    std::string strVal;
    int intVal = 0;

    // Constructor for AND / OR internal nodes
    ExprNode(std::string t, ExprNode* l, ExprNode* r)
        : type(std::move(t)), left(l), right(r) {}

    // Constructor for string leaf condition (e.g., status == "PENDING")
    ExprNode(std::string f, std::string o, std::string val)
        : type("COND"), field(std::move(f)), op(std::move(o)), strVal(std::move(val)) {}

    // Constructor for integer leaf condition (e.g., amount > 500)
    ExprNode(std::string f, std::string o, int val)
        : type("COND"), field(std::move(f)), op(std::move(o)), intVal(val) {}
};

class SyncEngine {
private:
    std::unordered_map<std::string, Order> orders;
    std::unordered_map<std::string, ExprNode*> clients;

    bool evaluate(ExprNode* node, const Order& row) const {
        if (node->type == "AND") {
            return evaluate(node->left, row) && evaluate(node->right, row);
        }
        if (node->type == "OR") {
            return evaluate(node->left, row) || evaluate(node->right, row);
        }

        // Leaf condition ("COND")
        if (node->field == "status") {
            if (node->op == "==") return row.status == node->strVal;
            if (node->op == "!=") return row.status != node->strVal;
        } else if (node->field == "amount") {
            if (node->op == "==") return row.amount == node->intVal;
            if (node->op == "!=") return row.amount != node->intVal;
            if (node->op == ">")  return row.amount >  node->intVal;
            if (node->op == ">=") return row.amount >= node->intVal;
            if (node->op == "<")  return row.amount <  node->intVal;
            if (node->op == "<=") return row.amount <= node->intVal;
        }
        return false;
    }

public:
    void subscribe(const std::string& clientId, ExprNode* query) {
        clients[clientId] = query;
    }

    std::vector<std::string> insertRow(const std::string& id, const Order& newRow) {
        orders[id] = newRow;
        std::vector<std::string> res;
        for (const auto& [clientId, query] : clients) {
            if (evaluate(query, newRow)) {
                res.push_back(clientId);
            }
        }
        return res;
    }

    std::vector<std::string> deleteRow(const std::string& id) {
        Order oldRow = orders[id];
        orders.erase(id);
        std::vector<std::string> res;
        for (const auto& [clientId, query] : clients) {
            if (evaluate(query, oldRow)) {
                res.push_back(clientId);
            }
        }
        return res;
    }

    std::vector<std::string> updateRow(const std::string& id, const Order& newRow) {
        Order oldRow = orders[id];
        orders[id] = newRow;
        std::vector<std::string> res;
        for (const auto& [clientId, query] : clients) {
            if (evaluate(query, oldRow) || evaluate(query, newRow)) {
                res.push_back(clientId);
            }
        }
        return res;
    }
};

int main() {
    SyncEngine engine;

    // Client A: status == "PENDING" AND amount > 500
    ExprNode c1("status", "==", "PENDING");
    ExprNode c2("amount", ">", 500);
    ExprNode queryA("AND", &c1, &c2);

    // Client B: status == "CANCELLED" OR amount >= 1000
    ExprNode c3("status", "==", "CANCELLED");
    ExprNode c4("amount", ">=", 1000);
    ExprNode queryB("OR", &c3, &c4);

    engine.subscribe("Client A", &queryA);
    engine.subscribe("Client B", &queryB);

    auto print = [](const std::string& label, const std::vector<std::string>& v) {
        std::cout << label << ": ";
        for (const auto& s : v) std::cout << s << " ";
        std::cout << "\n";
    };

    print("1. Insert", engine.insertRow("o1", Order("PENDING", 600)));    // Client A
    print("2. Update", engine.updateRow("o1", Order("SHIPPED", 600)));    // Client A
    print("3. Update", engine.updateRow("o1", Order("SHIPPED", 1200)));   // Client B
    print("4. Delete", engine.deleteRow("o1"));                           // Client B

    return 0;
}