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
    TreeNode solve(int preStart,int preEnd, int postStart, int postEnd, int[]preorder, int []postorder){
        int n = preorder.length;
        if(preStart > preEnd || postStart > postEnd){
            return null;
        }
        if(preEnd == preStart){
            return new TreeNode(preorder[preStart]);
        }

        if(postEnd == postStart){
            return new TreeNode(postorder[postStart]);
        }


        TreeNode root = new TreeNode(preorder[preStart]);
        if(preStart + 1 < n){
            int ele = preorder[preStart + 1];

            int idx = postStart;
            while(postorder[idx] != ele){
                idx++;
            }
            int totalEle = idx - postStart + 1;

            root.left = solve(preStart + 1, preStart + totalEle, postStart, postEnd,preorder,postorder);
            root.right = solve(preStart + totalEle + 1,preEnd,idx + 1, postEnd,preorder,postorder);
            

        }

        return root;
    }
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        int n = preorder.length;
        int preStart = 0;
        int preEnd = n-1;
        int postStart = 0;
        int postEnd = n-1;

        return solve(preStart,preEnd,postStart,postEnd,preorder,postorder);
        
    }
}