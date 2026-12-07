# Linked List

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/4522335

## Concept

A **linked list** is a fundamental data structure used in computer science to store a collection of elements in a linear order. Unlike arrays, linked lists do not require contiguous memory locations for their elements, which allows for efficient insertions and deletions.

#### Advantages of Linked Lists

1. Dynamic Size: The size of a linked list can grow or shrink dynamically, unlike arrays which have a fixed size.
2. Efficient Insertions/Deletions: Inserting or deleting elements, especially at the beginning or middle, is more efficient compared to arrays, where elements need to be shifted.
3. Memory Utilization: Linked lists do not require contiguous memory, so they can be more memory-efficient when dealing with a large number of elements.

#### Disadvantages of Linked Lists

1. Memory Overhead: Each node requires extra memory for the pointer/reference, which can be significant in large lists.
2. No Random Access: Accessing an element by index requires traversal from the head, resulting in an O(n) time complexity, whereas arrays provide O(1) access.
3. Cache Unfriendliness: Due to non-contiguous memory allocation, linked lists are less cache-friendly compared to arrays.

## Patterns

### Basic Operations

#### Traversal/Insertion/Deletion/Searching

1. Traversal:

   - Starting from the head node, visit each node sequentially until you reach the end (null in a singly linked list, or the head in a circular linked list).
   - Time Complexity: **O(n)**, where `n` is the number of nodes in the list.
2. Insertion:

   - At the beginning: Create a new node, point its next to the current head, and update the head to this new node.
   - At the end: Traverse to the end of the list, then create a new node and point the last node's next to this new node.
   - In the middle: Traverse to the desired position, adjust pointers to insert the new node in place.
   - Time Complexity: **O(1)** for inserting at the head, **O(n)** for inserting at the end or in the middle.
3. Deletion:

   - At the beginning: Point the head to the next node, effectively removing the first node.
   - At the end: Traverse to the second-last node, then set its next to `null`.
   - In the middle: Traverse to the node before the one to be deleted, adjust its next pointer to skip the deleted node.
   - Time Complexity: **O(1)** for deleting the head, **O(n)** for deleting the last or a middle node.
4. Searching:

   - Traverse the list and compare each node's data with the target value.
   - Time Complexity: **O(n)**.

### Reversal Problems

#### Reverse the Entire Linked List

##### Approach:

To reverse a singly linked list, you'll need to traverse the list while changing the next pointer of each node to point to the previous node.

1. Initialize Pointers:

   - `prev` as `null`.
   - `current` as `head` (the current node being processed).
   - `next` as `null` (this will temporarily store the next node).
2. Iterate through the List:

   - While `current` is not `null`:

     - Store the next node (`next = current.next`).
     - Reverse the `current` node's pointer (`current.next = prev`).
     - Move `prev` and `current` one step forward (`prev = current` and `current = next`).
3. Update Head:

   - After the loop, `prev` will be the new head of the reversed list.
4. Return the New Head:

   - The function should return `prev`.

```java
public Node reverseList() {
    Node prev = null;
    Node current = head;
    Node next = null;

    while (current != null) {
        next = current.next;   // Store the next node
        current.next = prev;   // Reverse the current node's pointer
        prev = current;        // Move pointers one position forward
        current = next;
    }

    head = prev; // Update the head to the new front of the list
    return head;
}
```

#### Reverse a Part of the Linked List

##### Approach:

1. Skip the First m-1 Nodes:

   - Traverse the list until you reach the node at position m-1. This node will be just before the start of the reversal.
2. Reverse the Sublist from m to n:

   - Use the standard three-pointer technique to reverse the nodes between m and n.
3. Reconnect the Reversed Sublist:

   - After reversing, connect the m-1 node (just before the start of the reversal) to the new head of the reversed sublist.
   - Connect the node at position m (now at the end of the reversed sublist) to the node at position n+1 (the node immediately after the reversed sublist).

```java
public Node reverseBetween(int m, int n) {
    if (head == null || m == n) {
        return head;
    }

    Node dummy = new Node(0);  // Create a dummy node to handle edge cases
    dummy.next = head;
    Node prev = dummy;

    // Step 1: Move `prev` to the node before the `m`th node
    for (int i = 1; i < m; i++) {
        prev = prev.next;
    }

    Node start = prev.next;  // The `m`th node
    Node then = start.next;  // The node after `start`

    // Step 2: Reverse the sublist from m to n
    for (int i = 0; i < n - m; i++) {
        start.next = then.next;
        then.next = prev.next;
        prev.next = then;
        then = start.next;
    }

    return dummy.next;
}
```

