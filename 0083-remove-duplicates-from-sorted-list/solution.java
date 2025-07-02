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
        ListNode cur=head;
        if (head==null)
        return head;
        while(cur!=null && cur.next!=null){
            if (cur.val==cur.next.val){
            ListNode temp=cur;
            while(cur.next!=null && cur.val==cur.next.val){
            cur=cur.next;
            }
            temp.next=cur.next;
            }
            cur=cur.next;
        }
        return head;
    }
}