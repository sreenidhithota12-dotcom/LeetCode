/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        HashMap<ListNode,Integer> h=new HashMap<>();
        ListNode t1=headA;
        ListNode t2=headB;
        while(t1!=null){
            h.put(t1,0);
            t1=t1.next;
        }
        while(t2!=null){
            if(h.containsKey(t2)) return t2;
            t2=t2.next;
        }
        return null;
    }
}