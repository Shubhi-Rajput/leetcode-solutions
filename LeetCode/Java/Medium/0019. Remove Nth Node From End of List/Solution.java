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
        int count = 0;
        ListNode temp = head;

        // Step 1: Count total nodes
        while(temp != null) {
            count++;
            temp = temp.next;
        }

        // Step 2: If head needs to be deleted
        if(count == n) {
            return head.next;
        }

        // Step 3: Reach the node before the one to delete
        temp = head;
        ListNode t = head;

        for(int i = 1; i < count - n; i++) {
            temp = temp.next;
        }
        // Step 4: Delete the node
        temp.next = temp.next.next;
        return head;
    }
}