<div align="center">

# 🗄️ Striver A2Z DSA • Step 1.4: Hashing & Maps
### *The Complete Hashing Architecture, Frequency Mapping, Collisions & Division Method Guide*

[![Course Track](https://img.shields.io/badge/Course-Striver's_A2Z_DSA-FF5722?style=for-the-badge&logo=codeforces&logoColor=white)](https://takeuforward.org/prep-hub/strivers-a2z-dsa-sheet)
[![Video Tutorial](https://img.shields.io/badge/YouTube-Striver_TUF_Lecture-FF0000?style=for-the-badge&logo=youtube&logoColor=white)](https://www.youtube.com/watch?v=KEs5UyBJ39g)
[![Language](https://img.shields.io/badge/Language-Java_21_LTS-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Obsidian Ready](https://img.shields.io/badge/Obsidian-Second_Brain_Ready-7C3AED?style=for-the-badge&logo=obsidian&logoColor=white)](https://obsidian.md)
[![Status](https://img.shields.io/badge/Mastery-Complete_(100%25)-10B981?style=for-the-badge&logo=target&logoColor=white)](#)

<p align="center">
  <b>No more nested O(Q × N) linear scans.</b><br>
  Hashing is the algorithmic art of <b>Pre-storing</b> upfront so that every future query is <b>Fetched in O(1)</b>.<br>
  Based on <b>Striver's A2Z DSA Lecture (takeUforward)</b>, adapted for <b>AI-bou</b> second brain engineering.
</p>

---

[⚡ Master Mental Models](../../00-DSA-Roadmap-and-Mental-Models.md) • [⏱️ Time & Space Complexity](../03-time-complexity/README.md) • [💻 Java Verification Suite](./BasicHashingDemo.java) • [🏠 Root DetaKozo](../../README.md)

---

</div>

## 📌 Table of Contents
1. [The Foundational Problem: Frequency Counting Across Queries](#1-the-foundational-problem-frequency-counting-across-queries)
2. [What is Hashing? (The Two Pillars: Pre-Storing & Fetching)](#2-what-is-hashing-the-two-pillars-pre-storing--fetching)
3. [Technique 1: Number Hashing using Frequency Arrays](#3-technique-1-number-hashing-using-frequency-arrays)
   - [Memory Constraints: Local Stack vs Global Heap Limits](#memory-constraints-local-stack-vs-global-heap-limits)
4. [Technique 2: Character Hashing (Strings)](#4-technique-2-character-hashing-strings)
   - [Lowercase Alphabet Mapping ($26$ Buckets)](#lowercase-alphabet-mapping-26-buckets)
   - [All ASCII Characters Mapping ($256$ Buckets)](#all-ascii-characters-mapping-256-buckets)
5. [Technique 3: Hashing with Maps (`HashMap` vs `TreeMap`)](#5-technique-3-hashing-with-maps-hashmap-vs-treemap)
   - [Why Array Hashing Fails for Huge or Negative Numbers](#why-array-hashing-fails-for-huge-or-negative-numbers)
   - [`HashMap` (Unordered) vs `TreeMap` (Ordered) in Java](#hashmap-unordered-vs-treemap-ordered-in-java)
   - [Java Collections Framework vs. C++ STL (Striver Reference)](#java-collections-framework-vs-c-stl-striver-reference)
6. [Under the Hood: The Division Rule & Collision Resolution](#6-under-the-hood-the-division-rule--collision-resolution)
   - [The Division Method Hash Function](#the-division-method-hash-function)
   - [Why Choose a Prime Table Size?](#why-choose-a-prime-table-size)
   - [Collision Resolution: Separate Chaining & Open Addressing](#collision-resolution-separate-chaining--open-addressing)
   - [Why Worst-Case $O(N)$ Occurs (and Java 8 Treeification)](#why-worst-case-on-occurs-and-java-8-treeification)
7. [Striver Sheet Homework Problems: Highest & Lowest Frequency](#7-striver-sheet-homework-problems-highest--lowest-frequency)
8. [Summary & Complexity Master Matrix](#8-summary--complexity-master-matrix)

---

## 1. The Foundational Problem: Frequency Counting Across Queries

### The Scenario
You are given an array of size $N$:
```text
arr = [1, 2, 1, 3, 2]
```
You are then asked $Q$ independent queries. In each query, you are given a number $X$, and you must return how many times $X$ appears in the array.

### The Naive Brute-Force Approach
For every incoming query $X$, iterate through the array from start to end and count occurrences:

```java
int countFrequency(int[] arr, int n, int x) {
    int count = 0;
    for (int i = 0; i < n; i++) {
        if (arr[i] == x) {
            count++;
        }
    }
    return count;
}
```

> [!CAUTION]
> ### 🛑 The TLE Disaster:
> * Time to answer **one** query = $\mathcal{O}(N)$
> * Time to answer **$Q$** queries = $\mathcal{O}(Q \times N)$
> 
> In standard online judge constraints:
> $$N = 10^5, \quad Q = 10^5$$
> $$\text{Total Operations} = 10^5 \times 10^5 = \mathbf{10^{10} \text{ operations!}}$$
> Recall our **$10^8$ operations per second rule** from Step 1.3:
> $$10^{10} \text{ ops} \implies \approx \mathbf{100 \text{ seconds}} \gg 1.0\text{s} \implies \mathbf{Time\ Limit\ Exceeded\ (TLE)}$$

We need a technique that preprocesses the data so every query answers in $\mathcal{O}(1)$ time. That technique is **Hashing**.

---

## 2. What is Hashing? (The Two Pillars: Pre-Storing & Fetching)

> **Definition**: **Hashing** is an algorithmic technique where we use a secondary data structure (hash array or hash map) to map values directly to their frequencies or states, decoupling query time from data size.

Hashing operates in two distinct phases:

```
┌────────────────────────────────────────────────────────────────────────┐
│ 1. PRE-STORING (Precomputation Phase)                                  │
│    Traverse the input array once upfront.                              │
│    Record every element's frequency into a hash container.             │
│    Time: O(N)                                                          │
├────────────────────────────────────────────────────────────────────────┤
│ 2. FETCHING (Query Phase)                                              │
│    For each of the Q queries, directly access the pre-stored answer.   │
│    Time per query: O(1)                                                │
│    Total Query Time: O(Q)                                              │
└────────────────────────────────────────────────────────────────────────┘
```

$$\mathbf{Overall\ Time\ Complexity} = \mathcal{O}(N) + \mathcal{O}(Q) = \mathbf{\mathcal{O}(N + Q)}$$

For $N = 10^5$ and $Q = 10^5$:
$$\text{Operations} = 10^5 + 10^5 = 2 \times 10^5 \ll 10^8 \implies \mathbf{\approx 2\text{ milliseconds!}}$$
We reduced execution time from **100 seconds down to 2 milliseconds** — a $50,000\times$ speedup!

---

## 3. Technique 1: Number Hashing using Frequency Arrays

If we know the maximum possible value inside the array is reasonably small (e.g., elements $\le 12$ or $\le 10^6$), we can use the **value itself as an index** in a frequency array.

```
Input Array: arr = [1, 2, 1, 3, 2]
Max Element = 3 ──▶ Hash Array Size = Max + 1 = 4

Step 0: Initialize Hash Array of size 4 with 0s
Index:     [ 0 ] [ 1 ] [ 2 ] [ 3 ]
hash:      [  0    0     0     0  ]

Step 1: Traverse arr and increment:
- arr[0] = 1 ──▶ hash[1]++ ──▶ [0, 1, 0, 0]
- arr[1] = 2 ──▶ hash[2]++ ──▶ [0, 1, 1, 0]
- arr[2] = 1 ──▶ hash[1]++ ──▶ [0, 2, 1, 0]
- arr[3] = 3 ──▶ hash[3]++ ──▶ [0, 2, 1, 1]
- arr[4] = 2 ──▶ hash[2]++ ──▶ [0, 2, 2, 1]

Step 2: Answer Queries instantly:
Query(1) ──▶ Fetch hash[1] = 2 (in O(1))
Query(2) ──▶ Fetch hash[2] = 2 (in O(1))
Query(3) ──▶ Fetch hash[3] = 1 (in O(1))
Query(4) ──▶ Fetch hash[4] = 0 (in O(1))
```

### Java Implementation
```java
public class NumberHashing {
    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 2};
        int n = arr.length;

        // 1. Precomputation (Pre-storing)
        int maxVal = 12; // assuming elements <= 12
        int[] hash = new int[maxVal + 1];
        for (int i = 0; i < n; i++) {
            hash[arr[i]]++;
        }

        // 2. Fetching
        int[] queries = {1, 4, 2, 3, 12};
        for (int q : queries) {
            System.out.println("Frequency of " + q + ": " + hash[q]);
        }
    }
}
```

---

### ⚠️ CRITICAL NOTE: Maximum Array Size in `main()` vs Globally (Cross-Confirmed)

> [!IMPORTANT]
> ### 🛑 Striver's Rule of Thumb on Array Declaration Limits (Stack vs BSS/Data Segment)
> In Striver's lecture, the order-of-magnitude limits shown for **C++** are:
>
> | Declaration Scope / Memory Segment | `int` Array (`4 bytes/elem`) | `bool` Array (`1 byte/elem`) |
> | :--- | :--- | :--- |
> | **INSIDE `main()`** *(Call Stack)* | **$\approx 10^6$** ($\approx 4\text{ MB}$) | **$\approx 10^7$** ($\approx 10\text{ MB}$ — see OS caveat below) |
> | **GLOBALLY** *(BSS / Data Segment)* | **$\approx 10^7$** ($\approx 40\text{ MB}$) | **$\approx 10^8$** ($\approx 100\text{ MB}$) |
> | **Why `arr[10^9 + 1]` is ❌ Impossible** | $\approx 4\text{ GB}$ (Instant MLE/Crash) | $\approx 1\text{ GB}$ (Instant MLE/Crash) |
>
> #### 🔍 Cross-Confirmation & Exact Byte Math (Why the Numbers Differ)
> 1. **Why `bool` allows ~$10\times$ more elements (order of magnitude) than `int`:**
>    - An `int` takes **4 bytes**, whereas a `bool` (and `boolean[]` element in HotSpot JVM) takes **1 byte** ($4\times$ smaller per element, which rounds up by one power of $10$ in competitive programming rules of thumb).
> 2. **Inside `main()` (Call Stack Limit — The Crucial OS Caveat):**
>    - Local arrays inside `main()` live on the **Call Stack**, which is strictly size-capped by the OS:
>      - **Linux default (`ulimit -s`)**: **8 MB** (`8192 KB`). Here, `int[10^6]` ($4\text{ MB}$) fits safely, whereas `bool[10^7]` ($10\text{ MB}$) actually **exceeds 8 MB** and can still `SIGSEGV` locally (safe Linux stack cap is $\approx 8 \times 10^6$ `bool`s, though Online Judges like Codeforces/GFG often raise stack limits to 64–256 MB).
>      - **Windows default (MinGW/MSVC)**: **1 MB – 2 MB** stack, so even `int[10^6]` ($4\text{ MB}$) can crash locally unless declared globally or using `vector`.
>    - Uninitialized local arrays in C++ also hold **garbage values** (unlike global arrays).
> 3. **Globally (BSS / Data Segment — Bounded by OJ RAM Limit):**
>    - Global C++ arrays are stored in the **BSS / Data Segment** (zero-initialized automatically), NOT the call stack.
>    - `int[10^7]` ($40\text{ MB}$) and `bool[10^8]` ($100\text{ MB}$) fit comfortably inside standard Online Judge memory limits (**256 MB – 512 MB**).
>    - `int[10^8]` ($400\text{ MB}$) exceeds a 256 MB OJ limit $\to$ **Memory Limit Exceeded (MLE)**.
>
> #### ☕ What About Java? (Important Difference from C++!)
> In **Java**, **there is NO `10^6` vs `10^7` stack-vs-global difference**:
> - `new int[...]` and `new boolean[...]` **ALWAYS allocate on the JVM Heap** — whether written inside `main()` or as a `static` class field (only the 8-byte reference sits on the stack/class area), and Java **always zero-initializes** arrays (`0` / `false`).
> - So in Java, your limit inside `main()` AND `static` is governed only by the **JVM Heap / Online Judge memory limit** (typically 256–512 MB):
>   - `new int[1_000_000]` ($10^6 \approx 4\text{ MB}$) ✅ Completely safe
>   - `new int[10_000_000]` ($10^7 \approx 40\text{ MB}$) ✅ Safe in JVM Heap (even inside `main()`!)
>   - `new boolean[100_000_000]` ($10^8 \approx 100\text{ MB}$) ✅ Fits in 256 MB heap (tight with JVM overhead)
>   - `new int[100_000_000]` ($10^8 \approx 400\text{ MB}$) ⚠️ Exceeds 256 MB limit $\to$ `OutOfMemoryError`
>   - `new int[1_000_000_001]` ($10^9 + 1 \approx 4\text{ GB}$) ❌ **Guaranteed Crash** (`java.lang.OutOfMemoryError: Java heap space`)
>
> 👉 **THE CORE TAKEAWAY**: Whenever values can reach **$10^9$** (like `arr[10^9 + 1]` crossed out in the lecture) or be **negative**, **array hashing is impossible** in *both* C++ and Java. That is why we switch to **`HashMap` / `unordered_map`**!

---

## 4. Technique 2: Character Hashing (Strings)

Strings are sequences of characters. Computers store characters using integer **ASCII codes**:
* `'a'` = $97$, `'b'` = $98$, $\dots$, `'z'` = $122$
* `'A'` = $65$, `'B'` = $66$, $\dots$, `'Z'` = $90$

We can map characters directly to array indices using simple arithmetic.

### Lowercase Alphabet Mapping ($26$ Buckets)
If the string contains only lowercase characters (`'a'` to `'z'`), we map:
$$\mathbf{Index} = \mathbf{s.charAt(i) - 'a'}$$

```
Character:   'a'      'b'      'c'      ...     'z'
Formula:  'a' - 'a'  'b' - 'a' 'c' - 'a'      'z' - 'a'
Index:        0        1        2               25
```

```java
String s = "abcdabefc";
int[] hash = new int[26];

// Pre-storing
for (int i = 0; i < s.length(); i++) {
    hash[s.charAt(i) - 'a']++;
}

// Fetching
char query = 'a';
System.out.println("Frequency of " + query + ": " + hash[query - 'a']);
```

---

### All ASCII Characters Mapping ($256$ Buckets)
If the string contains mixed case letters, digits, or symbols (`'A'-'Z'`, `'a'-'z'`, spaces, `#`, `@`), allocate an array of size **$256$** and index directly with the character:

```java
String s = "Hello World! 123";
int[] hash = new int[256];

// Pre-storing
for (int i = 0; i < s.length(); i++) {
    hash[s.charAt(i)]++; // Implicit cast from char to int (0 to 255)
}

// Fetching
char query = 'l';
System.out.println("Frequency of " + query + ": " + hash[query]);
```

* **Time Complexity**: $\mathcal{O}(N)$ pre-storing, $\mathcal{O}(1)$ fetching.
* **Space Complexity**: $\mathcal{O}(1)$ auxiliary space (fixed array of 26 or 256 integers).

---

## 5. Technique 3: Hashing with Maps (`HashMap` vs `TreeMap`)

### Why Array Hashing Fails for Huge or Negative Numbers
Consider these two realistic problem scenarios:
1. **Huge Values**: $arr = [1, 10^9, 2, 10^9]$. To use array hashing, we would need `int[10^9 + 1]`, which triggers `OutOfMemoryError`.
2. **Negative Values**: $arr = [-5, 2, -5, 3]$. In Java, array indices cannot be negative (`arr[-5]` throws `ArrayIndexOutOfBoundsException`).

**The Solution**: We need dynamic key-value storage: **Maps**.

```
┌────────────────────────────────────────────────────────────────────────┐
│                        MAP KEY-VALUE MAPPING                           │
│                     Key (Element) ──▶ Value (Count)                    │
│                        10^9       ──▶       2                          │
│                         -5        ──▶       2                          │
│                          3        ──▶       1                          │
└────────────────────────────────────────────────────────────────────────┘
```

---

### `HashMap` (Unordered) vs `TreeMap` (Ordered) in Java

In Java, the two primary `Map` implementations represent two fundamentally different data structures:

```
Feature                  HashMap<K, V>                  TreeMap<K, V>
┌───────────────────────┬──────────────────────────────┬──────────────────────────────┐
│ Underlying Structure  │ Hash Table (Buckets + Lists) │ Red-Black Tree (Self-balance)│
│ Ordering of Keys      │ Unordered / Random           │ Strictly Sorted (Natural)    │
│ Average Time (Get/Put)│ O(1) Constant Time           │ O(log N) Logarithmic Time    │
│ Worst Time (Get/Put)  │ O(N) (Severe Collisions)     │ O(log N) Guaranteed          │
│ Allows Null Keys?     │ Yes (One null key)           │ No (Throws NullPointer)      │
│ Memory Overhead       │ Low (Array + Node wrappers)  │ Higher (Tree node pointers)  │
└───────────────────────┴──────────────────────────────┴──────────────────────────────┘
```

### Java Map Frequency Idiom
In modern Java, use `getOrDefault()` to increment counts concisely:

```java
Map<Integer, Integer> map = new HashMap<>();

// Pre-storing
for (int num : arr) {
    map.put(num, map.getOrDefault(num, 0) + 1);
}

// Fetching
int query = 1000000000;
int freq = map.getOrDefault(query, 0); // returns 0 if query not in map!
```

### Iterating Over a Map in Java
```java
for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
    int element = entry.getKey();
    int frequency = entry.getValue();
    System.out.println(element + " -> " + frequency);
}
```

---

### Java Collections Framework vs. C++ STL (Striver Reference)

In Striver's C++ tutorials, **STL (Standard Template Library)** containers map directly to the **Java Collections Framework (`java.util.*`)**:

```text
Java Collections Framework (java.util)
├── Collection<E> (single-value containers)
│   ├── List<E>   ──▶ ArrayList, LinkedList         (C++ vector / list)
│   ├── Set<E>    ──▶ HashSet, TreeSet              (C++ unordered_set / set)
│   └── Queue<E>  ──▶ ArrayDeque, PriorityQueue     (C++ queue, deque, priority_queue)
│
├── Map<K, V> (key-value pairs — part of the framework, separate from Collection<E>)
│   ├── HashMap<K, V>   ──▶ Hash table, O(1) avg, unordered     (C++ unordered_map)
│   └── TreeMap<K, V>   ──▶ Red-Black Tree, O(log N), sorted  (C++ map)
│
└── Collections (utility class with static helpers: sort, reverse, max, frequency)
```

| C++ STL (Striver's Video) | Java Collections Equivalent | Internal DS & Time |
| :--- | :--- | :--- |
| `map<int, int>` | **`TreeMap<Integer, Integer>`** | Red-Black Tree, sorted keys, $\mathcal{O}(\log N)$ |
| `unordered_map<int, int>` | **`HashMap<Integer, Integer>`** | Hash Table, unsorted, $\mathcal{O}(1)$ avg / $\mathcal{O}(N)$ worst |
| `set<int>` | **`TreeSet<Integer>`** | Red-Black Tree, sorted unique, $\mathcal{O}(\log N)$ |
| `unordered_set<int>` | **`HashSet<Integer>`** | Hash Table, unsorted unique, $\mathcal{O}(1)$ avg |
| `vector<int>` | **`ArrayList<Integer>`** | Dynamic array, $\mathcal{O}(1)$ amortized push |
| `stack<int>` / `queue<int>` | **`ArrayDeque<Integer>`** | Resizable circular array |
| `priority_queue<int>` | **`PriorityQueue<Integer>`** | Heap *(C++ = max-heap; Java = **min-heap** by default)* |

> [!TIP]
> **Key Java Differences to Remember:**
> 1. **Wrapper Types Only:** Collections cannot hold primitives (`int`), so `map<int, int>` becomes `Map<Integer, Integer>`.
> 2. **No `mpp[key]++` Operator:** In C++, `mpp[number]` returns `0` if missing (and inserts `number -> 0`). In Java, `mpp.get(number)` returns `null`, so always use `mpp.put(x, mpp.getOrDefault(x, 0) + 1)` to increment and `mpp.getOrDefault(number, 0)` to fetch safely.

> **1-to-1 Striver Video Translations:** [`NumberHashing.java`](./NumberHashing.java) • [`CharacterHashing.java`](./CharacterHashing.java) • [`MapHashing.java`](./MapHashing.java)

---

## 6. Under the Hood: The Division Rule & Collision Resolution

How does a `HashMap` take an arbitrary number like $10^9$ or a string like `"karnVen"` and store it inside a bounded array of buckets?

### The Division Method Hash Function
The most fundamental hash function is the **Division Method (Modulo Rule)**:

$$\mathbf{Index} = \mathbf{Key} \pmod{\mathbf{M}}$$

Where:
* $\mathbf{Key}$: The element to store.
* $\mathbf{M}$: The number of buckets in the hash table.

```
Suppose Hash Table Size M = 10 (Indices 0 to 9)

Insert 12 ──▶ 12 % 10 = 2 ──▶ Place in Bucket 2
Insert 35 ──▶ 35 % 10 = 5 ──▶ Place in Bucket 5
Insert 48 ──▶ 48 % 10 = 8 ──▶ Place in Bucket 8
Insert 22 ──▶ 22 % 10 = 2 ──▶ COLLISION! Bucket 2 is already occupied by 12!
```

---

### Why Choose a Prime Table Size?
If $M$ is a power of 2 (e.g., $M = 2^k = 16$), then $Key \pmod{16}$ only depends on the lowest $k$ bits of the key. Any repeating binary patterns in the data cause massive clustering.
* Choosing a **prime number** (e.g., $11, 13, 10^5 + 7$) ensures the hash residues distribute uniformly across all buckets, minimizing clustering.

---

### Collision Resolution: Separate Chaining & Open Addressing

When two distinct keys produce the same hash index, a **Collision** occurs.

#### 1. Separate Chaining (Used by Java's `HashMap`)
Each slot in the hash table is not a single element, but the **head of a Linked List** (bucket):

```
Bucket Index
[ 0 ] ──▶ null
[ 1 ] ──▶ null
[ 2 ] ──▶ [ Key: 12, Val: 1 ] ──▶ [ Key: 22, Val: 1 ] ──▶ [ Key: 92, Val: 1 ] ──▶ null
[ 3 ] ──▶ null
...
[ 5 ] ──▶ [ Key: 35, Val: 1 ] ──▶ null
```
* When inserting $22$: Hash to index $2$, traverse the linked list. If key exists, update value; if not, append a new node to the chain.
* When looking up $92$: Hash to index $2$, walk the linked list comparing keys until $92$ is found.

#### 2. Open Addressing (Linear Probing)
If bucket `hash(key)` is full, search linearly for the **next empty slot**:
$$	ext{probe}(i) = (h(k) + i) \pmod M \quad 	ext{for } i = 1, 2, 3, \dots$$

---

### Why Worst-Case $O(N)$ Occurs (and Java 8 Treeification)

> [!IMPORTANT]
> **Why do interviewers say `HashMap` worst-case is $\mathcal{O}(N)$?**
> If a malicious input or an extremely flawed hash function hashes **every single element into the exact same bucket** (e.g., all elements map to index 2), the bucket degenerates into a single linked list of length $N$.
> * Searching for an element requires traversing all $N$ nodes in the chain: $\mathcal{O}(N)$.

```
Degenerate Bucket Index 2:
[Head] ──▶ Node 1 ──▶ Node 2 ──▶ Node 3 ──▶ ... ──▶ Node N  (O(N) search!)
```

#### The Java 8+ Engineering Masterpiece: Treeification
To defend against worst-case $\mathcal{O}(N)$ denial-of-service collision attacks:
* When any bucket chain in a Java `HashMap` exceeds **8 nodes** (`TREEIFY_THRESHOLD = 8`) and total table capacity $\ge 64$, Java dynamically converts the linked list into a **Red-Black Self-Balancing Binary Search Tree**.
* Search time inside that collided bucket drops from **$\mathcal{O}(N)$ down to $\mathcal{O}(\log N)$**!

---

## 7. Striver Sheet Homework Problems: Highest & Lowest Frequency

In the lecture, Striver assigns the classic frequency analysis homework:

> **Problem**: Given an array of integers, find the element with the **highest frequency** and the element with the **lowest frequency**. If multiple elements tie, return any or the smaller one.

```
Example:
Input:  arr = [10, 5, 10, 15, 10, 5]
Counts: 10 -> 3, 5 -> 2, 15 -> 1
Highest Frequency: 10 (frequency = 3)
Lowest Frequency:  15 (frequency = 1)
```

### Complete Java 21 Implementation
```java
import java.util.*;

public class FrequencyAnalysis {

    public static void findHighestAndLowest(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();

        // Step 1: Count Frequencies
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFreq = 0, minFreq = arr.length;
        int maxEle = -1, minEle = -1;

        // Step 2: Iterate through map entrySet
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int element = entry.getKey();
            int count = entry.getValue();

            // Check Highest
            if (count > maxFreq) {
                maxFreq = count;
                maxEle = element;
            }

            // Check Lowest
            if (count < minFreq) {
                minFreq = count;
                minEle = element;
            }
        }

        System.out.println("Element with Highest Frequency: " + maxEle + " (Count: " + maxFreq + ")");
        System.out.println("Element with Lowest Frequency:  " + minEle + " (Count: " + minFreq + ")");
    }
}
```

* **Time Complexity**: $\mathcal{O}(N)$ to build map + $\mathcal{O}(K)$ to scan unique entries $\le \mathcal{O}(N)$. Total: $\mathcal{O}(N)$.
* **Space Complexity**: $\mathcal{O}(K)$ auxiliary space, where $K$ is the number of distinct elements ($\le N$).

---

## 8. Summary & Complexity Master Matrix

| Approach | Precomputation Time | Fetch Time | Auxiliary Space | When to Use |
| :--- | :--- | :--- | :--- | :--- |
| **Brute Force Scan** | $\mathcal{O}(1)$ | $\mathcal{O}(N)$ per query | $\mathcal{O}(1)$ | Only if $Q$ is tiny ($Q = 1$ or $2$) |
| **Number Hash Array** | $\mathcal{O}(N)$ | $\mathcal{O}(1)$ | $\mathcal{O}(	ext{MaxVal})$ | Elements $\ge 0$ and $	ext{MaxVal} \le 10^7$ |
| **Character Hash Array** | $\mathcal{O}(N)$ | $\mathcal{O}(1)$ | $\mathcal{O}(26)$ or $\mathcal{O}(256)$ | Always preferred for strings |
| **`HashMap<K, V>`** | $\mathcal{O}(N)$ avg | $\mathcal{O}(1)$ avg | $\mathcal{O}(K)$ | Huge numbers ($10^9$), negative values, objects |
| **`TreeMap<K, V>`** | $\mathcal{O}(N \log N)$ | $\mathcal{O}(\log N)$ | $\mathcal{O}(K)$ | When output requires sorted key order |

---

## 💻 Standalone Verification Suite
Compile and run the companion Java 21 verification suite:

```bash
javac 01-basics/04-hashing/BasicHashingDemo.java
java -cp 01-basics/04-hashing BasicHashingDemo
```
