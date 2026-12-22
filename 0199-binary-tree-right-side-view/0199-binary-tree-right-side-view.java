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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> resp=new ArrayList<>();
        traverse(root,0,resp);
        return resp;
    }

    private void traverse(TreeNode root,int level,List<Integer> resp){
        if(root==null) return;
        if(level==resp.size()){
            resp.add(root.val);
        }
        traverse(root.right,level+1,resp);
        traverse(root.left,level+1,resp);
    }

}