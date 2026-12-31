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
    public void reorderList(ListNode head) {
        
        ListNode slow=head;
        ListNode fast=head;
        ListNode h2 = head;

        if (head == null || head.next == null) {
    return;
}

        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            
        }

        h2 = slow.next;
        slow.next = null;

        ListNode prev=null;
        ListNode curr = h2;
        ListNode nxt = h2;

        while(nxt!=null){
            nxt=nxt.next;
            curr.next=prev;
            prev=curr;
            curr=nxt;

        }
        ListNode h3=prev;
        ListNode temp=head;
        ListNode temp3=null;
        ListNode temp2=null;

        while(h3!=null){
            temp3=h3.next;
            temp2=temp.next;
            temp.next=h3;
            h3.next=temp2;
            temp=temp2;
            h3=temp3;
        }
    }
}
