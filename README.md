# Binary tree Implementation

## 1. Project Description
This project enables the user to manually create and manipulate a binary search tree.

## 2. Tech Stack/ Language
- Language: Java 
- IDE: Visual Studio Code

## 3. File Structure
- Main.java
- BinaryTree.java
- TreeNode.java
- README.md

## 4. Features
- insert(int val): Inserts the wanted value inside of the binary search tree.  
- contains(int val): Checks if the wanted value is in the binary search tree.  
- inorderTraversal(TreeNode root): Prints the inorder traversal of the binary search tree. 
- preorderTraversal(TreeNode root): Prints the preorder traversal of the binary search tree.  
- postorderTraversal(TreeNode root): Prints the postorderTraversal of the binary search tree.   
- height(TreeNode root): Returns the height for the binary search tree.   
- size(TreeNode root): Returns the size for the binary search tree.
- isEmpty(TreeNode root): Checks if the binary search tree is empty.
- isMax(TreeNode root): Returns the max value from the binary search tree.
- isMin(TreeNode root): Returns the minimum value from the binary search tree.
- remove(TreeNode root, int val): Removes the wanted value from the binary search tree.


## 5. How to Run
javac *.java
java Main

## 6. Time Complexity
- insert(int val): O(log n) Worst: O(n) 
- contains(int val): O(log n) Worst: O(n)
- inorderTraversal(TreeNode root): O(n)
- preorderTraversal(TreeNode root): O(n)
- postorderTraversal(TreeNode root): O(n)
- height(TreeNode root): O(n)
- size(TreeNode root): O(n)
- isEmpty(TreeNode root): O(1)
- isMax(TreeNode root): O(log n) Worst: O(n)
- isMin(TreeNode root): O(log n) Worst: O(n)
- remove(TreeNode root, int val): O(log n) Worst: O(n)
