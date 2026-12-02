class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp = head;
        int len = 0;

        while (temp != null) {
            temp = temp.next;
            len++;
        }

        // Edge case: removing the head node
        if (len == n) return head.next;

        // Stop at the node right before the target node (len - n)
        temp = head;
        for (int i = 1; i < len - n; i++) {
            temp = temp.next;
        }

        // Deletion
        temp.next = temp.next.next;
        return head;
    }
}