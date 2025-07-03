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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode cur=head;
        int c=0;
        while(cur!=null)
        {
            cur=cur.next;
            c+=1;
        }
        if(c==1 && n==1)
        return null;
        c=c-n;
        if(c==0){
            return head.next;
        }
        cur=head;
        while(c>1)
        {
            cur=cur.next;
            c--;
        }
        if(cur.next!=null && cur.next.next!=null)
        cur.next=cur.next.next;
        else
        cur.next=null;
        return head;
    }
    
}