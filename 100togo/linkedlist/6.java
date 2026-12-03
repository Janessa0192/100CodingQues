class Solution {
    public void reorderList(ListNode head) {
        
        // middle - reverse 2nd half - connect

        ListNode slow = head;
        ListNode fast = head;

        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        // slow = middle;

        ListNode curr = slow.next;
        ListNode prev = null;
        ListNode agla = null;

        while(curr!=null){
            agla = curr.next;
            curr.next = prev;
            prev = curr;
            curr = agla;
        }

        // reversed

        ListNode h1 = head;
        ListNode h2 = prev;

       while(h2!=null){

         ListNode next1 = h1.next;
         ListNode next2 = h2.next;

         h1.next = h2;
         h2.next = next1;

         h1 = next1;
         h2 = next2;
          
       }
       h1.next=null;
       
    }
}