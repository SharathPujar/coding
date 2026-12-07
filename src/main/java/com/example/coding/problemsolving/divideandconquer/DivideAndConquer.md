# Divide and Conquer

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/236322828

The divide & conquer strategy is a recursive algorithm design technique that involves breaking down a problem into smaller subproblems, solving each subproblem independently, and combining the solutions to obtain the final result.

1. **Divide:** Break the original problem into smaller, more manageable subproblems. This step can often be represented by recursively calling the same algorithm on the subproblems.
2. **Conquer:** Solve the subproblems independently. If the subproblems are small enough, they can be solved directly using a base case or a simple algorithm.
3. **Combine:** Combine the subproblems' solutions to obtain the final solution to the original problem. This step may involve merging or aggregating the subproblem solutions or applying additional operations to obtain the desired result.

### Classic Problems

1. **Merge Sort:** A sorting algorithm divides the input array into two halves, recursively sorts each half, and then merges the two sorted halves to obtain a sorted array.
2. **Quick Sort:** Another sorting algorithm partitions the input array based on a selected pivot element, recursively sorts the subarrays on either side of the pivot, and combines them to get the final sorted array.
3. **Binary Search:** It is an efficient search algorithm for finding a target value in a sorted array. The algorithm repeatedly divides the search space in half and narrows down the search range based on the comparison of the target value with the middle element.
4. **Strassen's Matrix Multiplication:** This algorithm is an efficient way of multiplying matrices by recursively dividing them into smaller submatrices and combining the results using a set of mathematical operations.
5. **Closest Pair:** A problem involves finding the two closest points among a set of points in a two-dimensional space. The divide and conquer strategy can be applied by recursively dividing the points and merging the solutions to find the closest pair.

