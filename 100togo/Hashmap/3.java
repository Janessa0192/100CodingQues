class Solution {
    public int longestConsecutive(int[] nums) {
        
        HashSet<Integer> hs = new HashSet<>();

        for(int num : nums){
            hs.add(num);
        }

        int max_cnt=0;
        int cnt=1;
        
        for(int val : hs){

            int ele = val;
            
            if(!hs.contains(ele-1)){

                while(hs.contains(ele+1)){
                    cnt++;ele++;
                }
            }
            
            max_cnt = Math.max(max_cnt,cnt);
            cnt=1;

        }

        return max_cnt;

    }
}