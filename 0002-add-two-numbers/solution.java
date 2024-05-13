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
        ListNode temp = new ListNode();
        ListNode node=temp;
        int carry=0;
        while(l1 != null || l2 != null)
        {
            int sum=0+carry;
            if(l1 != null)
            {
                sum=sum+l1.val;
                l1=l1.next;
            }
            if(l2 != null)
            {
                sum=sum+l2.val;
                l2=l2.next;
            }
            carry = sum/10;
            int data = sum%10;
            node.next = new ListNode(data);
            node = node.next;

        }
        if(carry==1)
        node.next = new ListNode(1);
        return temp.next;
    }
}