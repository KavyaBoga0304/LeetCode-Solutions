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
    public ListNode removeNodes(ListNode head) {
        ListNode temp = reverseList(head);
        ListNode curr = temp;
        int rightMax = temp.val;
        while(curr!=null && curr.next!=null){
            if(curr.next.val < rightMax){
                curr.next = curr.next.next;
            }
            else{
                curr = curr.next;
                rightMax = curr.val;
            }

        }
        return reverseList(temp);
        
        
    }
    public ListNode reverseList(ListNode head){
        ListNode curr = head;
        ListNode prev = null;
        while(curr!=null){
            ListNode front = curr.next;
            curr.next = prev;
            prev = curr;
            curr = front;
        }
        return prev;
    }
}