class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length;
        int ans=0;
        if(n==1 || nums[0]>=nums[1]) ans++;
        for(int i=1;i<n-1;i++){
            double avg=(nums[i-1]+nums[i+1])/2.0;
            if(avg<=nums[i]) ans++;
        }
        if(n>=2 && nums[n-1]>=nums[n-2]) ans++;
        return ans;
    }
}