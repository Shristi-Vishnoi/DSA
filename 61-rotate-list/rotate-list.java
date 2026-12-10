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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null||k==0){
            return head;
        }
        int len=1;
        ListNode temp=head;
        while(temp.next!=null){
            len++;
            temp=temp.next;
        }
        //make ll circular
        temp.next=head;
       //calculate the steps
        k=k%len;
       for(int i=0;i<=len-k-1;i++){
          temp=temp.next;
       }
       ListNode forward=temp.next;
       temp.next=null;

       return forward;
    }
}