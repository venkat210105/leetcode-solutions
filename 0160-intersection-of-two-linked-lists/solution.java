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
        ListNode da=headA;
        ListNode db=headB;
        int ca=0,cb=0;
        while(da!=null)
        {
            ca++;
            da=da.next;
        }
        while(db!=null)
        {
            cb++;
            db=db.next;
        }
        da=headA;
        db=headB;
        if(ca>cb)
        {
            while(ca-cb>0 && da!=null)
            {
                da=da.next;
                if(da==null) return null;
                cb++;
            }
        }
        else{
            while(cb-ca>0 && db!=null)
            {
                db=db.next;
                if (db==null) return null;
                ca++;
            }
        }
        int f=0;
        if (da==db) f=1;
        while(da!=db)
        {
            da=da.next;
            db=db.next;
            if (da==db) f=1;
        }
        if (f==1) return da;
        else return null;
    }
}