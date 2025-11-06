public class BTree {
    // A B-Tree node
    private static class Node {
        int[] keys;     // Keys stored in node
        Node[] children;// Child node references
        int n;         // Current number of keys
        boolean leaf;  // Is this a leaf node?
        final int t;   // Minimum degree (defines the range for number of keys)

        public Node(int t, boolean leaf) {
            this.t = t;
            this.leaf = leaf;
            this.keys = new int[2*t - 1];    // A node can have at most 2t-1 keys
            this.children = new Node[2*t];    // A node can have at most 2t children
            this.n = 0;
        }

        // Find the first location greater than or equal to k
        public int findKey(int k) {
            int idx = 0;
            while (idx < n && keys[idx] < k)
                ++idx;
            return idx;
        }
    }

    private Node root;
    private final int t; // Minimum degree

    public BTree(int t) {
        if (t < 2) 
            throw new IllegalArgumentException("Minimum degree must be at least 2");
        this.t = t;
        root = new Node(t, true);
    }

    // Insert a key into the B-Tree
    public void insert(int k) {
        Node r = root;
        if (r.n == 2*t - 1) {
            // Create new root if current root is full
            Node s = new Node(t, false);
            root = s;
            s.children[0] = r;
            splitChild(s, 0);
            insertNonFull(s, k);
        } else {
            insertNonFull(r, k);
        }
    }

    // Insert into a non-full node
    private void insertNonFull(Node x, int k) {
        int i = x.n - 1;

        if (x.leaf) {
            // Insert into leaf node
            while (i >= 0 && k < x.keys[i]) {
                x.keys[i + 1] = x.keys[i];
                i--;
            }
            x.keys[i + 1] = k;
            x.n++;
        } else {
            // Insert into internal node
            while (i >= 0 && k < x.keys[i])
                i--;
            i++;

            if (x.children[i].n == 2*t - 1) {
                splitChild(x, i);
                if (k > x.keys[i])
                    i++;
            }
            insertNonFull(x.children[i], k);
        }
    }

    // Split child y of node x
    private void splitChild(Node x, int i) {
        Node y = x.children[i];
        Node z = new Node(t, y.leaf);
        z.n = t - 1;

        // Copy the last (t-1) keys of y to z
        for (int j = 0; j < t-1; j++)
            z.keys[j] = y.keys[j + t];

        // Copy the last t children of y to z
        if (!y.leaf) {
            for (int j = 0; j < t; j++)
                z.children[j] = y.children[j + t];
        }

        y.n = t - 1;

        // Insert pointer to z into x
        for (int j = x.n; j > i; j--)
            x.children[j + 1] = x.children[j];
        x.children[i + 1] = z;

        // Move middle key to x
        for (int j = x.n-1; j >= i; j--)
            x.keys[j + 1] = x.keys[j];
        x.keys[i] = y.keys[t - 1];
        x.n++;
    }

    // Search for a key
    public boolean search(int k) {
        return search(root, k);
    }

    private boolean search(Node x, int k) {
        int i = 0;
        while (i < x.n && k > x.keys[i])
            i++;

        if (i < x.n && k == x.keys[i])
            return true;

        if (x.leaf)
            return false;

        return search(x.children[i], k);
    }

    // Print the tree level by level
    public void printTree() {
        printNode(root, "", true);
    }

    private void printNode(Node node, String prefix, boolean isTail) {
        StringBuilder sb = new StringBuilder(prefix);
        sb.append(isTail ? "└── " : "├── ");
        
        // Print keys in current node
        sb.append("[");
        for (int i = 0; i < node.n; i++) {
            sb.append(node.keys[i]);
            if (i < node.n - 1) sb.append(", ");
        }
        sb.append("]");
        System.out.println(sb.toString());

        // Print children
        if (!node.leaf) {
            for (int i = 0; i < node.n + 1; i++) {
                printNode(node.children[i], 
                         prefix + (isTail ? "    " : "│   "),
                         i == node.n);
            }
        }
    }

    // Traverse tree in order
    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node node) {
        if (node != null) {
            int i;
            for (i = 0; i < node.n; i++) {
                if (!node.leaf) inorder(node.children[i]);
                System.out.print(node.keys[i] + " ");
            }
            if (!node.leaf) inorder(node.children[i]);
        }
    }
}