class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        List<Integer>arr=new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(Map.Entry<Integer, Integer> ele : map.entrySet()){
            int key=ele.getKey();
            int value=ele.getValue();
            if(value>n/3) arr.add(key);
        }
        return arr;
    }
}