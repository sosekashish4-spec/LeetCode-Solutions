class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length;
        int []arr={0,0,0};
        for(int i=0;i<n;i++){
            if(nums[i]==0) arr[0]+=1;
            else if(nums[i]==1) arr[1]+=1;
            else arr[2]+=1;
        }

        for(int i=0;i<arr[0];i++) nums[i]=0;
        for(int i=arr[0];i<arr[1]+arr[0];i++) nums[i]=1;
        for(int i=arr[0]+arr[1];i<arr[2]+arr[1]+arr[0];i++) nums[i]=2;
    }
}