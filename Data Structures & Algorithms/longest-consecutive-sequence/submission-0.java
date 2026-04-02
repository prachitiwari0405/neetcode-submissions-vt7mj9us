class Solution {
    public int longestConsecutive(int[] nums) {
        int longest=0;
        Set<Integer>set=new HashSet<>();
        for(int s:nums){
            set.add(s);
        }
        for(int num:set){
            if(!set.contains(num-1)){
                 int curnum=num;
                 int count=1;
                while(set.contains(curnum+1)){
                    curnum++;
                    count++;
                }
                longest=Math.max(longest,count);
            }
        }
        return longest;
    }
}
