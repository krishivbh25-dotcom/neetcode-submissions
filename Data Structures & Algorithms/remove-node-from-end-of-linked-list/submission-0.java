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
    public ListNode removeNthFromEnd(ListNode head, int n) {
     if(head == null || n < 1){
        return head;
     }
     int count = 0;
     ListNode current = head;

     while (current != null) {
        count++;
        current = current.next;
     }
     if(n == count){
        return head.next;
     }
     int remove = count - n;
     ListNode removed = head;
     for(int i = 0 ; i < remove -1 ; i++){
       removed = removed.next;
     }
     removed.next = removed.next.next;
     return head;
    }
}
