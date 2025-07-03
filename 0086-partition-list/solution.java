class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy; // points to last node < x
        ListNode curr = head;

        // Move prev to the first node ≥ x
        while (prev.next != null && prev.next.val < x) {
            prev = prev.next;
        }

        curr = prev;
        while (curr != null && curr.next != null) {
            if (curr.next.val < x) {
                // Extract curr.next
                ListNode move = curr.next;
                curr.next = move.next;

                // Insert move after prev
                move.next = prev.next;
                prev.next = move;

                // Update prev
                prev = move;
            } else {
                curr = curr.next;
            }
        }

        return dummy.next;
    }
}
