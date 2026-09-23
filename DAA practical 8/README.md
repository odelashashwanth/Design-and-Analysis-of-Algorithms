BFS and DFS — Summary
🔵 BFS (Breadth-First Search)

Definition:
BFS is a graph/tree traversal algorithm that visits all the neighboring nodes first, then moves to the next level.

Key Points
Full form: Breadth-First Search
Uses a Queue (FIFO)
Starts from a selected source/start node
Visits nodes level by level
Uses a visited array/set to avoid visiting the same node repeatedly.
Can be used to find the shortest path in an unweighted graph.
Commonly used in graphs, trees, networking, and shortest-path problems.
Example

Graph:

       A
      / \
     B   C
    / \   \
   D   E   F

BFS starting from A:

A → B → C → D → E → F
Working
Start with A.
Put A into the queue.
Remove A and visit it.
Add its unvisited neighbors B and C.
Visit B, then C.
Continue until the queue becomes empty.
🟢 DFS (Depth-First Search)

Definition:
DFS is a graph/tree traversal algorithm that explores one path as deeply as possible before backtracking.

Key Points
Full form: Depth-First Search
Uses a Stack (LIFO) or Recursion
Goes deep into one branch before exploring another.
Uses a visited array/set to avoid repeated visits.
Commonly used for path finding, cycle detection, connected components, and maze problems.
Example

Using the same graph:

       A
      / \
     B   C
    / \   \
   D   E   F

One possible DFS starting from A:

A → B → D → E → C → F
Working
Start at A.
Visit A.
Go to B.
Go deeper to D.
When there are no more unvisited nodes, backtrack.
Visit E.
Backtrack to A.
Visit C, then F.
🔥 BFS vs DFS
Feature	BFS	DFS
Full form	Breadth-First Search	Depth-First Search
Approach	Level by level	Go deep first
Data structure	Queue	Stack
Principle	FIFO	LIFO
Uses recursion	Usually no	Yes, commonly
Shortest path	Yes, for unweighted graphs	Not necessarily
Backtracking	Less emphasized	Important
Memory	Can require more memory	Often less for deep graphs
Applications	Shortest path, level traversal	Cycle detection, maze, connectivity
