package com.example.coding.datastructures.linkedlist.exercises.optional;

/**
 * Problem: Intersection of Two Linked Lists
 *
 * Given the heads of two singly linked lists headA and headB, return the node
 * at which the two lists intersect (by reference identity). If the two linked lists have no
 * intersection at all, return null.
 *
 * Constraints:
 * - Number of nodes in list A and list B is in the range [1, 3 * 10^4]
 * - 1 <= Node.val <= 10^5
 * - The linked lists must retain their original structure after the function returns
 *
 * Examples:
 * - Input: listA = [4, 1, 8, 4, 5], listB = [5, 6, 1, 8, 4, 5] sharing [8, 4, 5]
 * Output: Node(8)
 * Explanation: The nodes with value 1 in listA (index 1) and listB (index 2) are distinct node objects; the first shared reference is Node(8), reached after 2 steps in A and 3 steps in B.
 * - Input: listA = [2, 6, 4], listB = [1, 5] (disjoint)
 * Output: null
 * Explanation: List A (2 -> 6 -> 4) and list B (1 -> 5) share no node references, so traversal reaches the end of both lists and returns null.
 *
 * Technique practised: Finding Intersection — HashSet Reference Lookup or Two-Pointer Switching
 * (see LinkedList.md, section "Patterns > Finding Intersection > Intersection of Two Linked Lists").
 */
public class P07_IntersectionOfTwoLinkedLists {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * Returns the intersection node of two singly linked lists, or null if they do not intersect.
     *
     * @param headA the head of the first list
     * @param headB the head of the second list
     * @return the shared intersection ListNode, or null
     */
    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        // TODO: Use a HashSet of node references or two pointers switching heads upon reaching null
        return null;
    }

    public static void main(String[] args) {
        ListNode shared = buildChain(8, 4, 5);
        ListNode headA1 = attach(buildChain(4, 1), shared);
        ListNode headB1 = attach(buildChain(5, 6, 1), shared);
        runTest("intersecting lists", headA1, headB1, shared);

        ListNode headA2 = buildChain(2, 6, 4);
        ListNode headB2 = buildChain(1, 5);
        runTest("disjoint lists with distinct values", headA2, headB2, null);

        ListNode sharedHead = buildChain(1, 2, 3);
        runTest("same head reference", sharedHead, sharedHead, sharedHead);

        runTest("one list null", buildChain(1, 2), null, null);
    }

    private static void runTest(String name, ListNode headA, ListNode headB, ListNode expected) {
        ListNode actual = getIntersectionNode(headA, headB);
        boolean passed = (actual == expected);
        System.out.printf("[%s] %s | expected=%s | actual=%s%n",
                passed ? "PASS" : "FAIL", name, formatNode(expected), formatNode(actual));
    }

    private static String formatNode(ListNode node) {
        return node == null ? "null" : "Node(" + node.val + ")";
    }

    private static ListNode buildChain(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    private static ListNode attach(ListNode prefix, ListNode suffix) {
        if (prefix == null) {
            return suffix;
        }
        ListNode curr = prefix;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = suffix;
        return prefix;
    }
}
