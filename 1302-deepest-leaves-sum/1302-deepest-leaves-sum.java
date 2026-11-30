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

  class Pair{
    TreeNode node;
    int level;
    Pair(TreeNode node,int level){
        this.node=node;
        this.level=level;
    }
 }

class Solution {
    public int deepestLeavesSum(TreeNode root) {
        if(root.left==null && root.right==null) return root.val;
        Queue<Pair>q=new LinkedList<>();
        q.add(new Pair(root,0));
        int lev=0;
        TreeNode node=root;
        int sum=0;
        while(q.size()!=0){
            Pair p=q.remove();
            if(lev!=p.level) sum=0;
            else sum+=node.val;
              lev=p.level;
              node=p.node;
            if(node!=null && node.left!=null) q.add(new Pair(node.left,lev+1));
            if(node!=null && node.right!=null) q.add(new Pair(node.right,lev+1));
        }
        return sum+node.val;
    }
}