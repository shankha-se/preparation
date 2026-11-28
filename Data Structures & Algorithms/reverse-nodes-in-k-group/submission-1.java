class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1) {
            return head;
        }

        // Find the first node after this group.
        ListNode nextGroup = head;
        for (int i = 0; i < k; i++) {
            if (nextGroup == null) {
                return head; // Fewer than k nodes remain.
            }
            nextGroup = nextGroup.next;
        }

        // Reverse exactly k nodes.
        ListNode newHead = reverseFirstKNodes(head, k);

        // The original head is now the group's tail.
        head.next = reverseKGroup(nextGroup, k);

        return newHead;
    }

    private ListNode reverseFirstKNodes(ListNode head, int k) {
        ListNode previous = null;
        ListNode current = head;

        for (int i = 0; i < k; i++) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }

        return previous;
    }
}