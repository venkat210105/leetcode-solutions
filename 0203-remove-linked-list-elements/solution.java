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
        if (head==null || (head.next==null && head.val!=val)) return head;
        ListNode d=head;
        ListNode n=d.next;
        while (head!=null && head.val==val)
        head=head.next;
        while(d!=null && d.next!=null){
            if (n.val==val){
                d.next=d.next.next;
                n=n.next;
            }
            else{
                d=d.next;
                n=d.next;
            }
            
        }
        return head;
    }
}