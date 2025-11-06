# Java Tree Data Structures Implementation

This repository contains implementations of various tree data structures in Java, including:
- AVL Tree (Self-balancing BST)
- Red-Black Tree
- B-Tree
- B+ Tree

## Implementations

### 1. AVL Tree (`AVLTree.java`)
A self-balancing binary search tree implementation that maintains height balance.
- Features:
  - Insert with automatic rebalancing
  - Search operations
  - Inorder traversal
  - Pretty print tree structure
- Test file: `TestAVL.java`

### 2. Red-Black Tree (`RBTree.java`)
A self-balancing binary search tree that maintains balance through node coloring.
- Features:
  - Insert with color adjustments and rotations
  - Search operations
  - Inorder traversal
  - Pretty print tree structure with colors
- Test file: `TestRB.java`

### 3. B-Tree (`BTree.java`)
A balanced tree structure suitable for storage systems.
- Features:
  - Configurable order/degree
  - Insert with node splitting
  - Search operations
  - Pretty print tree structure
- Test file: `TestBTree.java`

### 4. B+ Tree (`BPlusTree.java`)
An optimized tree structure for database and filesystem indexing.
- Features:
  - Configurable order
  - Leaf-level linking for range queries
  - Insert with node splitting
  - Point and range search operations
  - Pretty print tree structure
- Test file: `TestBPlusTree.java`

## Usage

### Compiling and Running
Each implementation can be compiled and run independently:

```bash
# Compile
javac <TreeImplementation>.java Test<TreeImplementation>.java

# Run tests
java Test<TreeImplementation>
```

Example for AVL Tree:
```bash
javac AVLTree.java TestAVL.java
java TestAVL
```

### Sample Code

#### Using AVL Tree
```java
AVLTree tree = new AVLTree();
tree.insert(50);
tree.insert(30);
tree.insert(70);
tree.inorder(); // Print sorted order
tree.printStructure(); // Visualize tree
```

#### Using B+ Tree
```java
BPlusTree tree = new BPlusTree(4); // Order 4
tree.insert(10, 100); // key-value pair
tree.insert(20, 200);
tree.rangeSearch(10, 20); // Range query
```

## Project Structure
```
.
├── AVLTree.java
├── TestAVL.java
├── RBTree.java
├── TestRB.java
├── BTree.java
├── TestBTree.java
├── BPlusTree.java
├── TestBPlusTree.java
├── Main.java
└── .gitignore
```

## Performance Characteristics

### Time Complexity
| Operation | AVL Tree | Red-Black Tree | B-Tree | B+ Tree |
|-----------|----------|----------------|---------|----------|
| Search    | O(log n) | O(log n)      | O(log n)| O(log n) |
| Insert    | O(log n) | O(log n)      | O(log n)| O(log n) |
| Delete*   | O(log n) | O(log n)      | O(log n)| O(log n) |
| Range Query| O(k+log n)| O(k+log n)  | O(k+log n)| O(k) |

*Delete operations not implemented in current version
k = number of elements in range

## Contributing
Feel free to contribute to this project by:
1. Implementing delete operations
2. Adding more test cases
3. Improving documentation
4. Adding performance benchmarks

## Future Improvements
- [ ] Implement delete operations for all trees
- [ ] Add JUnit test suite
- [ ] Add proper exception handling
- [ ] Package structure organization
- [ ] Build system integration (Maven/Gradle)
- [ ] Performance benchmarking suite

## License
This project is available under the MIT License. Feel free to use and modify as needed.