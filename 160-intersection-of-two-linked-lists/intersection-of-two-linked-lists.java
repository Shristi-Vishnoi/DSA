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
        if(headA==null||headB==null){
            return null;
        }
      
        ListNode a=headA;
        ListNode b=headB;

       // if(headA==headB){
        //    return headA;
        //}
        while(a!=null && b!=null){
            a=a.next;
            b=b.next;
        }

        if(a==null){
            int bextralength=0;
            while(b!=null){
                bextralength++;
                b=b.next;
            }
            while(bextralength-->0){
                headB=headB.next;
            }
        }
        else{
            int aextralength=0;
            while(a!=null){
                aextralength++;
                a=a.next;
            }
            while(aextralength-->0){
                headA=headA.next;
            }
        }
        while(headA!=null && headB!=null){
            if(headA==headB){
                return headA;
            }
            else{
              headA=headA.next;
              headB=headB.next;
        }
        }
    return null;
    }
}