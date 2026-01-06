# PriorityQueueHeap (Max-Heap) – Java

# Overview
This project implements a priority queue of Store objects using a max-heap stored in an array.  

Priority is based on:
Higher sales = higher priority

# Heap Details
- Insert (add):
  - Adds to end of heap, then restores heap property using heapUp
  - Time Complexity: O(log n)
- Remove max (getHighestSalesStore):
  - Swaps root with last element, removes last, then restores heap using heapDown
  - Time Complexity: O(log n)
- Space Complexity: O(n)

# Input File Format
The program expects pairs of lines in stores.txt:
1. Owner name  
2. Sales number  

# Author
Armaan Arora
