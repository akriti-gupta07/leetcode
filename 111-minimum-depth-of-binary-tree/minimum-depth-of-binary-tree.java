
class Solution {
    public int minDepth(TreeNode root) {

        if (root == null) return 0;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        int depth = 1;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                TreeNode n = q.poll();

                // Check whether current node is a leaf
                if (n.left == null && n.right == null) {
                    return depth;
                }

                if (n.left != null) {
                    q.add(n.left);
                }

                if (n.right != null) {
                    q.add(n.right);
                }
            }

            depth++;
        }

        return depth;
    }
}