#### Reverse Nodes in k-Group

##### Approach:

1. Check if a Group Exists:

   - First, you need to determine if there are at least `k` nodes remaining in the list. If not, leave the nodes as they are.
2. Reverse the Group:

   - If a group of `k` nodes exists, reverse those `k` nodes.
   - Keep track of the connections before and after the group to correctly reconnect the reversed group to the rest of the list.
3. Move to the Next Group:

   - After reversing the current group, move to the next group of `k` nodes and repeat the process.
4. End of List:

   - If fewer than `k` nodes remain at the end, do not reverse those nodes.

```java
 public Node reverseKGroup(Node head, int k) {
    if (head == null || k == 1) {
        return head;
    }

    Node dummy = new Node(0);
    dummy.next = head;

    Node curr = dummy, nex = dummy, pre = dummy;
    int count = 0;

    // Count the number of nodes in the linked list
    while (curr.next != null) {
        curr = curr.next;
        count++;
    }

    // Loop until there are enough nodes to form a complete group of k
    while (count >= k) {
        curr = pre.next;
        nex = curr.next;
        for (int i = 1; i < k; i++) {
            curr.next = nex.next;
            nex.next = pre.next;
            pre.next = nex;
            nex = curr.next;
        }
        pre = curr;
        count -= k;
    }

    return dummy.next;
}
```

### Cycle Detection

#### Detect a Cycle in a Linked List

##### Approach:

The key idea behind Floyd’s Cycle Detection algorithm is to use two pointers:

1. Slow Pointer (Tortoise): Moves one step at a time.
2. Fast Pointer (Hare): Moves two steps at a time.

- If there is a cycle, the fast pointer will eventually meet the slow pointer inside the cycle.
- If there is no cycle, the fast pointer will reach the end of the list (i.e., `null`).

```java
public boolean hasCycle(Node head) {
    if (head == null) {
        return false;
    }

    Node slow = head;
    Node fast = head;

    while (fast != null && fast.next != null) {
        slow = slow.next;         // Move slow pointer by one step
        fast = fast.next.next;    // Move fast pointer by two steps

        if (slow == fast) {
            return true;          // Cycle detected
        }
    }

    return false;  // No cycle
}
```

#### Find the Starting Node of the Cycle

##### Approach:

The approach involves two main steps:

1. Detecting the Cycle:

   - Use the Tortoise and Hare method to detect if a cycle exists.
   - If the slow and fast pointers meet, a cycle exists.
2. Finding the Start of the Cycle:

   - Once a cycle is detected, reset one pointer (`slow`) to the head of the list and keep the other pointer (`fast`) at the meeting point.
   - Move both pointers one step at a time. The point at which they meet again is the starting node of the cycle.

##### Why This Works:

When both pointers meet, the distance from the head to the start of the cycle is equal to the distance from the meeting point to the start of the cycle. By resetting one pointer to the head and moving both pointers at the same speed, they will meet at the starting node of the cycle.

```java
public Node detectCycleStart(Node head) {
    if (head == null || head.next == null) {
        return null;
    }

    Node slow = head;
    Node fast = head;

    // Step 1: Detect if a cycle exists
    while (fast != null && fast.next != null) {
        slow = slow.next;         // Move slow pointer by one step
        fast = fast.next.next;    // Move fast pointer by two steps

        if (slow == fast) {       // Cycle detected
            // Step 2: Find the start of the cycle
            slow = head;          // Move slow pointer to the head
            while (slow != fast) {
                slow = slow.next;
                fast = fast.next;
            }
            return slow;          // Both pointers meet at the start of the cycle
        }
    }

    return null;  // No cycle
}
```

#### Remove the Cycle

- Find the starting node of the cycle using above approach.
- Set the `next` pointer of the node that points back to the start of the cycle to `null`, effectively breaking the cycle.

### Merging and Splitting

#### Merge Two Sorted Linked Lists

##### Approach:

