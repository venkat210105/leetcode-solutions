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
    public ListNode removeElements(ListNode head, int val) {
        ListNode cur=new ListNode(Integer.MIN_VALUE);
        ListNode ch=cur;
        cur.next=head;
        if (head==null)
        return head;
        while(cur!=null && cur.next!=null)
        {
            if(cur.next.val==val){
                while(cur.next!=null && cur.next.val==val)
                {
                    cur.next=cur.next.next;
                }
            }
            cur=cur.next;
        }
        return ch.next;
    }
}