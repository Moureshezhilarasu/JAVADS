public class TestBPlusTree {
    public static void main(String[] args) {
        // Create B+ tree with default order (4)
        BPlusTree tree = new BPlusTree();
        
        // Test insertions
        System.out.println("Inserting key-value pairs...");
        int[][] pairs = {
            {5, 50}, {15, 150}, {25, 250}, {35, 350}, {45, 450},
            {10, 100}, {20, 200}, {30, 300}, {40, 400}, {50, 500},
            {7, 70}, {17, 170}, {27, 270}, {37, 370}, {47, 470}
        };
        
        for (int[] pair : pairs) {
            System.out.printf("Inserting %d:%d%n", pair[0], pair[1]);
            tree.insert(pair[0], pair[1]);
        }
        
        System.out.println("\nB+ Tree structure:");
        tree.printTree();
        
        // Test search
        System.out.println("\nSearch operations:");
        int[] searchKeys = {15, 45, 999};
        for (int key : searchKeys) {
            Integer value = tree.search(key);
            System.out.printf("Search key %d: %s%n", 
                key, value != null ? "Found value " + value : "Not found");
        }
        
        // Test range search
        System.out.println("\nRange search operations:");
        System.out.print("Range [15, 35]: ");
        tree.rangeSearch(15, 35);
        
        System.out.print("Range [0, 10]: ");
        tree.rangeSearch(0, 10);
        
        System.out.print("Range [45, 100]: ");
        tree.rangeSearch(45, 100);
    }
}