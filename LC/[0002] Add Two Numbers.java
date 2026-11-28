/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode head = new ListNode();
        ListNode itr = head;
        ListNode itr1 = l1;
        ListNode itr2 = l2;

        int carry = 0;
        
        while(itr1 != null && itr2 != null){
            int ttl = carry + itr1.val + itr2.val;
            itr.next = new ListNode(ttl%10);
            carry = ttl/10;
            itr1=itr1.next;
            itr2=itr2.next;
            itr=itr.next;
        }

        while(itr1 != null){
            int ttl = carry + itr1.val;
            itr.next = new ListNode(ttl%10);
            carry = ttl/10;
            itr1=itr1.next;
            itr=itr.next;
        }

        while(itr2 != null){
            int ttl = carry + itr2.val;
            itr.next = new ListNode(ttl%10);
            carry = ttl/10;
            itr2=itr2.next;
            itr=itr.next;
        }

        if(carry > 0){
            itr.next=new ListNode(carry);
        }

        return head.next;
    }
}