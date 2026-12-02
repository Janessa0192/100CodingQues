class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        
        if(head==null || head.next==null) return null;
        int size = 0;
        ListNode curr = head;
        while(curr!=null){
            size+=1;
            curr=curr.next;
        }
        if(size == n) return head.next;
        int j=size-n-1;
        curr = head;

        for(int i=0;i<j;i++){
              curr = curr.next;
        }

        curr.next = curr.next.next;

        return head;
    }
}