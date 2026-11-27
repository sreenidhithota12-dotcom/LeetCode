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
    public ListNode sortList(ListNode head) {
        PriorityQueue<ListNode> pq =
            new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        if(head==null || head.next==null) return head;
        ListNode slow=head;
        while(slow!=null){
            pq.offer(slow);
            ListNode prev=slow;
            slow=slow.next;
            prev.next=null;
        }
        ListNode ans = new ListNode(0);
        ListNode tail = ans;
        while(!pq.isEmpty()){
            ListNode curr=pq.poll();
            tail.next=curr;
            tail=tail.next;
        }
        return ans.next;
    }
}