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
    static ArrayList<Integer> lis = new ArrayList<>();
    public int rangeSumBST(TreeNode root, int low, int high) {
        lis.clear();
        preorder(root,low,high);
        int sum = 0;
        for(int i:lis){
            sum+=i;
        }
        return sum;
    }

    public static void preorder(TreeNode root, int low, int high){
        if(root==null){
            return;
        }

        if(root.val>=low && root.val<=high){
            lis.add(root.val);
        }
        preorder(root.left,low,high);
        preorder(root.right,low,high);
    }
}