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
    public int getDecimalValue(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        while(curr!=null){
            ListNode front = curr.next;
            curr.next = prev;
            prev = curr;
            curr = front;
        }
        int count = 0;
        ListNode temp = prev;
        int sum = 0;
        while(temp!=null){
            sum+=(temp.val)*Math.pow(2,count);
            count++;
            temp = temp.next;    
        }
         return sum;
        
    }
}