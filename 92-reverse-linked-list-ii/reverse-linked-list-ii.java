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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }

        ListNode before = null;
        ListNode current = head;

        for (int i = 1; i < left; i++) {
            before = current;
            current = current.next;
        }

        ListNode subhead = current;
        ListNode prev = null;

        int nodesToReverse = right - left + 1;
        for (int i = 0; i < nodesToReverse; i++) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        if (before != null) {
            before.next = prev;
        } else {
            head = prev;
        }

        subhead.next = current;
        return head;
    }
}