class MedianFinder {

    PriorityQueue<Integer> maxHeap;
    PriorityQueue<Integer> minHeap;

    public MedianFinder() {

        maxHeap = new PriorityQueue<>((a,b)-> b-a);
        minHeap = new PriorityQueue<>();
        
    }
    
    public void addNum(int num) {
        
        
            if(maxHeap.isEmpty() || maxHeap.peek()>=num){      //stores smaller elemetns
                maxHeap.add(num);
            } else {
                minHeap.add(num);      // stores lagrer half
            }
        

        if((maxHeap.size()>minHeap.size()+1)){
            minHeap.add(maxHeap.poll());
        }

        if (minHeap.size() > maxHeap.size()) {
            maxHeap.add(minHeap.poll());
        }

    }
    
    public double findMedian() {

        if((maxHeap.size()+minHeap.size())%2==0){
            return (maxHeap.peek()+minHeap.peek())/2.0;
        } else {
            return maxHeap.peek();
        }

    }
}