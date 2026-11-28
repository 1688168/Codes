# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def addTwoNumbers(self, l1: ListNode | None, l2: ListNode | None) -> ListNode | None:
        itr1, itr2, carry = l1, l2, 0

        head = ListNode()
        itr = head
        while itr1 is not None and itr2 is not None:
            total=itr1.val+itr2.val+carry
            itr.next=ListNode(total%10)
            carry = total//10
            itr1=itr1.next
            itr2=itr2.next
            itr=itr.next
        
        while itr1 is not None:
            total=itr1.val+carry
            itr.next = ListNode(total%10)
            carry=total//10
            itr1=itr1.next
            itr=itr.next
        
        while itr2 is not None:
            total=itr2.val+carry
            itr.next = ListNode(total%10)
            carry=total//10
            itr2=itr2.next
            itr=itr.next
        
        if carry > 0:
            itr.next = ListNode(carry)
        
        return head.next
        