The approach to solving this problem involves the following steps:

1. Initialize Pointers:

   - Use two pointers (`l1` and `l2`) to traverse the two lists.
   - Use a dummy node to help simplify the merging process and a pointer `current` to build the merged list.
2. Merge While Traversing:

   - Compare the current nodes of both lists.
   - Attach the smaller node to the merged list and move the pointer (`l1` or `l2`) forward.
3. Attach the Remaining Part:

   - After one of the lists is exhausted, attach the remaining nodes of the other list to the merged list.
4. Return the Merged List:

   - The merged list starts from the `next` of the dummy node.

```java
public static Node mergeTwoLists(Node l1, Node l2) {
    // Create a dummy node to simplify the merge process
    Node dummy = new Node(0);
    Node current = dummy;

    // Traverse both lists and merge them
    while (l1 != null && l2 != null) {
        if (l1.data <= l2.data) {
            current.next = l1;
            l1 = l1.next;
        } else {
            current.next = l2;
            l2 = l2.next;
        }
        current = current.next;
    }

    // Attach the remaining part of l1 or l2
    if (l1 != null) {
        current.next = l1;
    } else if (l2 != null) {
        current.next = l2;
    }

    // The merged list is in dummy.next
    return dummy.next;
}
```

#### Merge k Sorted Linked Lists

```
Input: lists = [[1,4,5],[1,3,4],[2,6]]
Output: [1,1,2,3,4,4,5,6]
Explanation: The linked-lists are:
[
  1->4->5,
  1->3->4,
  2->6
]
merging them into one sorted list:
1->1->2->3->4->4->5->6
```

### Approach:

1. Initialize a Min-Heap:

   - Use a min-heap to keep track of the smallest element among the current heads of the `k` lists.
   - Insert the head of each list into the min-heap.
2. Merge Lists:

   - Extract the smallest element from the heap, add it to the merged list, and then insert the next element from the list where the smallest element came from into the heap.
   - Repeat this process until the heap is empty.
3. Return the Merged List:

   - The merged list is formed by repeatedly appending the smallest elements from the heap.

```java
public static Node mergeKLists(Node[] lists) {
    if (lists == null || lists.length == 0) {
        return null;
    }

    // Min-heap (priority queue) to store the smallest elements of the lists
    PriorityQueue<Node> minHeap = new PriorityQueue<>((a, b) -> a.data - b.data);

    // Initialize the heap with the head of each list
    for (Node list : lists) {
        if (list != null) {
            minHeap.offer(list);
        }
    }

    // Dummy node to help with the merged list
    Node dummy = new Node(0);
    Node current = dummy;

    // Merge all nodes into one list
    while (!minHeap.isEmpty()) {
        Node smallest = minHeap.poll(); // Get the smallest node
        current.next = smallest;        // Append it to the merged list
        current = current.next;

        if (smallest.next != null) {    // If there is a next node, add it to the heap
            minHeap.offer(smallest.next);
        }
    }

    return dummy.next; // The merged list starts from dummy.next
}
```

#### Split a Linked List into Two Halves

##### Approach:

To split a linked list into two halves, you can use the **slow and fast pointer** technique:

1. Slow and Fast Pointers:

   - Use two pointers, `slow` and `fast`.
   - The `slow` pointer moves one step at a time.
   - The `fast` pointer moves two steps at a time.
2. Finding the Midpoint:

   - By the time the `fast` pointer reaches the end of the list, the `slow` pointer will be at the midpoint of the list.
   - The list can then be split into two halves: one starting from the head and ending at the midpoint, and the other starting from the node after the midpoint.
3. Splitting the List:

   - Break the list by setting the `next` pointer of the node at the midpoint (where `slow` is pointing) to `null`.
   - The two halves are then returned.

```java
public Node[] splitList() {
    if (head == null || head.next == null) {
        return new Node[]{head, null};
    }

    Node slow = head;
    Node fast = head;
    Node prev = null;

    // Move fast pointer two steps and slow pointer one step until fast reaches the end
    while (fast != null && fast.next != null) {
        prev = slow;
        slow = slow.next;
        fast = fast.next.next;
    }

    // Split the list into two halves
    Node firstHalf = head;
    Node secondHalf = slow;

    if (prev != null) {
        prev.next = null;  // Break the list into two halves
    }

    return new Node[]{firstHalf, secondHalf};
}
```

