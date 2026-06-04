# Huffman File Compression Tool
> Core Java | File I/O | Data Structures | OOP

A lossless file compression and decompression tool built from scratch
using the Huffman Encoding algorithm. Achieves 40–80% size reduction
on text files with zero data loss.

---

## How it works

1. Count character frequencies using a HashMap
2. Build a min-heap PriorityQueue of HuffmanNodes
3. Merge two lowest-frequency nodes repeatedly → Huffman Tree
4. DFS traversal generates binary codes (frequent = short code)
5. Encode file using code map → write bits via BitOutputStream
6. Serialize frequency table as binary header for self-contained decompression

---

## Project Structure

```
HuffmanCompressor/
├── src/
│   ├── Main.java                    ← Entry point (CLI)
│   └── huffman/
│       ├── HuffmanNode.java         ← Tree node (char + freq + children)
│       ├── HuffmanTree.java         ← Builds tree, generates code map
│       ├── HuffmanCompressor.java   ← compress() method
│       ├── HuffmanDecompressor.java ← decompress() method
│       ├── BitOutputStream.java     ← Writes bits to file
│       └── BitInputStream.java      ← Reads bits from file
├── test/
│   └── sample.txt                   ← Sample input file
└── README.md
```

---

## Requirements

- Java 11 or higher (Java 17+ recommended)
- No external libraries needed — pure Core Java

Check your Java version:
```
java -version
```

---

## Steps to Compile and Run

### Step 1 — Open terminal and go to project folder
```
cd HuffmanCompressor
```

### Step 2 — Compile all Java files
```
javac -d out src/Main.java src/huffman/*.java
```
This creates compiled `.class` files inside the `out/` folder.

### Step 3 — Compress a file
```
java -cp out Main compress test/sample.txt test/sample.huff
```

Expected output:
```
Compressing: test/sample.txt
---------------------------------------
Original size   : 612 bytes
Compressed size : 382 bytes
Space saved     : 37.6%
Output          : test/sample.huff
---------------------------------------
```

### Step 4 — Decompress the file
```
java -cp out Main decompress test/sample.huff test/recovered.txt
```

Expected output:
```
Decompressing: test/sample.huff
---------------------------------------
Decompressed to : test/recovered.txt
Recovered size  : 612 bytes
---------------------------------------
```

### Step 5 — Verify zero data loss (compare original vs recovered)

On Mac/Linux:
```
diff test/sample.txt test/recovered.txt
```
No output = files are identical ✅

On Windows:
```
fc test\sample.txt test\recovered.txt
```

---

## Try with your own file

You can compress any text file:
```
java -cp out Main compress path/to/yourfile.txt path/to/output.huff
java -cp out Main decompress path/to/output.huff path/to/recovered.txt
```

---

## Core Java Concepts Used

| Concept              | Where used                              |
|----------------------|-----------------------------------------|
| OOP & Encapsulation  | All classes — single responsibility     |
| Comparable interface | HuffmanNode for PriorityQueue ordering  |
| PriorityQueue        | Min-heap to build Huffman tree          |
| HashMap              | Frequency map & code map                |
| Recursion (DFS)      | Code generation from tree               |
| File I/O             | FileInputStream / FileOutputStream      |
| DataOutputStream     | Binary header serialization             |
| Bit Manipulation     | BitOutputStream / BitInputStream        |

---

## Author

**Pawan Lavate**
B.Tech - Computer Science and Engineering
Walchand College of Engineering, Sangli
GitHub: github.com/yourname/huffman-compressor
