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
    public ListNode middleNode(ListNode head) {
        ListNode h=head;
        ListNode f=head;
        ListNode s=head;
        int c1=0,c2=0;
        while(h.next!=null){
            c1++;
            h=h.next;
            while(f.next!=null && f.next.next!=null){
                s=s.next;
                f=f.next.next;
            }
        }
        System.out.println(c1+" "+c2);
        if ((c1&1)==0)
        return s;
        else
        return s.next;
    }
}