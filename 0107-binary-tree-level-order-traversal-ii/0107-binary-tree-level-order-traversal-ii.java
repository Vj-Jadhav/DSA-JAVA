class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        if (root == null) {
            return new ArrayList<>();
        }

        q.offer(root);

        while (!q.isEmpty()) {

            int n = q.size();

            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                TreeNode node = q.poll();

                level.add(node.val);

                if (node.left != null) {
                    q.offer(node.left);
                }

                if (node.right != null) {
                    q.offer(node.right);
                }
            }

            ans.add(level);
        }

        Collections.reverse(ans);

        return ans;
    }
}