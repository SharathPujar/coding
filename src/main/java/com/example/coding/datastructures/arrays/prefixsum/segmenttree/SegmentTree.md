# Segment Tree

Source: https://spujar.atlassian.net/wiki/spaces/coding/pages/47677571/Segment+Tree

## Concept

A segment tree is a data structure that supports two operations: processing a range **query** and **updating** an array value. Segment trees can support sum queries, minimum and maximum queries and many other queries so that both operations work in O(log n) time.

_(image: image-20240627-151104.png - see Confluence page)_

### Implementation (Sum)

Initialize tree using array size `tree = new int[2 * size + 1];`

1. **Build tree**

For a given array and the range,

1. if range is 1 (leaf node) - update tree node's value with array's value
2. else update node's value with summation of it's children's values

Initiate tree building with `buildTree(array, 0, 0, size - 1);`

```java
private void buildTree(int[] array, int treeIndex, int left, int right) {
    if (left == right) {
        tree[treeIndex] = array[left];
        return;
    }
    int mid = left + (right - left) / 2;
    buildTree(array, 2 * treeIndex + 1, left, mid);
    buildTree(array, 2 * treeIndex + 2, mid + 1, right);
    tree[treeIndex] = tree[2 * treeIndex + 1] + tree[2 * treeIndex + 2];
}
```

2. **Process range query**

For a given query range,

1. it can totally overlap with tree's node range - we return the node's value
2. it does not overlap - we return 0
3. it partially overlaps - we add results from left and right subtree.

Initiate query with `query(0, 0, size - 1, left, right);`

```java
private int query(int treeIndex, int left, int right, int queryLeft, int queryRight) {
    // total overlap
    if (queryLeft <= left && right <= queryRight)
        return tree[treeIndex];
    // no overlap
    if (right < queryLeft || left > queryRight) {
        return 0;
    }
    // partial overlap
    int mid = left + (right - left) / 2;
    return query(2 * treeIndex + 1, left, mid, queryLeft, queryRight) +
            query(2 * treeIndex + 2, mid + 1, right, queryLeft, queryRight);
}
```

3. **Updating a Value**

For a given position and difference to be updated

1. it is out of range of tree node's range - do nothing
2. it falls in range of tree's node -

i. update node value  
ii. update it's children's value

Initiate query with `update(0, 0, size - 1, pos, diff);`

```java
private void update(int treeIndex, int left, int right, int pos, int diff) {
    // position is out of range
    if (pos < left || pos > right) return;
    // position is in range
    tree[treeIndex] += diff;
    if (left != right) {
        int mid = left + (right - left) / 2;
        update(2 * treeIndex + 1, left, mid, pos, diff);
        update(2 * treeIndex + 2, mid + 1, right, pos, diff);
    }
}
```
