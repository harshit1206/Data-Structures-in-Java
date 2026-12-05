# Insertion Sort in Java

## What is Insertion Sort?

Insertion Sort is a sorting algorithm that builds the sorted array one element at a time.

It takes an element from the unsorted portion and inserts it into its correct position in the sorted portion.

Think of arranging playing cards in your hand.

## Working

1. Assume the first element is already sorted.
2. Pick the next element. This is called the **key**.
3. Compare the key with the elements before it.
4. Shift all elements greater than the key one position to the right.
5. Insert the key at its correct position.
6. Repeat until the entire array is sorted.

## Example

**Input:**

```text
[5, 3, 6, 2, 1]
```

| Pass | Key | Array after insertion |
|---|---:|---|
| Initial | — | [5, 3, 6, 2, 1] |
| 1 | 3 | [3, 5, 6, 2, 1] |
| 2 | 6 | [3, 5, 6, 2, 1] |
| 3 | 2 | [2, 3, 5, 6, 1] |
| 4 | 1 | [1, 2, 3, 5, 6] |

**Output:**

```text
[1, 2, 3, 5, 6]
```

## Java Implementation

```java
import java.util.Arrays;

public class InsertionSort {

    static void insertion(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {

        int[] arr = {5, 3, 6, 2, 1};

        insertion(arr);

        System.out.println(Arrays.toString(arr));
    }
}
```

## How the Code Works

- `i = 1`: Starts from the second element because the first element is already considered sorted.
- `key = arr[i]`: Stores the element that needs to be inserted.
- `j = i - 1`: Starts comparing from the previous element.
- `arr[j] > key`: Checks whether the previous element is greater than the key.
- `arr[j + 1] = arr[j]`: Shifts the greater element one position right.
- `arr[j + 1] = key`: Places the key in its correct position.

## Time and Space Complexity

| Case | Time Complexity |
|---|---|
| Best Case | O(n) |
| Average Case | O(n²) |
| Worst Case | O(n²) |

**Space Complexity:** O(1)

## Important Points

- Insertion Sort is an **in-place sorting algorithm**.
- It is a **stable sorting algorithm**.
- Best case occurs when the array is already sorted.
- It performs well on small or nearly sorted arrays.
- It shifts elements instead of repeatedly swapping them.
- It is generally more efficient than Bubble Sort and Selection Sort for small, nearly sorted inputs.

[Back to Main README](../README.md)