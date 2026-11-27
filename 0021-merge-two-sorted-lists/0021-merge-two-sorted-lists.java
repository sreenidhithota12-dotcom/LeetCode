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
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode sorted =new ListNode(0);
        ListNode l3=sorted;
        ListNode min;
        while(l1!=null || l2!=null){
            if(l1!=null && l2!=null ){
                if(l1.val>=l2.val) {
                    min=l2;
                    l2=l2.next;
                }
                else {
                    min=l1;
                    l1=l1.next;
                }
            }
            else if(l1!=null) {
                min=l1;
                l1=l1.next;
            }
            else {
                min=l2;
                l2=l2.next;
            }
            l3.next=min;
            l3=l3.next;
            
        }
        return sorted.next;
    }
}