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
        ListNode list=new ListNode(Integer.MIN_VALUE);
        ListNode cur=list;
        if (head==null)
        return head;
        while(head!=null){
            if(head.val!=cur.val){
                cur.next = new ListNode(head.val);
                cur=cur.next;
            }
            head=head.next;
        }
        return list.next;
    }
}