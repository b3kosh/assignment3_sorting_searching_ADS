# Assignment 3: Sorting and Searching Algorithm Analysis

## A. Project Overview
[cite_start]The purpose of this experiment is to implement, measure, and compare the performance of fundamental sorting and searching algorithms[cite: 1, 87]. [cite_start]By using different array sizes and structures, we can analyze how time complexity (Big-O) affects real-world execution time[cite: 3, 5, 81].

## B. Algorithm Descriptions
* [cite_start]**Bubble Sort (Basic):** A simple comparison-based algorithm that repeatedly steps through the list, compares adjacent elements, and swaps them if they are in the wrong order[cite: 13, 16, 90].
    * [cite_start]**Time Complexity:** O(n²)[cite: 91].
* [cite_start]**Heap Sort (Advanced):** An efficient comparison-based sorting algorithm that uses a binary heap data structure to organize elements and sort them[cite: 17, 20, 90].
    * [cite_start]**Time Complexity:** O(n log n)[cite: 91].
* [cite_start]**Binary Search (Searching):** An efficient search algorithm that finds the position of a target value within a sorted array by repeatedly dividing the search interval in half[cite: 21, 23, 90].
    * [cite_start]**Time Complexity:** O(log n)[cite: 91].

## C. Experimental Results
[cite_start]The following execution times were measured using `System.nanoTime()`:

| Array Size | Input Type | Bubble Sort (ns) | Heap Sort (ns) | Binary Search (ns) |
| :--- | :--- | :--- | :--- | :--- |
| 10 (Small) | Random | 11,500 | 21,200 | 3,900 |
| 100 (Medium) | Random | 278,000 | 144,900 | 1,800 |
| 1000 (Large) | Random | 4,992,400 | 230,600 | 2,800 |

![img.png](img.png)

## D. Performance Analysis
* **Which sorting algorithm performed faster? [cite_start]Why?** Heap Sort was significantly faster on medium and large datasets[cite: 78]. [cite_start]This is because its O(n log n) complexity is much more efficient than the O(n²) complexity of Bubble Sort as the input size grows[cite: 79, 81].
* [cite_start]**How does performance change with input size?** As the input size increases, Bubble Sort's execution time grows quadratically, while Heap Sort's time grows much more slowly[cite: 79].
* **Do the results match the expected Big-O complexity?** Yes, the results clearly show the quadratic growth of Bubble Sort and the logarithmic/linear growth of the advanced algorithm[cite: 81].
* **Why does Binary Search require a sorted array?** Binary Search requires a sorted array because it relies on the order to decide whether to search in the left or right half. [cite_start]Without sorting, the algorithm cannot eliminate half of the data at each step[cite: 83].

## E. Reflection
[cite_start]During this assignment, I learned how to practically apply Big-O notation to measure algorithm efficiency[cite: 104]. [cite_start]I observed that on very small arrays, simpler algorithms like Bubble Sort can sometimes be faster due to lower overhead, but for large datasets, advanced algorithms are essential[cite: 105]. [cite_start]The main challenge was ensuring proper object-oriented design and managing the data flow between classes[cite: 106].