### Palindrome Linked List

#### Check if a Linked List is a Palindrome

##### Approach:

To determine if a linked list is a palindrome, you can use the following steps:

1. Find the Middle of the Linked List:

   - Use the slow and fast pointer technique to find the middle of the linked list.
2. Reverse the Second Half:

   - Reverse the second half of the linked list starting from the middle.
3. Compare the Two Halves:

   - Compare the nodes of the first half with the nodes of the reversed second half.
4. Restore the List (Optional):

   - If required, you can restore the list to its original state by reversing the second half back.
5. Determine the Result:

   - If the two halves match, the linked list is a palindrome; otherwise, it is not.

```java
public boolean isPalindrome() {
    if (head == null || head.next == null) {
        return true;
    }

    // Step 1: Find the middle of the linked list
    Node slow = head;
    Node fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    // Step 2: Reverse the second half of the linked list
    Node secondHalf = reverse(slow);
    Node firstHalf = head;

    // Step 3: Compare the first and second halves
    Node secondHalfCopy = secondHalf; // To restore the list later
    while (secondHalf != null) {
        if (firstHalf.data != secondHalf.data) {
            return false;
        }
        firstHalf = firstHalf.next;
        secondHalf = secondHalf.next;
    }

    // Step 4: Optional - Restore the original list by reversing the second half again
    reverse(secondHalfCopy);

    return true;
}
```

### Finding Intersection

#### Intersection of Two Linked Lists

_(image: image-20240821-145601.png - see Confluence page)_

```
Input: listA = [4,1,8,4,5], listB = [5,6,1,8,4,5]
Output: Intersected at '8'
Explanation: The intersected node's value is 8 (note that this must not be 0 if the two lists intersect).
From the head of A, it reads as [4,1,8,4,5]. From the head of B, it reads as [5,6,1,8,4,5]. There are 2 nodes before the intersected node in A; 
There are 3 nodes before the intersected node in B.
- Note that the intersected node's value is not 1 because the nodes with value 1 in A and B (2nd node in A and 3rd node in B) are different
node references. In other words, they point to two different locations in memory, while the nodes with value 8 in A and B (3rd node in A and 4th node 
in B) point to the same location in memory.
```

##### Approach:

Traverse list B and store the address/reference of each node in a hash table. Then for each node in list A, check whether or not that node exists in the hash table. If it does, return it as it must be the intersection node. If we get to the end of list A without finding an intersection node, return null.

The one thing we need to be careful of is that we're comparing objects of type `Node`. We don't want to compare the values within the nodes; doing this would cause our code to break when two different nodes have the same value.

```java
public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
    Set<ListNode> nodesInB = new HashSet<ListNode>();

    while (headB != null) {
        nodesInB.add(headB);
        headB = headB.next;
    }

    while (headA != null) {
        // if we find the node pointed to by headA,
        // in our set containing nodes of B, then return the node
        if (nodesInB.contains(headA)) {
            return headA;
        }
        headA = headA.next;
    }

    return null;
}
```

### Flattening Linked Lists

#### Flatten a Multilevel Doubly Linked List

##### Example:

- Input:

  ```
  1 - 2 - 3 - 4 - 5 - 6 - null
          |
          7 - 8 - 9 - 10 - null
              |
              11 - 12 - null
  ```
- Output:

  `1 - 2 - 7 - 8 - 11 - 12 - 9 - 10 - 3 - 4 - 5 - 6 - null`

##### Approach:

To flatten the multilevel doubly linked list, you can use an iterative approach with a stack. The idea is to traverse the list, and whenever a node has a `child`, you need to:

1. Store the `next` pointer (if it exists) to revisit after flattening the `child` list.
2. Link the `child` list to the current node and proceed to flatten this child list.
3. Continue with the stored `next` nodes once the child list has been fully integrated.

