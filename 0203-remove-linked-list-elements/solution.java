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

import java.util.Arrays;
class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode dum = new ListNode(0);
        dum.next=head;
        ListNode cur=dum;
        while(cur!=null && cur.next!=null){
            if (cur.next.val==val){
                cur.next=cur.next.next;
            }
            else
            cur=cur.next;
        }
        return dum.next;
    }
}