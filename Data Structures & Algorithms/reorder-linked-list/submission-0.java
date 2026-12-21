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
        ListNode currNode = head;
        while(currNode != null && currNode.next !=null){
            ListNode last = currNode.next;
            ListNode secondLast = currNode;
            while(last.next != null){
                secondLast = last;
                last = last.next;
            }
            if(currNode.next == last){
                break;
            }
            last.next = currNode.next;
            currNode.next = last;
            secondLast.next = null;
            currNode = last.next;
        }
    }
}
