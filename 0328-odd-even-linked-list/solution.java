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
    public ListNode oddEvenList(ListNode head) {
        ListNode o = new ListNode(0);
        ListNode e = new ListNode(0);
        ListNode ot = o, et = e;
        ListNode cur = head;
        int c=0;

        while (cur != null) {
            if (c==0) {
                e.next = cur;
                e = e.next;
                c++;
            } else {
                o.next = cur;
                o = o.next;
                c--;
            }
            cur = cur.next;
        }

        o.next = null;     
        e.next = ot.next;  

        return et.next;
    }
}