class Solution {
    public int leastInterval(char[] tasks, int n) {
        
        int[] freq = new int[26];

        for(char ch : tasks){
            freq[ch-'A']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int f : freq){
            if(f>0){
                pq.add(f);
            }
        }

        int time = 0;
        
        while(!pq.isEmpty()){
            int cycle = n+1;

            ArrayList<Integer> ls = new ArrayList<>();
            while(cycle>0 && !pq.isEmpty()){

                int count = pq.poll();
                if(count>1){
                    ls.add(count-1);
                }

                time++; cycle--;
            }

            for(int val : ls){
                pq.add(val);
            }

            if(!pq.isEmpty()){
                time+=cycle;
            }
        }

        return time;
    }
}