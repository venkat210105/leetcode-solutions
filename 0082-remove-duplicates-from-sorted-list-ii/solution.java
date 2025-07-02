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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode cur=new ListNode(Integer.MIN_VALUE);
        ListNode ch=cur;
        cur.next=head;
        while(cur!=null)
        {
            if(cur.next!=null && cur.next.next!=null && cur.next.val==cur.next.next.val)
            {
                ListNode temp=cur.next;
                if(cur.next!=null && cur.next.next!=null)
            {
                
                while(temp.next!=null && temp.next.val==cur.next.val)
                {
                    temp=temp.next;
                }
            }
            cur.next=temp.next;
            }
            else
            cur=cur.next;
        }
        return ch.next;
    }
}