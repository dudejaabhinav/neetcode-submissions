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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode prev = null;
        ListNode head = null;
        while(list1 != null && list2 != null){
            ListNode newNode = new ListNode();
            if(list1.val <= list2.val){
                newNode.val = list1.val;
                list1 = list1.next;
            } else {
                newNode.val = list2.val;
                list2 = list2.next;
            }
            if(prev != null){
                prev.next = newNode;
            }
            if(head == null){
                head = newNode;
            }
            prev = newNode;
        }
        while(list1 != null){
            ListNode newNode = new ListNode();
            newNode.val = list1.val;
            list1 = list1.next;
            if(prev != null){
                prev.next = newNode;
            }
            if(head == null){
                head = newNode;
            }
            prev = newNode;
        }
        while(list2 != null){
            ListNode newNode = new ListNode();
            newNode.val = list2.val;
            list2 = list2.next;
            if(prev != null){
                prev.next = newNode;
            }
            if(head == null){
                head = newNode;
            }
            prev = newNode;
        }
        return head;
    }
}