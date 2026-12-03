class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;int sum=0;int carry=0;

        while(carry!=0 || l1!=null || l2!=null){

            sum = carry;

            if(l1 != null) {
              sum += l1.val;
              l1 = l1.next;
            }

            if(l2 != null) {
             sum += l2.val;
             l2 = l2.next;
            }

            curr.next = new ListNode(sum%10);
            carry = sum/10;
            sum=0;
          
            curr=curr.next;
        }

       
        return dummy.next;
    }
}