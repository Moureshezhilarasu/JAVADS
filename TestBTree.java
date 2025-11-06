public class TestBTree {
    public static void main(String[] args) {
        // Create a B-Tree with minimum degree 3
        BTree tree = new BTree(3);

        // Insert some test values
        int[] values = {10, 20, 5, 6, 12, 30, 7, 17, 25, 22, 16, 27, 45, 50, 4};
        System.out.println("Inserting values: ");
        for (int value : values) {
            System.out.print(value + " ");
            tree.insert(value);
        }
        System.out.println("\n");

        // Print tree structure
        System.out.println("B-Tree structure:");
        tree.printTree();
        System.out.println();

        // Print inorder traversal
        System.out.println("Inorder traversal:");
        tree.inorder();
        System.out.println();

        // Test search
        int[] searchTests = {17, 25, 55, 4};
        for (int value : searchTests) {
            System.out.println("Searching for " + value + ": " + 
                             (tree.search(value) ? "Found" : "Not found"));
        }
    }
}