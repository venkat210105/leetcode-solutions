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
        ListNode cur=head;
        int c=0;
        if(k==0 || head==null || head.next==null)
        {
            return head;
        }
        while(cur!=null)
        {
            cur=cur.next;
            c++;
        }
        k=k%c;
        if(k%c==0)
        return head;
        cur=head;
        c=c-k;
        while(c>1)
        {
            cur=cur.next;
            c--;
        }
        ListNode temp=cur.next;
        cur.next=null;
        ListNode th=temp;
        while(temp.next!=null)
        {
            temp=temp.next;
        }
        temp.next=head;
        return th;
    }
}