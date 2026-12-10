
public class validateBinaryTree {

    public static void main(String[] args) {

        
        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(7);

        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(8);

        validateBinaryTree obj = new validateBinaryTree();

        boolean result = obj.isValidBST(root);

        System.out.println(result);
    }

    
    public boolean isValidBST(TreeNode root) {

        return check(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public boolean check(TreeNode root, long min, long max) {

        
        if (root == null) {
            return true;
        }

       
        if (root.val <= min || root.val >= max) {
            return false;
        }

        
        boolean left = check(root.left, min, root.val);

        
        boolean right = check(root.right, root.val, max);

        return left && right;
    }

    
    static class TreeNode {

        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }
}
