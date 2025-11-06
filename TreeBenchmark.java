public class TreeBenchmark {
    private static final int WARMUP_ITERATIONS = 5;
    private static final int TEST_ITERATIONS = 10;
    private static final int[] DATASET_SIZES = {1000, 10000, 100000};

    private static long measureTime(Runnable operation) {
        long startTime = System.nanoTime();
        operation.run();
        return System.nanoTime() - startTime;
    }

    private static int[] generateRandomData(int size) {
        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            data[i] = (int) (Math.random() * size * 10);
        }
        return data;
    }

    private static void benchmarkAVL(int dataSize) {
        System.out.println("\nAVL Tree - Data size: " + dataSize);
        int[] data = generateRandomData(dataSize);
        
        // Warmup
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            AVLTree tree = new AVLTree();
            for (int value : data) tree.insert(value);
        }

        // Actual measurements
        long totalInsertTime = 0;
        long totalSearchTime = 0;

        for (int i = 0; i < TEST_ITERATIONS; i++) {
            AVLTree tree = new AVLTree();
            
            // Measure insert
            totalInsertTime += measureTime(() -> {
                for (int value : data) tree.insert(value);
            });

            // Measure search
            int searchKey = data[data.length / 2];
            totalSearchTime += measureTime(() -> tree.contains(searchKey));
        }

        System.out.printf("Average Insert Time: %.3f ms%n", 
            (totalInsertTime / TEST_ITERATIONS) / 1_000_000.0);
        System.out.printf("Average Search Time: %.3f ms%n", 
            (totalSearchTime / TEST_ITERATIONS) / 1_000_000.0);
    }

    private static void benchmarkRB(int dataSize) {
        System.out.println("\nRed-Black Tree - Data size: " + dataSize);
        int[] data = generateRandomData(dataSize);
        
        // Warmup
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            RBTree tree = new RBTree();
            for (int value : data) tree.insert(value);
        }

        // Actual measurements
        long totalInsertTime = 0;
        long totalSearchTime = 0;

        for (int i = 0; i < TEST_ITERATIONS; i++) {
            RBTree tree = new RBTree();
            
            totalInsertTime += measureTime(() -> {
                for (int value : data) tree.insert(value);
            });

            int searchKey = data[data.length / 2];
            totalSearchTime += measureTime(() -> tree.contains(searchKey));
        }

        System.out.printf("Average Insert Time: %.3f ms%n", 
            (totalInsertTime / TEST_ITERATIONS) / 1_000_000.0);
        System.out.printf("Average Search Time: %.3f ms%n", 
            (totalSearchTime / TEST_ITERATIONS) / 1_000_000.0);
    }

    private static void benchmarkBTree(int dataSize) {
        System.out.println("\nB-Tree - Data size: " + dataSize);
        int[] data = generateRandomData(dataSize);
        
        // Warmup
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            BTree tree = new BTree(3);
            for (int value : data) tree.insert(value);
        }

        // Actual measurements
        long totalInsertTime = 0;
        long totalSearchTime = 0;

        for (int i = 0; i < TEST_ITERATIONS; i++) {
            BTree tree = new BTree(3);
            
            totalInsertTime += measureTime(() -> {
                for (int value : data) tree.insert(value);
            });

            int searchKey = data[data.length / 2];
            totalSearchTime += measureTime(() -> tree.search(searchKey));
        }

        System.out.printf("Average Insert Time: %.3f ms%n", 
            (totalInsertTime / TEST_ITERATIONS) / 1_000_000.0);
        System.out.printf("Average Search Time: %.3f ms%n", 
            (totalSearchTime / TEST_ITERATIONS) / 1_000_000.0);
    }

    private static void benchmarkBPlus(int dataSize) {
        System.out.println("\nB+ Tree - Data size: " + dataSize);
        int[] data = generateRandomData(dataSize);
        
        // Warmup
        for (int i = 0; i < WARMUP_ITERATIONS; i++) {
            BPlusTree tree = new BPlusTree(4);
            for (int value : data) tree.insert(value, value);
        }

        // Actual measurements
        long totalInsertTime = 0;
        long totalSearchTime = 0;
        long totalRangeTime = 0;

        for (int i = 0; i < TEST_ITERATIONS; i++) {
            BPlusTree tree = new BPlusTree(4);
            
            totalInsertTime += measureTime(() -> {
                for (int value : data) tree.insert(value, value);
            });

            int searchKey = data[data.length / 2];
            totalSearchTime += measureTime(() -> tree.search(searchKey));

            int rangeStart = data[data.length / 4];
            int rangeEnd = data[data.length / 3];
            totalRangeTime += measureTime(() -> tree.rangeSearch(rangeStart, rangeEnd));
        }

        System.out.printf("Average Insert Time: %.3f ms%n", 
            (totalInsertTime / TEST_ITERATIONS) / 1_000_000.0);
        System.out.printf("Average Search Time: %.3f ms%n", 
            (totalSearchTime / TEST_ITERATIONS) / 1_000_000.0);
        System.out.printf("Average Range Query Time: %.3f ms%n", 
            (totalRangeTime / TEST_ITERATIONS) / 1_000_000.0);
    }

    public static void main(String[] args) {
        System.out.println("Starting Tree Implementation Benchmarks");
        System.out.println("======================================");

        for (int size : DATASET_SIZES) {
            System.out.println("\nBenchmarking with dataset size: " + size);
            System.out.println("----------------------------------------");
            
            benchmarkAVL(size);
            benchmarkRB(size);
            benchmarkBTree(size);
            benchmarkBPlus(size);
        }
    }
}