public class BPlusTree {
    private static final int DEFAULT_ORDER = 4;
    
    private Node root;
    private LeafNode firstLeaf;
    private final int order;
    
    // Node types
    private abstract static class Node {
        protected int[] keys;
        protected int numKeys;
        protected final int order;
        protected Node parent;

        Node(int order) {
            this.order = order;
            this.keys = new int[order - 1];
            this.numKeys = 0;
        }

        abstract boolean isLeaf();
    }

    private static class InternalNode extends Node {
        protected Node[] children;

        InternalNode(int order) {
            super(order);
            this.children = new Node[order];
        }

        @Override
        boolean isLeaf() {
            return false;
        }
    }

    private static class LeafNode extends Node {
        private int[] values;      // Values associated with keys
        private LeafNode nextLeaf; // Link to next leaf for range queries

        LeafNode(int order) {
            super(order);
            this.values = new int[order - 1];
            this.nextLeaf = null;
        }

        @Override
        boolean isLeaf() {
            return true;
        }
    }

    public BPlusTree() {
        this(DEFAULT_ORDER);
    }

    public BPlusTree(int order) {
        if (order < 3) {
            throw new IllegalArgumentException("Order must be at least 3");
        }
        this.order = order;
        this.root = new LeafNode(order);
        this.firstLeaf = (LeafNode) root;
    }

    // Insert a key-value pair
    public void insert(int key, int value) {
        // Find leaf node where key should be inserted
        LeafNode leaf = findLeafNode(key);
        
        // Insert into leaf node
        int insertionPoint = 0;
        while (insertionPoint < leaf.numKeys && leaf.keys[insertionPoint] < key) {
            insertionPoint++;
        }
        
        // Shift existing keys and values right
        for (int i = leaf.numKeys; i > insertionPoint; i--) {
            leaf.keys[i] = leaf.keys[i - 1];
            leaf.values[i] = leaf.values[i - 1];
        }
        
        // Insert new key and value
        leaf.keys[insertionPoint] = key;
        leaf.values[insertionPoint] = value;
        leaf.numKeys++;
        
        // Split if necessary
        if (leaf.numKeys == order - 1) {
            splitLeafNode(leaf);
        }
    }
    
    // Split a leaf node
    private void splitLeafNode(LeafNode leaf) {
        // Create new leaf
        LeafNode newLeaf = new LeafNode(order);
        int splitPoint = (order - 1) / 2;
        
        // Copy right half to new leaf
        for (int i = splitPoint; i < leaf.numKeys; i++) {
            newLeaf.keys[newLeaf.numKeys] = leaf.keys[i];
            newLeaf.values[newLeaf.numKeys] = leaf.values[i];
            newLeaf.numKeys++;
        }
        
        // Update original leaf
        leaf.numKeys = splitPoint;
        
        // Link the leaves
        newLeaf.nextLeaf = leaf.nextLeaf;
        leaf.nextLeaf = newLeaf;
        
        // Insert parent key
        int parentKey = newLeaf.keys[0];
        insertInParent(leaf, parentKey, newLeaf);
    }
    
    // Split an internal node
    private void splitInternalNode(InternalNode node) {
        InternalNode newNode = new InternalNode(order);
        int midPoint = (node.numKeys) / 2;
        int pushUpKey = node.keys[midPoint];
        
        // Copy keys and children to new node
        for (int i = midPoint + 1; i < node.numKeys; i++) {
            newNode.keys[newNode.numKeys] = node.keys[i];
            newNode.children[newNode.numKeys] = node.children[i];
            newNode.children[newNode.numKeys].parent = newNode;
            newNode.numKeys++;
        }
        newNode.children[newNode.numKeys] = node.children[node.numKeys];
        newNode.children[newNode.numKeys].parent = newNode;
        
        // Update original node
        node.numKeys = midPoint;
        
        // Insert in parent
        insertInParent(node, pushUpKey, newNode);
    }
    
    // Insert in parent after splitting
    private void insertInParent(Node left, int key, Node right) {
        if (left == root) {
            // Create new root
            InternalNode newRoot = new InternalNode(order);
            newRoot.keys[0] = key;
            newRoot.children[0] = left;
            newRoot.children[1] = right;
            newRoot.numKeys = 1;
            root = newRoot;
            left.parent = newRoot;
            right.parent = newRoot;
            return;
        }
        
        // Find insertion point in parent
        InternalNode parent = (InternalNode) left.parent;
        int insertionPoint = 0;
        while (insertionPoint < parent.numKeys && parent.keys[insertionPoint] < key) {
            insertionPoint++;
        }
        
        // Shift existing keys and children right
        for (int i = parent.numKeys; i > insertionPoint; i--) {
            parent.keys[i] = parent.keys[i - 1];
            parent.children[i + 1] = parent.children[i];
        }
        
        // Insert new key and child
        parent.keys[insertionPoint] = key;
        parent.children[insertionPoint + 1] = right;
        parent.numKeys++;
        right.parent = parent;
        
        // Split if necessary
        if (parent.numKeys == order - 1) {
            splitInternalNode(parent);
        }
    }
    
    // Find leaf node where key should be located
    private LeafNode findLeafNode(int key) {
        Node current = root;
        while (!current.isLeaf()) {
            InternalNode internal = (InternalNode) current;
            int i = 0;
            while (i < internal.numKeys && key >= internal.keys[i]) {
                i++;
            }
            current = internal.children[i];
        }
        return (LeafNode) current;
    }

    // Search for a specific key
    public Integer search(int key) {
        LeafNode leaf = findLeafNode(key);
        for (int i = 0; i < leaf.numKeys; i++) {
            if (leaf.keys[i] == key) {
                return leaf.values[i];
            }
        }
        return null;
    }

    // Range search (inclusive)
    public void rangeSearch(int start, int end) {
        LeafNode leaf = findLeafNode(start);
        boolean found = false;
        
        while (leaf != null) {
            for (int i = 0; i < leaf.numKeys; i++) {
                if (leaf.keys[i] >= start && leaf.keys[i] <= end) {
                    System.out.print(leaf.keys[i] + ":" + leaf.values[i] + " ");
                    found = true;
                }
                if (leaf.keys[i] > end) {
                    if (!found) {
                        System.out.println("No keys found in range");
                    }
                    return;
                }
            }
            leaf = leaf.nextLeaf;
        }
        if (!found) {
            System.out.println("No keys found in range");
        } else {
            System.out.println();
        }
    }

    // Print tree structure
    public void printTree() {
        printNode(root, "", true);
    }

    private void printNode(Node node, String prefix, boolean isTail) {
        System.out.print(prefix + (isTail ? "└── " : "├── "));
        
        if (node.isLeaf()) {
            LeafNode leaf = (LeafNode) node;
            System.out.print("Leaf [");
            for (int i = 0; i < leaf.numKeys; i++) {
                System.out.print(leaf.keys[i] + ":" + leaf.values[i]);
                if (i < leaf.numKeys - 1) System.out.print(", ");
            }
            System.out.println("]");
        } else {
            InternalNode internal = (InternalNode) node;
            System.out.print("Internal [");
            for (int i = 0; i < internal.numKeys; i++) {
                System.out.print(internal.keys[i]);
                if (i < internal.numKeys - 1) System.out.print(", ");
            }
            System.out.println("]");
            
            for (int i = 0; i < internal.numKeys + 1; i++) {
                printNode(internal.children[i], 
                    prefix + (isTail ? "    " : "│   "), 
                    i == internal.numKeys);
            }
        }
    }
}