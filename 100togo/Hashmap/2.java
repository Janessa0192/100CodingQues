class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        HashMap<Integer,Integer> mp = new HashMap<>();

        for(int num : nums){
            mp.put(num,mp.getOrDefault(num,0)+1);
        }

       PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> mp.get(b) - mp.get(a));

       for(int val : mp.keySet()){
        pq.add(val);
       }

       int[] arr = new int[k];int i=0;
       
       while(k>0){
        arr[i++]=pq.poll();
        k--;
       }

       return arr;
        
    }
}