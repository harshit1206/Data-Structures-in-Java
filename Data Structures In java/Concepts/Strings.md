# Strings in Java

A **String** is a sequence of characters used to store text in Java.

```java
String name = "Tony";
String city = "Ludhiana";
```

Strings are objects of the `String` class in Java.

## 1. Declaration and Input

**Declaration:**

```java
String name = "Tony";
```

**Taking input using Scanner:**

```java
Scanner sc = new Scanner(System.in);

String name = sc.next();      // Reads a single word
String fullName = sc.nextLine(); // Reads a complete line
```

> `next()` stops at whitespace, whereas `nextLine()` reads the entire line.

---

## 2. String Indexing

Each character in a String has an index starting from `0`.

For example:

```java
String name = "TONY";
```

| Character | T | O | N | Y |
|---|---|---|---|---|
| Index | 0 | 1 | 2 | 3 |

We can access individual characters using `charAt()`.

```java
System.out.println(name.charAt(0)); // T
System.out.println(name.charAt(2)); // N
```

**Traversing a String:**

```java
for (int i = 0; i < name.length(); i++) {
    System.out.println(name.charAt(i));
}
```

---

## 3. Common String Methods

| Method | Example | Purpose |
|---|---|---|
| `length()` | `str.length()` | Returns the number of characters |
| `charAt(i)` | `str.charAt(2)` | Returns character at index 2 |
| `equals()` | `str1.equals(str2)` | Compares String contents |
| `equalsIgnoreCase()` | `str1.equalsIgnoreCase(str2)` | Compares while ignoring case |
| `substring()` | `str.substring(0, 4)` | Extracts a part of a String |
| `contains()` | `str.contains("Tony")` | Checks whether text exists |
| `indexOf()` | `str.indexOf('o')` | Returns the first matching index |
| `toUpperCase()` | `str.toUpperCase()` | Converts to uppercase |
| `toLowerCase()` | `str.toLowerCase()` | Converts to lowercase |
| `trim()` | `str.trim()` | Removes leading and trailing spaces |

---

## 4. String Concatenation

**Concatenation** means joining two or more Strings.

We can use the `+` operator.

```java
String firstName = "Tony";
String lastName = "Stark";

String fullName = firstName + " " + lastName;

System.out.println(fullName);
```

**Output:**
```text
Tony Stark
```

---

## 5. Comparing Strings

Use `.equals()` to compare the actual contents of two Strings.

```java
String name1 = "Tony";
String name2 = "Tony";

if (name1.equals(name2)) {
    System.out.println("Strings are equal");
}
```

### Difference between `==` and `.equals()`

- `==` compares object references.
- `.equals()` compares String contents.

```java
String a = new String("Tony");
String b = new String("Tony");

System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true
```

> **Remember:** Use `.equals()` when you want to compare String values.

---

## 6. Substring

A **substring** is a smaller part extracted from an existing String.

Syntax:

```java
str.substring(start, end);
```

Example:

```java
String name = "TonyStark";

System.out.println(name.substring(0, 4));
```

**Output:**
```text
Tony
```

**Important:** The starting index is included, but the ending index is excluded.

---

## 7. String and Integer Conversion

Java provides methods to convert between Strings and integers.

**String → int**

```java
String str = "123";

int number = Integer.parseInt(str);

System.out.println(number);
```

**int → String**

```java
int number = 123;

String str = Integer.toString(number);

System.out.println(str);
```

---

## 8. String Immutability

**Strings in Java are immutable**, which means their original value cannot be changed after creation.

Example:

```java
String name = "Tony";

name.concat(" Stark");

System.out.println(name);
```

**Output:**
```text
Tony
```

Why?

Because `concat()` creates a new String instead of modifying the original String.

To store the changed value:

```java
name = name.concat(" Stark");

System.out.println(name);
```

**Output:**
```text
Tony Stark
```

> **Remember:** String methods that modify text return a new String. They do not change the original String.

---

## 9. String vs StringBuilder

| String | StringBuilder |
|---|---|
| Immutable | Mutable |
| Creates a new String when modified | Modifies the same object |
| Suitable for fixed text | Useful for frequent modifications |

For frequent modifications, `StringBuilder` is generally more efficient.

[Click here to explore StringBuilder →](StringBuilder.md)

---

## Code Implementation

[Click here to view the complete Java code → `Strings.java`](Strings.java)