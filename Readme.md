# A* Search Algorithm

---

## Overview

This project implements the **A*** (A-star) search algorithm for pathfinding on a **weighted undirected graph** with **non-negative edge weights**.

The algorithm can operate in **three heuristic modes**:

1. **UCS (Uniform Cost Search)** – where `h(n) = 0`
2. **A*** with **Euclidean heuristic**
3. **A*** with **Manhattan heuristic**

The program reads graph data from text files, computes the optimal path from a **source** to a **destination**, and reports:

* the **optimal cost**
* the **path**
* the number of **expanded nodes**
* and **search effort statistics**

---

## Project Structure

```
a_star_algorithm/
│
├── a_star_files/
│   ├── astar_small.txt        # Small graph (8 nodes)
│   └── astar_medium.txt       # Medium graph (30+ nodes)
│
├── helper/
│   ├── Calculator.java        # Computes path cost, reconstructs path
│   ├── Heuristics.java        # Provides Euclidean & Manhattan heuristic functions
│   ├── Parser.java            # Parses the input graph files
│   ├── Printer.java           # Handles formatted output for results
│   └── Validator.java         # Validates input data integrity
│
├── modul/
│   ├── Edge.java              # Represents an edge (u, v, w)
│   ├── GraphData.java         # Holds adjacency list and coordinate mapping
│   ├── PQNode.java            # Node class used in priority queue (f=g+h)
│   └── Result.java            # Stores path, cost, expanded count, and metrics
│
└── AStarSearch.java           # Main class: runs UCS, A* (Euclidean, Manhattan)
```

---

## Input File Format

Each input file describes:

1. **Vertices with grid coordinates**
2. **Edges with weights**
3. **Source (`S`) and destination (`D`) nodes**

**Example (`astar_small.txt`):**

```
# vertices: id,cell
1,11
2,24
3,33
4,42
5,55
6,62
7,31
8,47

# edges: u,v,w
1,2,5
1,3,2
2,4,7
3,6,4
6,8,2
7,6,8
7,3,5
5,8,9

# source and destination
S,1
D,8
```

> **Note:** Each vertex’s “cell” encodes its coordinates:
> `cell_id = xy` → `x = cell_id / 10`, `y = cell_id % 10`.

---

## Output Format

For each file, the program outputs:

```
MODE: UCS
Optimal cost: 6
Path: 1 -> 3 -> 8 -> 7
Expanded: 6
Pushes: 12
Max frontier: 7
Runtime (s): 0.000073
```

---

## How to Run

1. Place input files in the `a_star_files/` folder, e.g., `astar_small.txt` and `astar_medium.txt`.
2. Compile all Java files:

```bash
javac -d out $(find src/a_star_algorithm -name "*.java")
```

3. Run the program:

```bash
java -cp out a_star_algorithm.AStarSearch
```

The program automatically runs all available modes (`UCS`, `A* Euclidean`, `A* Manhattan`) on the input file.

---

## Implementation Details

### 1. **Heuristics**

Implemented in `Heuristics.java`:

* **UCS:** `h(n) = 0`
* **Euclidean:** `sqrt((x1-x2)^2 + (y1-y2)^2)`
* **Manhattan:** `|x1-x2| + |y1-y2|`

These values are used to compute `f(n) = g(n) + h(n)` in the priority queue.

---

### 2. **Core Algorithm (AStarSearch.java)**

* Uses a **PriorityQueue** ordered by `f = g + h`.
* Expands nodes in order of the lowest total estimated cost.
* For UCS mode, heuristics return 0.
* Tracks statistics:

    * Number of **expanded** nodes
    * Total **pushes** to the frontier
    * **Max frontier size** during search
    * **Runtime**

---

### 3. **Data Flow**

1. `Parser` → reads and stores graph in `GraphData`
2. `Validator` → ensures data consistency
3. `AStarSearch` → runs search in three modes
4. `Printer` → outputs formatted results

---

## Example Input & Output

**Input (astar_small.txt):**

```
# vertices: id,cell
1,22
2,34
3,46
4,74
5,63
6,52
7,15
8,17
# edges: u,v,w
1,2,1
1,5,3
1,6,2
2,4,3
2,7,1
2,8,3
3,8,4
3,4,2
3,7,1
4,5,5
4,6,4
# source and destination
S,1
D,3
```

**Output (Euclidean Mode):**

```
MODE: A* (Euclidean)
Optimal cost: 5
Path: 1 -> 2 -> 3
Expanded: 4
Pushes: 8
Max frontier: 5
Runtime (s): 0.000081
```

---

## Implementation Choices

