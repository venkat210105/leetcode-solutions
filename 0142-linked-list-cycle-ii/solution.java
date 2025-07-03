/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        ListNode cur;
        int k=0;
        while(fast!=null && fast.next!=null)
        {
            cur=slow;
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast)
            {
                slow=head;
                k=1;
                break;
            }
        }
        if(k==0){
            return null;
        }
        while(slow!=fast)
            {
                slow=slow.next;
                fast=fast.next;
            }
        return slow;
    }
}