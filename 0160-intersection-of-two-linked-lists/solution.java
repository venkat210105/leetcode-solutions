/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode ca=headA;
        ListNode cb=headB;
        int a=0;
        int b=0;
        while(ca!=null)
        {
            ca=ca.next;
            a+=1;
        }
        while(cb!=null)
        {
            cb=cb.next;
            b+=1;
        }
        ca=headA;
        cb=headB;
        if(b>a)
        {
            int k=b-a;
            while(k>0){
                cb=cb.next;
                k--;
            }
            while(ca!=null && cb!=null){
                if(ca==cb)
                {
                    return ca;
                }
                ca=ca.next;
                cb=cb.next;
                
            }
        }
        else{
            int k=a-b;
            while(k>0){
                ca=ca.next;
                k--;
            }
            while(ca!=null && cb!=null){
                if(ca==cb)
                {
                    return ca;
                }
                ca=ca.next;
                cb=cb.next;
                
            }
        }
        
        
        
        return null;

    }
}