/**
* The class BinaryTree represents the structure and functions of a binary search tree.
 */
public class BinaryTree {
    TreeNode root;

    public BinaryTree(){
        root = null; 
    }

    /**
    * Inserts the wanted value inside of the binary search tree.   
    */
    public void insert(int val){
        if (root == null) {
            root = new TreeNode(val);
            return;
        }

        TreeNode current = root;

        while (true) {
            if (current.data < val) { 
                if (current.right == null) {
                    current.right = new TreeNode(val);
                    return; 
                }
                else{
                    current = current.right;
                }
            }
            else if (current.data > val) {
                if (current.left == null) {
                    current.left = new TreeNode(val);
                    return; 
                }
                else{
                    current = current.left;
                }
            }
            else{
                 return;
            }
    }
    }

    /**
    * Checks if the wanted value is in the binary search tree.   
    */
    public boolean contains(int val){
        if(root == null){
            return false;
        }

        TreeNode current = root;

        while(true){
            if(current.data == val){
                return true;
            }
            else if(current.data < val){ 
                if(current.right == null){
                    return false; 
                }
                else{
                    current = current.right;
                }
            }
            else if(current.data > val){
                if(current.left == null){
                    return false; 
                }
                else{
                    current = current.left;
                }
            }
            
    }
    }

    /**
    * Prints the inorder traversal of the binary search tree.   
    */
    public void inorderTraversal(TreeNode root){
        if(root == null){
            return;
        }

        inorderTraversal(root.left);
        System.out.println(root.data);
        inorderTraversal(root.right);    
    }

    /**
    * Prints the preorder traversal of the binary search tree.   
    */
    public void preorderTraversal(TreeNode root){
    
        if(root == null){
            return;
        }
        
        System.out.println(root.data);
        preorderTraversal(root.left);
        preorderTraversal(root.right);    
    }

    /**
    * Prints the postorderTraversal of the binary search tree.   
    */
    public void postorderTraversal(TreeNode root){
        
        if(root == null){
            return;
        }
        
        postorderTraversal(root.left);
        postorderTraversal(root.right);    
        System.out.println(root.data);
        
    }

    /**
    * Returns the height for the binary search tree.   
    */
    public int height(TreeNode root){
        if(root == null){
            return -1;
        }

        int left = height(root.left);
        int right = height(root.right);
       
        return Math.max(left,right) + 1;
    }
    /**
    * Returns the size for the binary search tree.
    */
    public int size(TreeNode root){
        if(root == null){
            return 0;
        }
        return size(root.left) + size(root.right) + 1;
    }

    /**
    * Checks if the binary search tree is empty.   
    */
    public boolean isEmpty(TreeNode root){
        return root == null;
    }

    /**
    * Returns the max value from the binary search tree.
    */
    public int isMax(TreeNode root){
        if(root.right != null){
            return isMax(root.right);
        }
        else{
            return root.data;
        }
    }

    /**
    * Returns the minimum value from the binary search tree.
    */
    public int isMin(TreeNode root){
        if(root.left != null){
            return isMin(root.left);
        }
        else{
            return root.data;
        }
    }
    
    /**
    * Removes the wanted value from the binary search tree.
    */
    public TreeNode remove(TreeNode root, int val){
        if(root == null){
            return null;
        }
        if(root.data > val){
            root.left  = remove(root.left, val);
        }
        else if(root.data < val ){
            root.right  = remove(root.right, val);
        }
        else{
            if(root.right == null){
                return root.left;
            }
            else if(root.left == null){
                return root.right;
            }
            else{
                int newParent = isMin(root.right);
                root.data = newParent;
                root.right= remove(root.right, newParent);
            }
        }
       return root;
        
    }

}