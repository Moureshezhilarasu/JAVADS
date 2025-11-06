public class RBTree {
    private static final boolean RED = true;
    private static final boolean BLACK = false;

    private static class Node {
        int key;
        Node left, right, parent;
        boolean color; // RED = true, BLACK = false

        Node(int key, boolean color, Node parent) {
            this.key = key;
            this.color = color;
            this.parent = parent;
        }
    }

    private Node root;

    // Public insert
    public void insert(int key) {
        Node newNode = bstInsert(key);
        fixInsert(newNode);
    }

    // Standard BST insert (returns inserted node)
    private Node bstInsert(int key) {
        if (root == null) {
            root = new Node(key, BLACK, null); // root must be black
            return root;
        }

        Node current = root;
        Node parent = null;
        while (current != null) {
            parent = current;
            if (key < current.key) current = current.left;
            else if (key > current.key) current = current.right;
            else return current; // duplicate, return existing node
        }

        Node node = new Node(key, RED, parent);
        if (key < parent.key) parent.left = node;
        else parent.right = node;
        return node;
    }

    private void fixInsert(Node z) {
        if (z == root) { z.color = BLACK; return; }

        while (z != root && colorOf(parentOf(z)) == RED) {
            Node p = parentOf(z);
            Node g = parentOf(p);
            if (p == g.left) {
                Node y = g.right; // uncle
                if (colorOf(y) == RED) {
                    setColor(p, BLACK);
                    setColor(y, BLACK);
                    setColor(g, RED);
                    z = g;
                } else {
                    if (z == p.right) {
                        z = p;
                        rotateLeft(z);
                        p = parentOf(z);
                        g = parentOf(p);
                    }
                    setColor(p, BLACK);
                    setColor(g, RED);
                    rotateRight(g);
                }
            } else {
                Node y = g.left; // uncle
                if (colorOf(y) == RED) {
                    setColor(p, BLACK);
                    setColor(y, BLACK);
                    setColor(g, RED);
                    z = g;
                } else {
                    if (z == p.left) {
                        z = p;
                        rotateRight(z);
                        p = parentOf(z);
                        g = parentOf(p);
                    }
                    setColor(p, BLACK);
                    setColor(g, RED);
                    rotateLeft(g);
                }
            }
        }
        root.color = BLACK;
    }

    // Rotations
    private void rotateLeft(Node x) {
        if (x == null) return;
        Node y = x.right;
        if (y == null) return;

        x.right = y.left;
        if (y.left != null) y.left.parent = x;

        y.parent = x.parent;
        if (x.parent == null) root = y;
        else if (x == x.parent.left) x.parent.left = y;
        else x.parent.right = y;

        y.left = x;
        x.parent = y;
    }

    private void rotateRight(Node x) {
        if (x == null) return;
        Node y = x.left;
        if (y == null) return;

        x.left = y.right;
        if (y.right != null) y.right.parent = x;

        y.parent = x.parent;
        if (x.parent == null) root = y;
        else if (x == x.parent.right) x.parent.right = y;
        else x.parent.left = y;

        y.right = x;
        x.parent = y;
    }

    // Helpers for colors and parents
    private static boolean colorOf(Node n) {
        return n == null ? BLACK : n.color;
    }

    private static void setColor(Node n, boolean color) {
        if (n != null) n.color = color;
    }

    private static Node parentOf(Node n) {
        return n == null ? null : n.parent;
    }

    // Search
    public boolean contains(int key) {
        Node cur = root;
        while (cur != null) {
            if (key == cur.key) return true;
            cur = key < cur.key ? cur.left : cur.right;
        }
        return false;
    }

    // Inorder traversal
    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node n) {
        if (n == null) return;
        inorder(n.left);
        System.out.print(n.key + (n.color == RED ? "(R) " : "(B) "));
        inorder(n.right);
    }

    // Pretty-print (rotated)
    public void printStructure() {
        printStructure(root, "", true);
    }

    private void printStructure(Node node, String prefix, boolean isTail) {
        if (node == null) return;
        System.out.println(prefix + (isTail ? "└── " : "├── ") + node.key + (node.color == RED ? "(R)" : "(B)"));
        if (node.left != null || node.right != null) {
            if (node.left != null) printStructure(node.left, prefix + (isTail ? "    " : "│   "), node.right == null);
            if (node.right != null) printStructure(node.right, prefix + (isTail ? "    " : "│   "), true);
        }
    }
}
