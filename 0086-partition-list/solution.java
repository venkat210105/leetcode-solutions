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
    public ListNode partition(ListNode head, int x) {
        ListNode s=new ListNode(0);
        ListNode b=new ListNode(0);
        ListNode st=s;
        ListNode bt=b;
        ListNode cur=head;
        while(cur!=null)
        {
            if(cur.val<x){
                s.next=new ListNode(cur.val);
                s=s.next;
            }
            else{
                b.next=new ListNode(cur.val);
                b=b.next;
            }
            cur=cur.next;
        }
        s.next=bt.next;
        return st.next;
    }
}