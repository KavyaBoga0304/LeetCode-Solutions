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
    public ListNode sortList(ListNode head) {
        if(head == null || head.next==null) return head;
        ListNode middle = findMiddle(head);
        ListNode leftHead = head;
        ListNode rightHead = middle.next;
        middle.next = null;
        leftHead = sortList(leftHead);
        rightHead = sortList(rightHead);
        return mergeOfTwoLists(leftHead,rightHead); 
        
    }
    public ListNode mergeOfTwoLists(ListNode list1,ListNode list2){
         ListNode dummy = new ListNode(0);
       ListNode curr = dummy;
       while(list1!=null && list2!=null){
        if(list1.val<=list2.val){
            curr.next = list1;
            list1 = list1.next;
        }
        else{
            curr.next = list2;
            list2 =list2.next;
        }
        curr = curr.next;
       }
       if(list1!=null){
        curr.next = list1;
       }
       else{
        curr.next = list2;
       }
       return dummy.next;
    }
    public ListNode findMiddle(ListNode head) {
        ListNode slow = head,fast = head.next;
        while(fast!=null && fast.next!=null){
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
    }
}