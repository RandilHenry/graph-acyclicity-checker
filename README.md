# Graph Acyclicity Checker

A Java implementation of a directed graph acyclicity checker using a sink-elimination algorithm, benchmarked across varying graph sizes.

**Author:** Randil Henry (20240649)

---

## Algorithm

The acyclicity check works by repeatedly removing **sinks** (vertices with no outgoing edges) from the graph:

1. All initial sinks are identified and added to a queue.
2. Each sink is removed, and its parent vertices have their out-degree decremented — if a parent becomes a sink, it is added to the queue.
3. If the graph is fully emptied, it is **acyclic**.
4. If sinks run out but vertices remain, the graph is **cyclic** — a cycle is then traced and printed.

This approach runs in **O(V + E)** time using adjacency lists and an out-degree map.

---

## Project Structure

```
├── Main.java              # Entry point — runs demo and benchmarks
├── AcyclicityChecker.java # Core sink-elimination algorithm
├── DirectedGraph.java     # Graph data structure (adjacency lists + out-degree map)
├── GraphParser.java       # Reads edge-list files and builds the graph
└── benchmarks/
    ├── acyclic/           # Acyclic graph test files (a_<size>_<run>.txt)
    └── cyclic/            # Cyclic graph test files (c_<size>_<run>.txt)
```

---

## How to Run

**Compile:**
```bash
javac *.java
```

**Run:**
```bash
java Main
```

The program will:
1. Run a small demo on two 40-node graphs (one acyclic, one cyclic) and print the result.
2. Run a full performance benchmark across graph sizes from 40 to 10,240 nodes, averaging over 5 runs per size.

---

## Benchmark Sizes

| Size  | Runs |
|-------|------|
| 40    | 5    |
| 80    | 5    |
| 160   | 5    |
| 320   | 5    |
| 640   | 5    |
| 1280  | 5    |
| 2560  | 5    |
| 5120  | 5    |
| 10240 | 5    |

Results are reported as average execution time in milliseconds per size.

---

## Input File Format

Each benchmark file is a plain text edge list:

```
<header line (skipped)>
<source> <destination>
<source> <destination>
...
```
