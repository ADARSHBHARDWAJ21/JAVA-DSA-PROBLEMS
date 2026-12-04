
class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        if (head == null || head.next == null) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode temp = dummy;
        ListNode curr = head;

        while (curr != null) {

            // Check if current value is duplicated
            if (curr.next != null && curr.val == curr.next.val) {

                int duplicate = curr.val;

                // Skip all nodes having duplicate value
                while (curr != null && curr.val == duplicate) {
                    curr = curr.next;
                }

                temp.next = curr;
            }

            else {
                temp = curr;
                curr = curr.next;
            }
        }

        return dummy.next;
    }
}
