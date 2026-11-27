class Solution {
    public int rangeSumBST(TreeNode root, int low, int high) {

        if (root == null) return 0;

        Stack<TreeNode> s = new Stack<>();
        int sum = 0;

        s.push(root);

        while (!s.isEmpty()) {

            TreeNode n = s.pop();

            if (n.val >= low && n.val <= high) {
                sum += n.val;
            }

            if (n.left != null) {
                s.push(n.left);
            }

            if (n.right != null) {
                s.push(n.right);
            }
        }

        return sum;
    }
}