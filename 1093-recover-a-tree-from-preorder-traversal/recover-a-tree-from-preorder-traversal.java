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
    boolean isNum(char ch){
        return (ch -'0' >= 0 && ch -'0' <= 9);
    }
    TreeNode solve(String traversal , int []idx, int dept){
        int n = traversal.length();
        if(idx[0] >= n){
            return null;
        }
        int j = idx[0];
        int dashCnt = 0;
        while(j < n && traversal.charAt(j) == '-'){
            j++;
        }
        dashCnt = j-idx[0];

        if(dept != dashCnt){
            return null;
        }
        
        idx[0] = j;
        int digit = 0;
        while(idx[0] < n && (isNum(traversal.charAt(idx[0])) == true)){
            digit = (digit * 10 + traversal.charAt(idx[0]) - '0');
            idx[0]++;
        }
        TreeNode root = new TreeNode(digit);
        root.val = digit;
        root.left = solve(traversal, idx, dept + 1);
        root.right = solve(traversal, idx, dept + 1);



        return root;
    }

    public TreeNode recoverFromPreorder(String traversal) {
        int idx[] = new int[1];
        return solve(traversal,idx,0);
        
    }
}