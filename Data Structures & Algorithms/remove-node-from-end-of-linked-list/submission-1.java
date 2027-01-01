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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null || head.next==null){
            return null;
        }
        ListNode temp=head;

        ListNode point=head;


        while (n > 0) {
            temp = temp.next;
            n--;
        }

        // Add here
        if (temp == null) {
            return head.next;
        }

        while (temp.next != null) {
            point = point.next;
            temp = temp.next;
        }

        point.next = point.next.next;

        return head;
            }
}
