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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode cur = dummy;

        // Move to node before sublist
        int l = left;
        while (l-- > 1) {
            cur = cur.next;
        }

        ListNode t1 = cur;         // Node before reversal
        ListNode start = cur.next; // First node in sublist
        ListNode prev = null;
        cur = start;

        // Reverse sublist
        int count = right - left + 1;
        while (count-- > 0) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }

        // Connect reversed part
        t1.next = prev;
        start.next = cur;

        return dummy.next;
    }
}
