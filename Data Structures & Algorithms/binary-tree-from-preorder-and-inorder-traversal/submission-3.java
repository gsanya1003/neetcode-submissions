/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    HashMap<Integer, Integer> map = new HashMap<>();
    int t = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = inorder.length;
        

       // TreeNode root = new TreeNode(preorder[0]);
        
        for(int i = 0; i < n; i++){
            map.put(inorder[i], i);
            }
        

        return dfs(preorder, 0, n-1);

    }

    public TreeNode dfs(int[] preorder, int l, int r){
        if(l > r)
        return null;
        int val = preorder[t++];
        TreeNode root = new TreeNode(val);
        int mid = map.get(val);
        root.left = dfs(preorder, l, mid-1);
        root.right = dfs(preorder, mid+1, r);
        return root;

    }


}
