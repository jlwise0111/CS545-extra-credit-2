import java.util.List;

/**
 * From LeetCode: https://leetcode.com/problems/palindrome-linked-list/
 */
public class PalindromeLinkedList {
    public boolean isPalindrome(ListNode head) {

        if (head == null || head.next == null) {
            return true;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode prev = null;
        ListNode curr = slow;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        ListNode secondHalf = prev;
        ListNode firstHalf = head;

        while (secondHalf != null) {
            if (firstHalf.val == secondHalf.val) {
                firstHalf = firstHalf.next;
                secondHalf = secondHalf.next;
            } else {
                return false;
            }
        }

        return true;
    }
}