public class TestRB {
    public static void main(String[] args) {
        RBTree tree = new RBTree();
        int[] vals = {50, 30, 70, 20, 40, 60, 80, 10, 5, 65, 75, 85};
        for (int v : vals) tree.insert(v);

        System.out.println("Inorder traversal (key(color)):");
        tree.inorder();

        System.out.println("\nTree structure:");
        tree.printStructure();

        System.out.println();
        System.out.println("Search 65: " + tree.contains(65));
        System.out.println("Search 999: " + tree.contains(999));
    }
}
