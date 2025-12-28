This is a concise README guide for Assignment 2 in the Introduction to Computer Science course (2026A). This project focuses on implementing a system for managing and processing 2D maps (matrices) through graphical tools, search algorithms, and basic image processing.
---- Basic Management-----
1.init: Initializes the map with specific dimensions and a default value, or copies dimensions from an existing 2D array.

2.getPixel / setPixel: Accesses and updates the value of a specific cell (x, y) while ensuring coordinates are within the map boundaries.

3.isInside: Validates whether a given coordinate exists within the current matrix boundaries.

4.sameDimensions: Compares two maps to verify they have identical widths and heights.

--- Drawing Tools----
1.drawRect: Fills a solid rectangle defined by two opposite corner pixels.

2.drawLine: Draws a straight line between two points using linear interpolation to ensure continuity across different slopes.

3.drawCircle: Paints a filled circle around a center point based on the Euclidean distance formula.

---- Map Processing----
1.rescale: Changes the map dimensions (stretching or shrinking) using the Nearest Neighbor approach to preserve data integrity.

2.addMap2D: Performs element-wise addition of another map's values to the current map, provided dimensions are identical.

3.mul: Multiplies all map values by a given scalar, useful for adjusting "color" intensities.

--- Algorithms---
1.fill (Flood Fill): Fills a connected area with a new color starting from a given point. It supports a Cyclic mode where the fill wraps around map edges.

2.allDistance: Calculates the shortest distance from a source to all reachable pixels using a Breadth-First Search (BFS) algorithm, avoiding designated obstacles.

3.shortestPath: Finds the shortest path between two points by first generating a distance map and then backtracking from the target to the source.

---- Graphical Interface & File Management(Ex2_GUI)-----
1.drawMap: Graphically displays the map using the StdDraw library, rendering pixels as colored squares with an optional grid.

2.saveMap / loadMap: Exports and imports map data to/from CSV (comma-separated values) text files.

3.initMenu: Uses Java Reflection to inject a "Tools" menu into the StdDraw window, allowing users to select drawing tools and trigger algorithms.
<img width="598" height="634" alt="image" src="https://github.com/user-attachments/assets/517cd072-6a8b-48c6-be6b-3429bb298b97" />
