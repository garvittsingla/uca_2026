
import java.util.*;

public class bstToDll{

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

    // Build BST
    static Node insert(Node root, int val) {
        if (root == null) {
            return new Node(val);
        }

        if (val < root.data) {
            root.left = insert(root.left, val);
        } else if (val > root.data) {
            root.right = insert(root.right, val);
        }

        return root;
    }

    // Print DLL (forward: left -> right)
    static void printDLL(Node head) {
        Node curr = head;

        System.out.print("Forward: ");
        Node tail = null;

        while (curr != null) {
            System.out.print(curr.data + " ");
            tail = curr;
            curr = curr.right;
        }

        System.out.println();

        System.out.print("Backward: ");
        curr = tail;

        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.left;
        }

        System.out.println();
    }

    static Node[] helper(Node root) {
        if (root == null) {
            return new Node[]{null, null};
        }
    
        Node[] res = new Node[2];

        if(root.left!=null){
            Node[] lr = helper(root.left);
            Node prev = lr[1];
            prev.right = root;
            root.left = prev;
            res[0] = lr[0];
        }else res[0] = root;

        if(root.right != null){
            Node[] rr = helper(root.right);
            Node next = rr[0];
            next.left = root;
            root.right = next;
            res[1] = rr[1];
            
        }else res[1] = root;
        return res;
    }
    // TODO: Implement your BST to DLL conversion here
    static Node convertToDLL(Node root) {
        
        return helper(root)[0];
    }

    static void runTest(String name, int[] values) {
        Node root = null;

        for (int val : values) {
            root = insert(root, val);
        }

        System.out.println("\n" + name);

        Node head = convertToDLL(root);

        if (head == null) {
            System.out.println("DLL is empty");
        } else {
            printDLL(head);
        }
    }

    public static void main(String[] args) {

        // Test 1: Normal BST
        runTest("Test 1: Normal BST",
                new int[]{10, 5, 15, 2, 7, 12, 20});

        // Test 2: Single node
        runTest("Test 2: Single Node",
                new int[]{10});

        // Test 3: Left-skewed BST
        runTest("Test 3: Left Skewed",
                new int[]{50, 40, 30, 20, 10});

        // Test 4: Right-skewed BST
        runTest("Test 4: Right Skewed",
                new int[]{10, 20, 30, 40, 50});

        // Test 5: Empty BST
        runTest("Test 5: Empty BST",
                new int[]{});

        // Test 6: Larger BST
        runTest("Test 6: Larger BST",
                new int[]{25, 15, 35, 10, 20, 30, 40, 5, 12, 18, 22});
    }
}
