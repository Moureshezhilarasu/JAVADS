public class AVLTree {
    private static class Node {
        int key, height;
        Node left, right;

        Node(int key) {
            this.key = key;
            this.height = 1;
        }
    }

    private Node root;

    // Public insert
    public void insert(int key) {
        root = insert(root, key);
    }

    private Node insert(Node node, int key) {
        if (node == null) return new Node(key);

        if (key < node.key) node.left = insert(node.left, key);
        else if (key > node.key) node.right = insert(node.right, key);
        else return node; // duplicate keys ignored

        updateHeight(node);
        int balance = getBalance(node);

        // Left Left
        if (balance > 1 && key < node.left.key) return rotateRight(node);

        // Right Right
        if (balance < -1 && key > node.right.key) return rotateLeft(node);

        // Left Right
        if (balance > 1 && key > node.left.key) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // Right Left
        if (balance < -1 && key < node.right.key) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    private void updateHeight(Node n) {
        n.height = 1 + Math.max(height(n.left), height(n.right));
    }

    private int height(Node n) {
        return n == null ? 0 : n.height;
    }

    private int getBalance(Node n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // rotate
        x.right = y;
        y.left = T2;

        // update heights
        updateHeight(y);
        updateHeight(x);

        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // rotate
        y.left = x;
        x.right = T2;

        // update heights
        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // Search
    public boolean contains(int key) {
        return contains(root, key);
    }

    private boolean contains(Node node, int key) {
        if (node == null) return false;
        if (key == node.key) return true;
        return key < node.key ? contains(node.left, key) : contains(node.right, key);
    }

    // Inorder traversal (sorted)
    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.key + " ");
        inorder(node.right);
    }

    // Pretty-print tree structure (rotated 90 degrees)
    public void printStructure() {
        printStructure(root, "", true);
    }

    private void printStructure(Node node, String prefix, boolean isTail) {
        if (node == null) return;
        System.out.println(prefix + (isTail ? "└── " : "├── ") + node.key + " (h=" + node.height + ")");
        if (node.left != null || node.right != null) {
            if (node.left != null) printStructure(node.left, prefix + (isTail ? "    " : "│   "), node.right == null);
            if (node.right != null) printStructure(node.right, prefix + (isTail ? "    " : "│   "), true);
        }
    }
}