```java
public Node flatten(Node head) {
    if (head == null) {
        return head;
    }

    Node pseudoHead = new Node(0);
    pseudoHead.next = head;
    head.prev = pseudoHead;

    Node current = head;
    Node prev = pseudoHead;

    while (current != null) {
        if (current.child != null) {
            Node child = current.child;
            Node next = current.next;

            // Flatten the child list and attach it to the current node
            current.next = child;
            child.prev = current;

            // Flatten the child list recursively
            Node tail = flatten(child);

            // If there was a next node, attach it to the tail of the flattened child list
            if (next != null) {
                tail.next = next;
                next.prev = tail;
            }

            // Set the child pointer to null
            current.child = null;
            current = tail; // Move to the end of the flattened child list
        }

        prev = current;
        current = current.next;
    }

    // Detach the pseudo head from the real head
    pseudoHead.next.prev = null;
    return pseudoHead.next;
}
```

### Reordering Linked Lists

#### Reorder List

##### Example:

- **Input**: `1 -> 2 -> 3 -> 4 -> 5 -> null`
- **Output**: `1 -> 5 -> 2 -> 4 -> 3 -> null`

##### Approach:

1. Find the Middle of the Linked List:

   - Use the slow and fast pointer technique to find the middle node of the list.
2. Reverse the Second Half:

   - Reverse the second half of the list starting from the middle node.
3. Merge the Two Halves:

   - Merge the two halves, alternating nodes from the first and the reversed second half.

```java
public void reorderList() {
    if (head == null || head.next == null) {
        return;
    }

    // Step 1: Find the middle of the linked list
    Node slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    // Step 2: Reverse the second half of the list
    Node secondHalf = reverse(slow.next);
    slow.next = null; // Split the list into two halves

    // Step 3: Merge the two halves
    Node firstHalf = head;
    while (secondHalf != null) {
        Node temp1 = firstHalf.next;
        Node temp2 = secondHalf.next;

        firstHalf.next = secondHalf;
        secondHalf.next = temp1;

        firstHalf = temp1;
        secondHalf = temp2;
    }
}
```

#### Odd-Even Linked List

##### Example:

- **Input**: `1 -> 2 -> 3 -> 4 -> 5 -> null`
- **Output**: `1 -> 3 -> 5 -> 2 -> 4 -> null`

##### Approach:

To solve this problem, you can split the linked list into two separate lists: one for the odd-positioned nodes and another for the even-positioned nodes. Then, you can concatenate the even list to the end of the odd list.

1. Initialization:

   - Use two pointers: one (`odd`) to track the odd-indexed nodes and another (`even`) to track the even-indexed nodes.
   - Use a pointer (`evenHead`) to keep track of the head of the even list.
2. Traverse the List:

   - Move the `odd` pointer's `next` to the next odd node and the `even` pointer's `next` to the next even node.
   - Continue this process until you reach the end of the list.
3. Concatenate the Lists:

   - Once all nodes are separated into odd and even lists, link the end of the odd list to the head of the even list.
4. Return the Reordered List:

   - The head of the reordered list is the original head of the list.

```java
public void oddEvenList() {
    if (head == null || head.next == null) {
        return;
    }

    Node odd = head;
    Node even = head.next;
    Node evenHead = even;  // Keep the head of the even list to link later

    // Traverse the list
    while (even != null && even.next != null) {
        odd.next = odd.next.next;
        even.next = even.next.next;
        odd = odd.next;
        even = even.next;
    }

    // Link the end of odd list to the head of even list
    odd.next = evenHead;
}
```

### Deletion Problems

#### Delete Node in a Linked List

##### Approach:

1. Copy the Data:

   - Copy the data from the next node to the current node.
2. Delete the Next Node:

   - Set the `next` pointer of the current node to skip the next node, effectively deleting it.

```java
public void deleteNode(Node node) {
    if (node == null || node.next == null) {
        return;
    }

    // Copy the data from the next node to the current node
    node.data = node.next.data;

    // Delete the next node by skipping it
    node.next = node.next.next;
}
```

#### Remove Nth Node from End

##### Approach:

The key idea is to use two pointers to find the Nth node from the end in one pass:

1. Initialize Two Pointers:

   - Use two pointers, `first` and `second`.
   - Initially, both pointers point to the head of the list.
2. Move the First Pointer:

   - Move the `first` pointer N steps ahead in the list.
3. Move Both Pointers Until First Pointer Reaches the End:

   - Move both pointers (the `first` and `second`) one step at a time until the `first` pointer reaches the end of the list.
   - At this point, the `second` pointer will be pointing to the node just before the Nth node from the end.
