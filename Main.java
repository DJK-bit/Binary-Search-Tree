public class Main {
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        
        tree.insert(5);
        tree.insert(2);
        tree.insert(9);
        tree.insert(6);
        tree.insert(10);

        System.out.print("Contains zero : ");
        boolean containsZero = tree.contains(0);
        System.out.println(containsZero);

        System.out.println("Inorder Traversal: ");
        tree.inorderTraversal(tree.root);
        
        System.out.println("Preorder Traversal: ");
        tree.preorderTraversal(tree.root);
        
        System.out.println("Postorder Traversal: ");
        tree.postorderTraversal(tree.root);
    
        int height = tree.height(tree.root);
        System.out.println("The height of the tree is "+height);

        int size = tree.size(tree.root);
        System.out.println("The size of the tree is "+ size);

        int min = tree.isMin(tree.root);
        System.out.println("The min value of the tree is "+ min);
        
        int max = tree.isMax(tree.root);
        System.out.println("The max value of the tree is "+ max);

        tree.root = tree.remove(tree.root, 10);
        System.out.println("After removing the value ten: ");
        System.out.println("Postorder Traversal: ");
        tree.postorderTraversal(tree.root);
        
    }
}