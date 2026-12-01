# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def addTwoNumbers(self, l1: ListNode | None, l2: ListNode | None) -> ListNode | None:
        dummy1=l1
        dummy2=l2
        res = ListNode(0)
        curr=res
        carry=0
        while(dummy1 or dummy2 or carry):
            s=carry
            if(dummy1): 
                s+=dummy1.val
                dummy1=dummy1.next

            if(dummy2): 
                s+=dummy2.val
                dummy2=dummy2.next
            carry=s//10
            
            curr.next=ListNode(s%10)
            curr=curr.next

        return res.next