4. Delete the Nth Node:

   - Adjust the `next` pointer of the node before the Nth node to skip the Nth node.

##### Edge Cases:

- If `n` is equal to the length of the list, remove the head node.
- If the list is empty, return `null`.

```java
public Node removeNthFromEnd(int n) {
    Node dummy = new Node(0);  // Create a dummy node to handle edge cases
    dummy.next = head;
    Node first = dummy;
    Node second = dummy;

    // Move the first pointer n steps ahead
    for (int i = 0; i < n + 1; i++) {
        first = first.next;
    }

    // Move both pointers until the first pointer reaches the end
    while (first != null) {
        first = first.next;
        second = second.next;
    }

    // Remove the Nth node from the end
    second.next = second.next.next;

    // Return the head of the modified list
    return dummy.next;
}
```

### Sorting Linked Lists

#### Quick Sort Linked List

##### Approach:

To implement Quick Sort on a linked list, we'll follow these steps:

1. Choose a Pivot:

   - The pivot can be any element; for simplicity, we'll often choose the last element as the pivot.
2. Partition the List:

   - Reorder the list so that all elements less than the pivot come before it, and all elements greater than the pivot come after it.
3. Recursively Sort the Sublists:

   - Apply the same process recursively to the sublists before and after the pivot.
4. Combine the Sorted Sublists:

   - Concatenate the sorted sublists and the pivot to get the final sorted list.

```java
public Node quickSort(Node head) {
    if (head == null || head.next == null) {
        return head;
    }

    Node[] partitionResult = partition(head);
    Node left = quickSort(partitionResult[0]);
    Node right = quickSort(partitionResult[2]);

    return concatenate(left, partitionResult[1], right);
}

// Partition the list and return the head of the three parts: less than pivot, pivot, greater than pivot
private Node[] partition(Node head) {
    Node pivot = head;  // Choosing the first element as pivot
    Node lessHead = null, lessTail = null;
    Node greaterHead = null, greaterTail = null;
    Node equalHead = null, equalTail = null;

    Node current = head;
    while (current != null) {
        if (current.data < pivot.data) {
            if (lessHead == null) {
                lessHead = lessTail = current;
            } else {
                lessTail.next = current;
                lessTail = current;
            }
        } else if (current.data > pivot.data) {
            if (greaterHead == null) {
                greaterHead = greaterTail = current;
            } else {
                greaterTail.next = current;
                greaterTail = current;
            }
        } else {
            if (equalHead == null) {
                equalHead = equalTail = current;
            } else {
                equalTail.next = current;
                equalTail = current;
            }
        }
        current = current.next;
    }

    if (lessTail != null) {
        lessTail.next = null;
    }
    if (greaterTail != null) {
        greaterTail.next = null;
    }
    if (equalTail != null) {
        equalTail.next = null;
    }

    return new Node[] { lessHead, equalHead, greaterHead };
}

// Function to concatenate three lists: left, pivot, right
private Node concatenate(Node left, Node pivot, Node right) {
    Node head = null;
    Node tail = null;

    if (left != null) {
        head = left;
        tail = getTail(left);
        tail.next = pivot;
    } else {
        head = pivot;
        tail = getTail(pivot);
    }

    tail.next = right;
    return head;
}

// Helper function to get the tail node of a list
private Node getTail(Node node) {
    while (node != null && node.next != null) {
        node = node.next;
    }
    return node;
}
```

#### Insertion Sort Linked List

##### Approach:

The approach for implementing Insertion Sort on a linked list is similar to how it works for arrays, but with pointer manipulation instead of index manipulation.

1. Initialize a New Sorted List:

   - Start with an empty sorted list.
2. Traverse the Original List:

   - Take each element from the original list and insert it into its correct position in the sorted list.
3. Insertion Process:

   - For each node in the original list, find the correct position in the sorted list by comparing it with existing nodes and insert it there.
4. Continue Until the Original List is Empty:

   - Once all elements have been processed, the sorted list contains the elements in sorted order.

