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
        if(head == null) {
            return false;
        }

        ListNode curr = head;
        ListNode doubleCurr = head;

        while(curr != null && doubleCurr != null && doubleCurr.next != null) {
            if(doubleCurr.next == curr) {
                return true;
            }

            curr = curr.next;
            doubleCurr = doubleCurr.next.next;
        }
        return false;
    }
}
