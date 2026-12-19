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
    public boolean hasCycle(ListNode head) {
       Map<ListNode, Integer> nodeToIdx = new HashMap<>();
       ListNode node = head;
       int idx=0;
       while(node != null){
        if(nodeToIdx.containsKey(node)){
            return true;
        }
        nodeToIdx.put(node, idx);
        idx++;
        node = node.next;
       }
       return false;
    }
}
