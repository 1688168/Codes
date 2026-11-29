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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
        ListNode head = new ListNode();
        ListNode itr = head;
        ListNode itr1 = list1;
        ListNode itr2 = list2;

        while(itr1 != null && itr2 != null){
            if(itr1.val <= itr2.val){
                itr.next = itr1;
                itr1=itr1.next;
            }else{
                itr.next=itr2;
                itr2=itr2.next;
            }
            itr=itr.next;
        }

        itr.next = itr1==null?itr2:itr1;
        return head.next;
    }
}