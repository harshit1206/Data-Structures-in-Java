# Selection Sort in Java

## What is Selection Sort?

Selection Sort is a sorting algorithm that repeatedly finds the **smallest element** from the unsorted part of an array and places it at the beginning.

It divides the array into two parts:

- **Sorted part:** Elements already placed in their correct positions.
- **Unsorted part:** Elements that still need to be sorted.

## Working

1. Find the minimum element in the unsorted portion.
2. Swap it with the first element of the unsorted portion.
3. Move the sorted boundary one position forward.
4. Repeat until the array is sorted.

## Example

**Input:**

```text
[5, 3, 6, 2, 1]
```

| Pass | Minimum | Array after swapping |
|---|---:|---|
| 1 | 1 | [1, 3, 6, 2, 5] |
| 2 | 2 | [1, 2, 6, 3, 5] |
| 3 | 3 | [1, 2, 3, 6, 5] |
| 4 | 5 | [1, 2, 3, 5, 6] |

**Output:**

```text
[1, 2, 3, 5, 6]
```

## Java Implementation

This implementation finds the maximum element and places it at the end of the unsorted portion.

```java
import java.util.Arrays;

public class SelectionSort {

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void selection(int[] arr) {

        for (int i = 0; i < arr.length; i++) {

            int last = arr.length - 1 - i;
            int max = 0;

            for (int j = 0; j <= last; j++) {
                if (arr[j] > arr[max]) {
                    max = j;
                }
            }

            swap(arr, max, last);
        }
    }

    public static void main(String[] args) {

        int[] arr = {5, 3, 6, 2, 1};

        selection(arr);

        System.out.println(Arrays.toString(arr));
    }
}
```

## Time and Space Complexity

| Case | Time Complexity |
|---|---|
| Best Case | O(n²) |
| Average Case | O(n²) |
| Worst Case | O(n²) |

**Space Complexity:** O(1)

## Important Points

- Selection Sort is an **in-place sorting algorithm**.
- It performs at most `n - 1` swaps.
- It performs O(n²) comparisons in all cases.
- It is generally **not stable** in its standard implementation.
- Unlike Bubble Sort, it does not become O(n) when the array is already sorted.

[Back to Main README](../README.md)