```java
public Node insertionSort(Node head) {
    if (head == null || head.next == null) {
        return head;
    }

    Node sorted = null; // Start with an empty sorted list
    Node current = head;

    // Traverse the original list and insert each node into the sorted list
    while (current != null) {
        Node next = current.next;  // Store next node to proceed with later
        sorted = sortedInsert(sorted, current);
        current = next;
    }

    return sorted;  // Sorted list's head
}

// Function to insert a node into the sorted list
private Node sortedInsert(Node sorted, Node newNode) {
    if (sorted == null || sorted.data >= newNode.data) {
        newNode.next = sorted;
        return newNode;
    } else {
        Node current = sorted;
        // Locate the node before the point of insertion
        while (current.next != null && current.next.data < newNode.data) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
    }
    return sorted;
}
```

#### Merge Sort Linked List

##### Approach:

The approach to applying Merge Sort to a linked list involves the following steps:

1. Divide the List:

   - Use the slow and fast pointer technique to find the middle of the list. This splits the list into two halves.
2. Recursively Sort Both Halves:

   - Recursively apply the merge sort to both halves of the list.
3. Merge the Two Sorted Halves:

   - Merge the two sorted halves back together into a single sorted list.

```java
public Node mergeSort(Node head) {
    // Base case: if the list is empty or has only one element, it is already sorted
    if (head == null || head.next == null) {
        return head;
    }

    // Step 1: Split the list into two halves
    Node middle = getMiddle(head);
    Node nextOfMiddle = middle.next;

    middle.next = null;  // Split the list into two halves

    // Step 2: Recursively sort both halves
    Node left = mergeSort(head);
    Node right = mergeSort(nextOfMiddle);

    // Step 3: Merge the sorted halves
    return sortedMerge(left, right);
}

// Function to merge two sorted linked lists
private Node sortedMerge(Node left, Node right) {
    if (left == null) {
        return right;
    }
    if (right == null) {
        return left;
    }

    Node result;

    if (left.data <= right.data) {
        result = left;
        result.next = sortedMerge(left.next, right);
    } else {
        result = right;
        result.next = sortedMerge(left, right.next);
    }

    return result;
}

// Function to find the middle of the linked list using the slow and fast pointer method
private Node getMiddle(Node head) {
    if (head == null) {
        return head;
    }

    Node slow = head;
    Node fast = head.next;

    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    return slow;
}
```

### Design

#### LRU Cache

*LRU (Least Recently Used) Cache* is a popular cache eviction algorithm that discards the least recently used items first when the cache reaches its capacity. The idea is to keep track of the order in which items are accessed and remove the item that was least recently accessed when the cache is full.

To implement an LRU cache efficiently, you typically use a combination of:

1. Doubly Linked List: To maintain the order of access. The most recently accessed item is moved to the front (head) of the list, and the least recently accessed item is at the back (tail) of the list.
2. HashMap: To store the cache items with quick access, allowing O(1) time complexity for both insertion and lookup.

#### Components of LRU Cache:

- Capacity: Maximum number of items the cache can hold.
- Doubly Linked List:

  - Head: The most recently accessed item.
  - Tail: The least recently accessed item.
- HashMap: Stores the key and reference to the corresponding node in the linked list.

#### Operations:

1. Get(key):

   - Fetch the value for the given key. If the key exists, move the corresponding node to the head of the linked list (marking it as most recently used).
   - If the key does not exist, return `-1`.
2. Put(key, value):

   - Insert or update the value for the given key. If the key already exists, update the value and move the node to the head of the linked list.
   - If the key does not exist and the cache is at capacity, remove the node at the tail (least recently used) before inserting the new node.

```java
class LRUCache {
    class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final HashMap<Integer, Node> map;
    private final Node head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(-1, -1);  // Dummy head
        this.tail = new Node(-1, -1);  // Dummy tail
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        // Move the accessed node to the head of the list
        Node node = map.get(key);
        remove(node);
        insertToHead(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            // Update the existing node and move it to the head
            Node node = map.get(key);
            node.value = value;
            remove(node);
            insertToHead(node);
        } else {
            if (map.size() == capacity) {
                // Remove the least recently used (LRU) node
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            // Insert the new node at the head
            Node newNode = new Node(key, value);
            map.put(key, newNode);
            insertToHead(newNode);
        }
    }

    private void remove(Node node) {
        // Remove node from the doubly linked list
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertToHead(Node node) {
        // Insert node right after the head
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}
```

