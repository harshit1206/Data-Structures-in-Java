# Java Pattern Programming

Practicing pattern problems in Java to improve loop logic, nested loops, and problem-solving skills.

## Class: `Patterns`

### Pattern 1 – Square Star Pattern

**Code**
```java
static void pattern1(int num) {
    for (int i = 0; i < num; i++) {
        for (int j = 0; j < num; j++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
```

**Output (num = 4)**
```text
****
****
****
****
```

**Logic:**
- Outer loop controls rows.
- Inner loop prints `num` stars in each row.
- Produces a square pattern.

---

### Pattern 2 – Increasing Star Triangle

**Code**
```java
static void pattern2(int num) {
    for (int i = 0; i < num; i++) {
        for (int j = 0; j < i; j++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
```

**Output (num = 4)**
```text

*
**
***
```

**Logic:**
- Outer loop controls rows.
- Inner loop prints `i` stars.
- Each row has one more star than the previous row.

---

### Pattern 3 – Decreasing Star Triangle

**Code**
```java
static void pattern3(int num) {
    for (int i = 0; i < num; i++) {
        for (int j = num; j > i; j--) {
            System.out.print("* ");
        }
        System.out.println();
    }
}
```

**Output (num = 4)**
```text
* * * *
* * *
* *
*
```

**Logic:**
- Outer loop controls rows.
- Inner loop starts from `num` and decreases.
- Each row prints fewer stars.

---

### Pattern 4 – Increasing Number Triangle

**Code**
```java
static void pattern4(int num) {
    for (int i = 0; i <= num; i++) {
        for (int j = 1; j < i; j++) {
            System.out.print(j);
        }
        System.out.println();
    }
}
```

**Output (num = 4)**
```text

1
12
123
1234
```

**Logic:**
- Outer loop controls rows.
- Inner loop prints numbers from `1` to `i - 1`.
- Each row contains an increasing sequence of numbers.

---

### Pattern 5 – Increasing and Decreasing Star Triangle

**Code**
```java
static void pattern5(int n) {
    for (int i = 1; i < 2 * n; i++) {
        int stars = i <= n ? i : 2 * n - i;

        for (int j = 1; j <= stars; j++)
            System.out.print("*");

        System.out.println();
    }
}
```

**Output (n = 4)**
```text
*
**
***
****
***
**
*
```

**Logic:**
- Uses one outer loop for both increasing and decreasing patterns.
- If `i <= n`, stars equal `i`.
- Otherwise, stars equal `2 * n - i`.
- The ternary operator selects the number of stars.

---

### Pattern 6 – Right-Aligned Increasing Star Triangle

**Code**
```java
static void pattern6(int n) {
    for (int i = 1; i <= n; i++) {
        for (int j = n; j > i; j--) {
            System.out.print(" ");
        }
        for (int k = 0; k < i; k++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
```

**Output (n = 4)**
```text
   *
  **
 ***
****
```

**Logic:**
- First inner loop prints spaces.
- Second inner loop prints stars.
- Spaces decrease while stars increase.
- This right-aligns the triangle.

---

### Pattern 7 – Left-Spaced Decreasing Star Triangle

**Code**
```java
static void pattern7(int n) {
    for (int i = 1; i <= n; i++) {
        for (int j = 0; j < i; j++) {
            System.out.print(" ");
        }
        for (int k = n; k > i; k--) {
            System.out.print("*");
        }
        System.out.println();
    }
}
```

**Output (n = 4)**
```text
 ****
  ***
   **
    *
```

**Logic:**
- First inner loop prints increasing spaces.
- Second inner loop prints decreasing stars.
- Produces a decreasing triangle shifted to the right.

---

## Concepts Practiced

| Concept | Used in |
|---|---|
| Nested loops | Patterns 1–7 |
| Row and column logic | Patterns 1–7 |
| Increasing loops | Patterns 2, 4, 5 |
| Decreasing loops | Patterns 3, 5, 7 |
| Spaces and alignment | Patterns 6, 7 |
| Ternary operator | Pattern 5 |

## Important Notes

1. Outer loop generally controls the number of rows.
2. Inner loop controls what gets printed in each row.
3. `System.out.println()` moves to the next row.
4. `System.out.print()` stays on the same row.
5. Changing loop conditions changes the pattern.

# Pattern 8:  Pyramid Print

**Language:** Java  
**Topic:** Nested Loops / Pattern Printing

## Pattern

```text
   *
  ***
 *****
*******
```

## Approach: Nested Loops

1. Run the outer loop from `i = 1` to `n` to control the rows.
2. Print spaces using the first inner loop:
   - Spaces = `n - i`
3. Print stars using the second inner loop:
   - Stars = `2 * i - 1`
4. Move to the next line after each row.

## Code

```java
public class Main {
    public static void main(String[] args) {
        int n = 4;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
```

## Complexity Analysis

- **Time Complexity:** O(n²)
- **Space Complexity:** O(1)

## Remember

- Outer loop controls the number of rows.
- Spaces decrease by one in each row.
- Stars increase by two in each row.
- Total stars in row `i` = `2 * i - 1`.
- A `for` loop checks its condition before executing its body.

### Pattern 9 – Inverted Pyramid

**Code**
```java
static void pattern8(int n) {
    for(int i = 1; i <= n; i++) {
        for(int j = 1; j < i; j++) {
            System.out.print(" ");
        }

        for(int k = 0; k < 2 * (n-i) + 1; k++) {
            System.out.print("*");
        }

        System.out.println();
    }
}
```

**Output (n = 4)**
```text
*******
 *****
  ***
   *
```

**Logic:**
- Uses one outer loop to control rows.
- Spaces = `i - 1`.
- Stars = `2 * (n - i) + 1`.
- Spaces increase by 1 in each row.
- Stars decrease by 2 in each row.