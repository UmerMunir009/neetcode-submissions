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
    public void reorderList(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;

        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode second=slow.next;
        slow.next=null;

        ListNode prev=null;
        while(second!=null){
          ListNode next=second.next;
          second.next=prev;
          prev=second;
          second=next;
        }

        ListNode secRev=prev;

        ListNode dummy=new ListNode(0);
        ListNode current=dummy;

        while(head !=null && secRev !=null){
            ListNode next1=head.next;
            ListNode next2=secRev.next;

            current.next=head;
            current=current.next;

            current.next=secRev;
            current=current.next;

            head=next1;
            secRev=next2;
        }

        current.next=head;
    }
}

