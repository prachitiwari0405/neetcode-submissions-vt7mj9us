class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer>mpp=new HashMap<>();
        int[]ans=new int[2];
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            int moreneeded=target-num;
            if(mpp.containsKey(moreneeded)){
                ans[0]=mpp.get(moreneeded);
                ans[1]=i;

            }
            mpp.put(nums[i],i);
        }
        return ans;
        
    }
}
