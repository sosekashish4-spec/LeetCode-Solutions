class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        Arrays.sort(nums);
        int count=0;
        int sum=0;
        int i=0;
        while(count<k){
            if(i>=nums.length){
                Arrays.sort(nums);
                i=0;
            }
            if(nums[i]<0){
                nums[i]*=-1;
                count++;
            }else{
                if((i-1)>=0 && nums[i-1]<nums[i]) i=i-1; 
                if((k-count)%2==1)  nums[i]*=-1;
                count=k;
            }
            i++;
        }

        for(int j=0;j<nums.length;j++) sum+=nums[j];
        return sum;
    }
}

//-6 -4 -2 2 9