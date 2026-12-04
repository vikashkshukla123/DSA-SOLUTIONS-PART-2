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
    int totalCamera = 0; 
    int solve(TreeNode root){

        if(root == null) return 1;
        int solve1 = solve(root.left);
        int solve2 = solve(root.right);
        if(solve1 == 0 || solve2 == 0){

            totalCamera++;
            return 2;
        }else if(solve1 == 1 && solve2 == 1){
            return 0;
        }else if(solve1 == 2 || solve2 == 2){
            return 1;
        }else{
            return -1;
        }


    


       

        
    }
    public int minCameraCover(TreeNode root) {
        if(root.left == null && root.right == null) return 1;
        int ans = solve(root);
        if(ans == 0) totalCamera++;
        return totalCamera;
        
    }
}