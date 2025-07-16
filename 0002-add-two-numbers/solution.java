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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int c=0;
        ListNode t1=l1;
        ListNode t2=l2;
        ListNode head=new ListNode(0);
        ListNode cur=head;
        
        while(l1!=null && l2!=null)
        {
            cur.next=new ListNode((l1.val+l2.val+c)%10);
            c=(l1.val+l2.val+c)/10;
            cur=cur.next;
            l1=l1.next;
            l2=l2.next;
        }
        while (l1 != null) {
    cur.next = new ListNode((l1.val + c) % 10);
    c = (l1.val + c) / 10;
    cur = cur.next;
    l1 = l1.next;
}

        while (l2 != null) {
    cur.next = new ListNode((l2.val + c) % 10);
    c = (l2.val + c) / 10;
    cur = cur.next;
    l2 = l2.next;
}
if (c > 0) {
    cur.next = new ListNode(c);
}

        return head.next;
    }
}