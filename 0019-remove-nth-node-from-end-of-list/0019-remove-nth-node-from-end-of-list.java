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
        ListNode curr = head;
        int len = 1;
        if(head == null) return head;
        while(curr.next!=null){
            curr = curr.next;
            len++;
        }
        int idx = (len - n);
        if(idx == 0) return head.next;
        int count = 0;
        ListNode temp = head;
        while(temp!=null&&temp.next!=null){
            count++;
            if(count == idx){
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;
        }
        return head;
    }
}