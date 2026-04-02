class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int n=numbers.length;
        int[] ans=new int[2];
        HashMap<Integer,Integer>mpp=new HashMap<>();
        for(int i=0;i<n;i++){
            int num=numbers[i];
            int moreneeded=target-num;
            if(mpp.containsKey(moreneeded)){
                ans[0]=mpp.get(moreneeded)+1;
                ans[1]=i+1;

            }
            mpp.put(num,i);
        }
        return ans;
        
    }
}
