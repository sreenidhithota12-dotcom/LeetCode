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
    public boolean isPalindrome(ListNode head) {
        if(head==null||head.next==null) return true;
        ListNode prev=null;
        ListNode slow=head,fast=head,pal=head;
        ListNode temp=null;
        while(fast!=null && fast.next!=null){
            temp=head;
            head=head.next;
            
            slow=slow.next;
            fast=fast.next.next;
            
            temp.next=prev;
            prev=temp;
            
        }
        if(fast!=null) slow=slow.next;
        while(slow!=null&& prev!=null){
            if(prev.val!=slow.val) return false;
            prev=prev.next;
            slow=slow.next;
        }
        return true;
    }
}