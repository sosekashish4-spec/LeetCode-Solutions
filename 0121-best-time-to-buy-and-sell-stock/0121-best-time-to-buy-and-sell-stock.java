class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int max=0;
        int []postfix=new int[n];
        if(n==1) return 0;
        postfix[n-2]=prices[n-1];
        for(int i=n-3;i>=0;i--){
            postfix[i]=Math.max(postfix[i+1],prices[i+1]);
        }

        for(int i=0;i<n-1;i++){
            int diff=postfix[i]-prices[i];
            max=Math.max(max,diff);
        }
        return max;
    }
}