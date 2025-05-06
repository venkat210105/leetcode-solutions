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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;
        ListNode a = head;
        int c = 1;
        while (a.next != null) {
            a = a.next;
            c++;
        }
        a.next = head;
        k = k % c;
        int steps = c - k;
        ListNode b = head;
        for (int i = 1; i < steps; i++) {
            b = b.next;
        }
        ListNode newHead = b.next;
        b.next = null;
        return newHead;
    }
}
