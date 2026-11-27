
class Solution {
    public List<Double> averageOfLevels(TreeNode root) {

        List<Double> list = new ArrayList<>();

        if (root == null) return list;

        Queue<TreeNode> q = new LinkedList<>();

        q.add(root);
        q.add(null);

        while (q.peek() != null) {

            long sum = 0;
            int node = 0;

            while (q.peek() != null) {

                TreeNode n = q.poll();

                if (n.left != null) {
                    q.add(n.left);
                }

                if (n.right != null) {
                    q.add(n.right);
                }

                sum += n.val;
                node++;
            }

            double avg = (double) sum / node;

            q.add(q.poll());

            list.add(avg);
        }

        return list;
    }
}
