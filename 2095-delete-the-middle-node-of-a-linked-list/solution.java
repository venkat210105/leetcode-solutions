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
    public ListNode deleteMiddle(ListNode head) {
        ListNode l1= head;
        ListNode l2= head;
        if(head.next==null)
        return null;
        ListNode l3=head;
        while(l1!=null && l1.next!=null)
        {
            l3=l2;
            l1=l1.next.next;
            l2=l2.next;
        }
        if(l3.next!=null)
        l3.next=l3.next.next;
        
        return head;

    }
}