* **Refactored into packages** (`helper`, `modul`) for clarity and maintainability.
* **Separate Heuristics class** to simplify testing of new heuristic types.
* **PriorityQueue** ensures optimal node expansion order.
* **Metrics tracking** enables performance analysis (Expanded, Max Frontier, Runtime).
* **Input flexibility:** supports variable-sized graphs via text input.

---

## Notes

* Works for **non-negative weighted** undirected graphs.
* Supports **multiple test files** in the same run.
* Designed for **educational clarity**, emphasizing correctness over raw optimization.
* Easily extendable for:

    * Directed graphs
    * Alternative heuristics (e.g., Diagonal distance)
    * Visualization of search tree.

# CSP Graph Coloring Solver

---

## Overview

This project implements a **Constraint Satisfaction Problem (CSP) solver** for the **graph coloring problem** using:

* **Backtracking**
* **MRV (Minimum Remaining Values)** heuristic
* **LCV (Least Constraining Value)** heuristic
* **AC-3 (Arc Consistency)** for domain pruning

The solver reads a simple text file representing a graph and outputs either a valid coloring or `failure` if no solution exists.

---

## Project Structure

```
graph_coloring_algorithm/
│
├── CSPColoring.java           # Main class: program entry point & orchestrates solving
│
├── solver/
│   ├── CSPBacktracker.java    # Backtracking with MRV + LCV
│   ├── AC3.java               # Arc consistency enforcement
│   └── DomainManager.java     # Domain pruning and undo management
│
├── modul/
│   ├── Arc.java               # Represents an arc (edge) for AC-3
│   ├── ParsedGraph.java       # Transfer graph data from input file to internal representation
│   └── Prune.java             # Represents a pruned value (immutable record)
│
└── helper/
    ├── Parser.java            # Reads and parses input files
    └── Printer.java           # Prints solution or debug information
```

---

## Input File Format

* **First line:** `colors=<k>` (integer k ≥ 1)
* **Remaining lines:** edges of the graph as `u,v` (integers, undirected)
* Blank lines and lines starting with `#` are ignored.

**Example:**

```
colors=3
1,2
2,3
3,1
3,4
```

---

## Output Format

* If a solution is found:

```
SOLUTION: {1: 1, 2: 2, 3: 3, 4: 1}
```

* If unsolvable:

```
failure
```

---

## How to Run

1. Place input files in `csp_files/` folder, e.g., `csp_small.txt` or `csp_tight.txt`.
2. Compile the project (assuming `src/` structure):

```bash
javac -d out $(find src/csp_coloring_algorithm -name "*.java")
```

3. Run the program, specifying the file(s):

```bash
java -cp out csp_coloring_algorithm.CSPColoring
```

* The program automatically processes all files listed in the main method.

---

## Implementation Details

### 1. **Backtracking**

* Recursively assigns colors to vertices.
* Uses **MRV heuristic**: chooses unassigned vertex with the fewest remaining domain values.
* Uses **LCV heuristic**: orders colors that least constrain neighbors first.

### 2. **AC-3**

* Enforces arc consistency after every assignment.
* Keeps domains consistent: removes values that are incompatible with neighbors.
* Uses **trail stack** for undoing domain changes when backtracking.

### 3. **Domain Management**

* All pruned values are stored in a `trail`.
* Allows efficient undo to a checkpoint during backtracking.

### 4. **Edge Case Handling**

* **Isolated vertices:** still assigned a color.
* **Duplicate edges:** normalized using `Set` in adjacency list.
* **Self-loops (`u,u`):** cause immediate failure.
* **Insufficient colors (`k` too small):** solver returns failure.

---

## Example Input/Output

**csp_small.txt**

```
colors=3
12,7
7,19
19,5
5,12
5,23
```

**Output**

```
SOLUTION: {1: 1, 2: 2, 3: 3, 4: 3, 5: 1, 6: 1, 7: 2}
```

**csp_tight.txt**

```
colors=4
11,7
11,3
11,18
7,3
7,18
3,18
18,22
22,5
5,11
```

**Output**

```
SOLUTION: {3: 2, 5: 1, 7: 3, 11: 4, 18: 1, 22: 2}
```
---

## Implementation Choices

* **Refactored into multiple packages**:

    * `solver`: algorithms
    * `modul`: data structures (Arc, Prune)
    * `helper`: file I/O and printing
* **AC-3 + Backtracking:** ensures efficiency for larger graphs.
* **Trail-based undo system:** avoids rebuilding domains from scratch.
* **Debugging:** optional debug logs show adjacency list, domain sizes, pruning, and backtracking steps.

---

## Notes

* Designed to be **extendable** for additional heuristics.
* Works for graphs with **isolated vertices**, **duplicate edges**, and **tight color requirements**.
* Easy to add **custom input files** by following the format.
