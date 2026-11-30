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

    public void bfs(TreeNode root ,List<Integer>ans){
        if(root==null) return;
        Queue<Pair>q=new LinkedList<>();
        q.add(new Pair(root,0));
        int lev=0;
        TreeNode node=root;
        int max=Integer.MIN_VALUE;
        while(q.size()!=0){
            Pair p=q.remove();
            if(lev!=p.level) {
                ans.add(max);
                max=Integer.MIN_VALUE;
            }
              lev=p.level;
              node=p.node;
            if(lev==p.level) max=Math.max(max,node.val);
            if(node!=null && node.left!=null) q.add(new Pair(node.left,lev+1));
            if(node!=null && node.right!=null) q.add(new Pair(node.right,lev+1));
        }
        ans.add(max);
    }

    public List<Integer> largestValues(TreeNode root) {
        List<Integer>ans=new ArrayList<>();
        bfs(root,ans);
        return ans;
    }
}