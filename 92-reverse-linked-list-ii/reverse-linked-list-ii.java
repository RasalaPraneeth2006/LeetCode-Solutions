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

        List<Integer> subList = new ArrayList<>();
        ListNode curr = head;
        int pos = 1;

        while (curr != null && pos <= right) {
            if (pos >= left) {
                subList.add(curr.val);
            }
            curr = curr.next;
            pos++;
        }

        Collections.reverse(subList);

        curr = head;
        pos = 1;
        int idx = 0;

        while (curr != null && pos <= right) {
            if (pos >= left) {
                curr.val = subList.get(idx++);
            }
            curr = curr.next;
            pos++;
        }

        return head;
    
    }
}