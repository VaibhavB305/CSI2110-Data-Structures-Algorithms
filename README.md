# CSI 2110 — Data Structures and Algorithms

Java implementations of classic algorithms and data structures.

## Assignments

### Assignment 1 — Huffman Compression

Complete Huffman encoder/decoder (361 lines):
- Builds frequency table from raw byte input
- Constructs optimal Huffman tree via heap-based priority queue in O(n log n)
- Generates variable-length binary codes using iterative tree traversal
- Compresses/decompresses files with custom bit-level I/O streams (8-bit buffering)
- Handles EOF marker (character 256) and file padding

Includes test files (Shakespeare, gene sequences, etc.) for round-trip verification.

### Assignment 2 — Ferry Loading Optimizer

Solves an NP-hard bin-packing variant: maximize cars loaded onto a two-sided ferry.

Two memoization strategies compared:
- **HashTable version** — state = `"k,portSpace,starboardSpace"` stored in a HashMap
- **BigTable version** — 2D boolean array `visited[car_index][port_space]`

Both use recursive backtracking with branch pruning via visited-state detection.

## Tech Stack
- **Language:** Java
- **Data Structures:** Priority queues (heaps), binary trees, hash maps, arrays
- **Algorithms:** Huffman coding, backtracking, memoization, dynamic programming
- **Concepts:** Bit-level I/O, greedy algorithms, combinatorial optimization

## Structure
```
Assignment1-Huffman/           — Huffman encoder/decoder + test files
Assignment2-FerryLoading/
├── HashTable/                 — HashMap-based memoization
└── BigTable/                  — 2D array memoization
```
