package Hashmap_op;
import java.util.LinkedList;
import java.util.Queue;



class TreeExample {
    
    class Node {
        int data;
        Node left, right;

        Node(int value) {
            data = value;
            left = right = null;
        }
    }

    Node root; // Root of tree

    // Insert into BST
    Node insert(Node root, int value) {
        if (root == null) {
            root = new Node(value);
            return root;
        }
        if (value < root.data) {
            root.left = insert(root.left, value);
        } else if (value > root.data) {
            root.right = insert(root.right, value);
        }
        return root;
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }
    void levelOrder(Node root) {
        if (root == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            System.out.print(current.data + " ");

            if (current.left != null) queue.add(current.left);
            if (current.right != null) queue.add(current.right);
        }
    }

    // Main Method
    public static void main(String[] args) {
        TreeExample bst = new TreeExample();

        int[] values = {10, 5, 15, 2, 7, 20};
        for (int val : values) {
            bst.root = bst.insert(bst.root, val);
        }

        System.out.println("Inorder (sorted):");
        bst.inorder(bst.root);

        System.out.println("\nPreorder:");
        bst.preorder(bst.root);

        System.out.println("\nPostorder:");
        bst.postorder(bst.root);

        System.out.println("\nLevel Order:");
        bst.levelOrder(bst.root);
    }
}
