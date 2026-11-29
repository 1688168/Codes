##############
# 20261128
##############
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def removeNthFromEnd(self, head: ListNode | None, n: int) -> ListNode | None:

        itr1=head
        itr2=head

        for _ in range(n):
            itr1=itr1.next

        # The nth node from the end is the head.
        if itr1 is None:
            return head.next

        while itr1.next is not None:
            itr1=itr1.next
            itr2=itr2.next
                    
        itr2.next=itr2.next.next
    
        return head

############################
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        fast=head
        slow=head
        ii=0
        while ii < n and fast is not None:
            fast=fast.next
            ii+=1

        """

       p
        x x x x x
          f
        s

        """

        prev=None
        while fast is not None:
            prev=slow
            slow=slow.next
            fast=fast.next

        if prev is None: #we are removing head
            head=head.next
        else:
            prev.next=slow.next

        return head
