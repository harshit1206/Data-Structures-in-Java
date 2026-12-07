# Cycle Sort in Java

## What is Cycle Sort?

Cycle Sort is an in-place sorting algorithm that places every element at its correct index.

For an array containing numbers from `1` to `n`, the correct index of an element is:

```java
correctIndex = arr[i] - 1;
```

## Working

1. Start from index `0`.
2. Check whether the current element is at its correct index.
3. If `i == arr[i] - 1`, move to the next index.
4. Otherwise, swap the current element with the element at its correct index.
5. Repeat until the array is sorted.

## Example

**Input:** `[5, 3, 2, 1, 4]`

| Step | Operation | Array |
|---|---|---|
| Initial | Given array | `[5,3,2,1,4]` |
| 1 | Swap 5 with index 4 | `[4,3,2,1,5]` |
| 2 | Swap 4 with index 3 | `[1,3,2,4,5]` |
| 3 | Move to next index | `[1,3,2,4,5]` |
| 4 | Swap 3 with index 2 | `[1,2,3,4,5]` |

**Output:** `[1, 2, 3, 4, 5]`

## Java Code

```java
public static void Cycle(int[] arr) {
    int i = 0;
    int end = arr.length - 1;

    while (i < end) {
        if (i == arr[i] - 1) {
            i++;
        } else {
            Swap(arr, i, arr[i] - 1);
        }
    }
}
```

## Complexity

- **Time Complexity:** O(n²) worst case
- **Space Complexity:** O(1)
- **In-place:** Yes
- **Stable:** No

## Important Points

- Places elements directly at their correct indices.
- Uses swapping instead of repeatedly shifting elements.
- Works with distinct numbers from `1` to `n` in this implementation.
- Minimizes unnecessary writes compared with many other sorting algorithms.

[Back to Main README](../README.md)