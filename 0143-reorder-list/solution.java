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
    public void reorderList(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode p=slow.next;
        slow.next=null;
        ListNode hp=p;
        ListNode prev=null;
        ListNode cur = p;
        ListNode next=null;
        while(cur!=null)
        {
            next=cur.next;
            cur.next=prev;
            prev=cur;
            cur=next;
            
        }
        p=prev;
        ListNode s=head;
        while(s!=slow.next && p!=null)
        {
            ListNode temp=p;
            ListNode sn=s.next;
            s.next=temp;
            temp=null;
            p=p.next;
            s.next.next=sn;
            s=sn;
            if(sn!=null)
            sn=sn.next;
            else
            break;
        }
        
    }
}