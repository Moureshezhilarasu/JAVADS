public class Main {
    // Node class for Binary Search Tree
    static class Node {
        int data;
        Node left, right;

        public Node(int data) {
            this.data = data;
            left = right = null;
        }
    }

    // Binary Search Tree class
    static class BinarySearchTree {
        Node root;

        public BinarySearchTree() {
            root = null;
        }

        // Insert a new key
        public void insert(int key) {
            root = insertRec(root, key);
        }

        private Node insertRec(Node root, int key) {
            if (root == null) {
                root = new Node(key);
                return root;
            }

            if (key < root.data)
                root.left = insertRec(root.left, key);
            else if (key > root.data)
                root.right = insertRec(root.right, key);

            return root;
        }

        // Inorder traversal
        public void inorder() {
            inorderRec(root);
        }

        private void inorderRec(Node root) {
            if (root != null) {
                inorderRec(root.left);
                System.out.print(root.data + " ");
                inorderRec(root.right);
            }
        }

        // Search a key
        public boolean search(int key) {
            return searchRec(root, key);
        }

        private boolean searchRec(Node root, int key) {
            if (root == null || root.data == key)
                return root != null;

            if (key < root.data)
                return searchRec(root.left, key);

            return searchRec(root.right, key);
        }
    }

    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();

        // Insert some values
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        System.out.println("Inorder traversal of the Binary Search Tree:");
        tree.inorder();
        System.out.println();

        // Search for values
        System.out.println("Searching for 40: " + tree.search(40));
        System.out.println("Searching for 90: " + tree.search(90));
    }
}