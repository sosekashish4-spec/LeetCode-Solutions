class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int result=0;
        int i=0,j=i;
        while(j<nums.length){
            if(nums[j]!=1){
                result=Math.max(result,j-i);
                j++;
                i=j;
            }else j++;
        }
        if(nums[j-1]==1) result=Math.max(result,j-i);
        return result;
    }
}