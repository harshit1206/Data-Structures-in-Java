# Bubble Sort

**Topic:** Sorting Algorithms  
**Language:** Java

## Approach
1. Traverse the array using an outer loop.
2. Compare adjacent elements using an inner loop.
3. If the current element is greater than the next element, swap them.
4. After each pass, the largest unsorted element moves to its correct position.
5. Use a `swapped` boolean to check whether any swapping occurred.
6. If no swaps occur in a pass, stop early because the array is already sorted.

## Code
```java
import java.util.Arrays;

public class BubbleSort {
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void bubble(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            boolean swapped = false;

            for (int j = 1; j < arr.length - i; j++) {
                if (arr[j] < arr[j - 1]) {
                    swap(arr, j, j - 1);
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 3, 6, 2, 1};
        bubble(arr);
        System.out.println(Arrays.toString(arr));
    }
}
```

## Remember
- Bubble Sort compares adjacent elements.
- The largest unsorted element moves to the end after each pass.
- `swapped` helps optimize the algorithm by stopping early.
- It is an in-place and stable sorting algorithm.

## Complexity
- **Best Time:** `O(n)` — Array is already sorted.
- **Average Time:** `O(n²)`.
- **Worst Time:** `O(n²)` — Array is in reverse order.
- **Space:** `O(1)` — Uses constant extra space.