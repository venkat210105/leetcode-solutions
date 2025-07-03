class Solution {
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode dummy = new ListNode(-1);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode cur = head;

        while (cur != null && cur.next != null) {
            ListNode next = cur.next;

            // Swapping
            cur.next = next.next;
            next.next = cur;
            prev.next = next;

            // Move pointers forward
            prev = cur;
            cur = cur.next;
        }

        return dummy.next;
    }
}
