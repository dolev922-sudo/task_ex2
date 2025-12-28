package assignments.Ex2;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.Queue;

/**
 * This class represents a 2D map (int[w][h]) as a "screen" or a raster matrix or maze over integers.
 * This is the main class needed to be implemented.
 *
 * @author boaz.benmoshe
 *
 */
public class Map implements Map2D, Serializable {
    private int[][] _map;

    // edit this class below

    /**
     * Constructs a w*h 2D raster map with an init value v.
     *
     * @param w
     * @param h
     * @param v
     */
    //--- constructors ---
    public Map(int w, int h, int v) {
        if (w <= 0 || h <= 0) {
            throw new RuntimeException("Invalid width or height parameter");
        }
        init(w, h, v);
    }

    /**
     * Constructs a square map (size*size).
     *
     * @param size
     */

    public Map(int size) {
        this(size, size, 0);
    }

    /**
     * Constructs a map from a given 2D array.
     *
     * @param data
     */
    public Map(int[][] data) {
        init(data);
    }

    // --- Initializations ---

    /**
     * Initializes the 2D map with the given dimensions (w, h) and sets
     * every pixel/entry in the map to the specified default value (v).
     *
     * @param w the width (number of columns) for the new map
     * @param h the height (number of rows) for the new map
     * @param v the default value to fill the entire map with
     */
    @Override
    public void init(int w, int h, int v) {
        _map = new int[w][h];
        for (int i = 0; i < w; i++) {
            for (int j = 0; j < h; j++) {
                _map[i][j] = v;
            }
        }
    }

    /**
     * Initializes the map by copying the dimensions of a given 2D array.
     * This method allocates a new 2D array with the same width and height
     * as the provided array, but does not copy the values themselves.
     * * @param arr the 2D array to use as a template for dimensions.
     */
    @Override
    public void init(int[][] arr) {
        if (arr == null || arr.length == 0)
            return;
        int w = arr.length;
        int h = arr[0].length;
        _map = new int[w][h];
    }

    /**
     * Returns the internal 2D array representing the map.
     * This method provides direct access to the integer matrix where
     * each cell represents a pixel or a maze entry.
     *
     * @return the 2D integer array of this map.
     */
    @Override
    public int[][] getMap() {
        return _map;
    }

    /**
     * Returns the width of the 2D map.
     * The width is defined by the number of columns (first dimension)
     * of the internal 2D array.
     * * @return the width of the map.
     */
    @Override
    public int getWidth() {
        if (_map == null || _map.length == 0) return 0;
        return _map.length;
    }

    /**
     * Returns the height of the 2D map.
     * The height is defined by the number of rows (second dimension)
     * in the internal 2D array. If the map has no columns, the height is 0.
     *
     * @return the height of the map.
     */
    @Override
    public int getHeight() {
        if (_map == null || _map.length == 0) return 0;
        return _map[0].length;
    }

    /**
     * Returns the color (value) of the pixel at the specified [x,y] coordinates.
     * This method directly accesses the internal 2D array.
     *
     * @param x the x-coordinate (column) of the pixel
     * @param y the y-coordinate (row) of the pixel
     * @return the value stored at the given [x,y] position
     */
    @Override
    public int getPixel(int x, int y) {
        if (x < 0 || x >= getWidth() || y < 0 || y >= getHeight()) {
            return -1;
        }
        return _map[x][y];
    }

    /**
     * Returns the color (value) of the pixel at the position defined by
     * the given Pixel2D object.
     * This is a convenience method that extracts the x and y coordinates
     * from the object and calls the coordinate-based getPixel method.
     * @param p the Pixel2D object representing the coordinates
     * @return the value stored at the given pixel's position
     */
    @Override
    public int getPixel(Pixel2D p) {
        return getPixel(p.getX(), p.getY());
    }
    /**
     * Sets the color (value) of the pixel at the specified [x,y] coordinates.
     * This method updates the internal 2D array with the given value v.
     * @param x the x-coordinate (column) of the pixel to be updated
     * @param y the y-coordinate (row) of the pixel to be updated
     * @param v the new value (color) to set for this pixel
     */
    @Override
    public void setPixel(int x, int y, int v) {
        if (x >= 0 && x < getWidth() && y >= 0 && y < getHeight()) {
            _map[x][y] = v;
        }
    }
    /**
     * Sets the color (value) of the pixel at the position defined by
     * the given Pixel2D object to the specified value v.
     * This method extracts the coordinates from the Pixel2D object
     * and updates the map accordingly.
     * @param p the Pixel2D object representing the coordinates to be updated
     * @param v the new value (color) to set for this pixel
     */
    @Override
    public void setPixel(Pixel2D p, int v) {
        setPixel(p.getX(), p.getY(), v);

    }
    /**
     * Checks if the given Pixel2D point is within the boundaries of the map.
     * A point is considered inside if its x-coordinate is between 0 and width-1,
     * and its y-coordinate is between 0 and height-1.
     *
     * @param p the Pixel2D point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    @Override
    public boolean isInside(Pixel2D p) {
        if(p == null){
            return false;
        }
        boolean ans = true;
        int x = p.getX();
        int y = p.getY();
        if (x < 0 || y < 0 || x >= getWidth() || y >= getHeight()) {
            ans = false;
        }
        return ans;
    }
    /**
     * Compares the dimensions of this map with another Map2D object.
     * Two maps have the same dimensions if their widths are equal
     * AND their heights are equal.
     * @param p the other Map2D object to compare with
     * @return true if both maps have the same width and height, false otherwise
     */
    @Override
    public boolean sameDimensions(Map2D p) {
        if(p == null){
            return false;
        }
        return this.getWidth() == p.getWidth() && this.getHeight() == p.getHeight();
    }
    /**
     * Adds the values of another map (p) to the current map.
     * This operation is performed element-wise: this[i,j] = this[i,j] + p[i,j].
     * The operation is only performed if both maps have the same dimensions.
     * @param p the other Map2D to add to this map.
     */
    @Override
    public void addMap2D(Map2D p) {
        if (p != null && this.sameDimensions(p)) {
            for (int i = 0; i < this.getWidth(); i++) {
                for (int j = 0; j < this.getHeight(); j++) {
                    int combinedValue = this.getPixel(i, j) + p.getPixel(i, j);
                    this.setPixel(i, j, combinedValue);
                }
            }
        }
    }
    /**
     * Multiplies every element (pixel) in the map by a given scalar.
     * This operation scales the intensity or values of the entire map.
     * Note: Since the map stores integers, the result of the multiplication
     * is implicitly cast back to an int.
     * @param scalar the double value to multiply each pixel by.
     */
    @Override
    public void mul(double scalar) {
        for (int i = 0; i < _map.length; i++) {
            for (int j = 0; j < _map[i].length; j++) {
                _map[i][j]=(int)(_map[i][j]  * scalar);
            }
        }
    }
    /**
     * Rescales the map to a new dimension based on the given scaling factors.
     * The new width will be (width * sx) and the new height will be (height * sy).
     * This method uses the Nearest Neighbor approach to map new pixels back
     * to the original coordinates.
     * @param sx the scaling factor for the width
     * @param sy the scaling factor for the height
     */
    @Override
    public void rescale(double sx, double sy) {
        if(sx <= 0 || sy <= 0){
            return;
        }
        double newWidth = getWidth() * sx;
        double newHeight = getHeight() * sy;
        int roundedWidth = (int) Math.round(newWidth);
        int roundedHeight = (int) Math.round(newHeight);
        int[][] newMap = new int[roundedWidth][roundedHeight];
        if (roundedWidth <= 0) roundedWidth = 1;
        if (roundedHeight <= 0) roundedHeight = 1;
        for (int i = 0; i < roundedWidth; i++) {
            for (int j = 0; j < roundedHeight; j++) {
                int oldX = (int) (i / sx);
                int oldY = (int) (j / sy);
                if (oldX >= getWidth()) oldX = getWidth() - 1;
                if (oldY >= getHeight()) oldY = getHeight() - 1;
                newMap[i][j] = _map[oldX][oldY];
            }
        }
        _map = newMap;
    }
    /**
     * Draws a filled circle on the map.
     * The method iterates only over the bounding box of the circle for efficiency
     * and uses the Pythagorean theorem (distance formula) to determine
     * if a pixel is within the circle's radius.
     * @param center the center point of the circle (Pixel2D)
     * @param rad the radius of the circle
     * @param color the color (value) to fill the circle with
     */
    @Override
    public void drawCircle(Pixel2D center, double rad, int color) {
        if (rad < 0 || center == null) return;
        int minX = (int) Math.max(0, center.getX() - rad);
        int maxX = (int) Math.min(getWidth() - 1, center.getX() + rad);
        int minY = (int) Math.max(0, center.getY() - rad);
        int maxY = (int) Math.min(getHeight() - 1, center.getY() + rad);
        for (int i = minX; i <= maxX; i++) {
            for (int j = minY; j <= maxY; j++) {
                int dx = i - center.getX();
                int dy = j - center.getY();
                double distSq = dx * dx + dy * dy;
                if (distSq <= rad * rad) {
                    setPixel(i, j, color);
                }
            }
        }

    }
    /**
     * Draws a straight line between two points (p1 and p2) using a linear
     * interpolation algorithm.
     * The method handles different slopes by  iterating over the dominant axis
     * (x or y) to ensure a continuous line.
     * @param p1 the starting point of the line
     * @param p2 the ending point of the line
     * @param color the color (value) to draw the line with
     */
    @Override
    public void drawLine(Pixel2D p1, Pixel2D p2, int color) {
        if (p1 == null || p2 == null) return;
        int x1 = p1.getX(), y1 = p1.getY();
        int x2 = p2.getX(), y2 = p2.getY();

        if (x1 == x2 && y1 == y2) {
            if (isInside(p1)) setPixel(x1, y1, color);
            return;
        }
        int dx = x2 - x1;
        int dy = y2 - y1;
        if (Math.abs(dx) >= Math.abs(dy)) {
            int startX = Math.min(x1, x2);
            int endX = Math.max(x1, x2);
            double m = (double) dy / dx;

            for (int x = startX; x <= endX; x++) {
                int y = (int) Math.round(y1 + m * (x - x1));
                if (x >= 0 && x < getWidth() && y >= 0 && y < getHeight()) {
                    _map[x][y] = color;
                }
            }
        } else {
            int startY = Math.min(y1, y2);
            int endY = Math.max(y1, y2);
            double m_inv = (double) dx / dy;

            for (int y = startY; y <= endY; y++) {
                int x = (int) Math.round(x1 + m_inv * (y - y1));
                if (x >= 0 && x < getWidth() && y >= 0 && y < getHeight()) {
                    _map[x][y] = color;
                }
            }
        }
    }
    /**
     * Draws a filled rectangle on the map defined by two opposite corners (p1 and p2).
     * The method automatically determines the top-left and bottom-right coordinates
     * to ensure the rectangle is drawn correctly regardless of the order of points.
     * @param p1 one corner of the rectangle
     * @param p2 the opposite corner of the rectangle
     * @param color the color (value) to fill the rectangle with
     */
    @Override
    public void drawRect(Pixel2D p1, Pixel2D p2, int color) {
        if (p1 == null || p2 == null) return;
        int x1 = p1.getX(), y1 = p1.getY();
        int x2 = p2.getX(), y2 = p2.getY();
        if (x1 == x2 && y1 == y2) {
            if (isInside(p1))
                setPixel(x1, y1, color);
        }
        int startX = Math.min(x1, x2);
        int endX = Math.max(x1, x2);
        int startY = Math.min(y1, y2);
        int endY = Math.max(y1, y2);
        for (int x = startX; x <= endX; x++) {
            for (int y = startY; y <= endY; y++) {
                setPixel(x, y, color);
            }
        }

    }
    /**
     * Compares this map to the specified object for equality.
     * Two maps are considered equal if they have the same dimensions and
     * every corresponding pixel contains the same value.
     * @param ob the object to compare this map against
     * @return true if the given object represents a Map2D equivalent to this map
     */
    @Override
    public boolean equals(Object ob) {

        if (this == ob)
            return true;
        if (!(ob instanceof Map2D))
            return false;
        Map2D other = (Map2D) ob;
        if (this.getWidth() != other.getWidth() || this.getHeight() != other.getHeight())
            return false;
        for (int x = 0; x < getWidth(); x++) {
            for (int y = 0; y < getHeight(); y++) {
                if (this.getPixel(x, y) != other.getPixel(x, y)) {
                    return false;
                }
            }
        }
        return true;
    }
    /**
     * My javadoc
     * Fills a connected area with a new color (new_v) starting from pixel xy.
     * The area includes all pixels connected to the start pixel that share its original color.
     * If cyclic is true, the filling can "wrap around" the edges of the map.
     * @param xy the starting pixel
     * @param new_v the new color to fill with
     * @param cyclic whether the map edges are connected
     * @return the number of pixels that were newly colored
     */
    @Override
    /**
     * Fills this map with the new color (new_v) starting from p.
     * https://en.wikipedia.org/wiki/Flood_fill
     */
    public int fill(Pixel2D xy, int new_v, boolean cyclic) {
        if (xy == null || !isInside(xy)) return 0;
        int old_color = getPixel(xy);
        if (old_color == new_v)
            return 0;
        int count = 0;
        if (!isInside(xy)) {
            return 0;
        }
        Queue<Pixel2D> queue = new LinkedList<>();
        queue.add(xy);
        setPixel(xy.getX(), xy.getY(), new_v);
        count++;
        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};
        while (!queue.isEmpty()) {
            Pixel2D curr_xy = queue.poll();
            for (int x = 0; x < dx.length; x++) {
                int next_x = curr_xy.getX() + dx[x];
                int next_y = curr_xy.getY() + dy[x];
                if (cyclic) {
                    next_x = (curr_xy.getX() + dx[x]) % _map.length;
                    next_y = (curr_xy.getY() + dy[x]) % _map[0].length;
                }
                Pixel2D next_xy = new Index2D(next_x, next_y);
                if (isInside(next_xy) && getPixel(next_xy) == old_color) {
                    setPixel(next_xy.getX(), next_xy.getY(), new_v);
                    queue.add(next_xy);
                    count++;
                }
            }
        }
        return count;
    }
    /**
     * Calculates the shortest path between two pixels p1 and p2.
     * The method first generates a distance map from p1 using BFS and then
     * backtracks from p2 to p1 by always choosing a neighbor with a distance
     * value exactly 1 less than the current pixel.
     * @param p1 the starting pixel
     * @param p2 the target pixel
     * @param obsColor the color defined as an obstacle
     * @param cyclic whether the path can wrap around map edges
     * @return an array of Pixel2D representing the path, or null if no path exists
     */
    @Override
    /**
     * BFS like shortest the computation based on iterative raster implementation of BFS, see:
     * https://en.wikipedia.org/wiki/Breadth-first_search
     */
    public Pixel2D[] shortestPath(Pixel2D p1, Pixel2D p2, int obsColor, boolean cyclic) {
        Map2D dist_map = allDistance(p1, obsColor, cyclic);
        int distance = dist_map.getPixel(p2);
        Pixel2D[] ans = new Pixel2D[distance + 1];
        if (distance == -1)
            return null;
        Pixel2D curr = p2;
        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};
        for (int d = distance; d >= 0; d--) {
            ans[d] = curr;
            if (d == 0) {
                break;
            }
            boolean found_next = false;
            for (int x = 0; x < dx.length && !found_next; x++) {
                int next_x = curr.getX() + dx[x];
                int next_y = curr.getY() + dy[x];
                if (cyclic) {
                    next_x = (curr.getX() + dx[x]) % getWidth();
                    next_y = (curr.getY() + dy[x]) % getHeight();
                }
                Pixel2D next_p = new Index2D(next_x, next_y);
                if (isInside(next_p) || dist_map.getPixel(next_p) == distance + 1) {
                    curr = next_p;
                    found_next = true;
                }
            }
        }
        return ans;
    }
    /**
     * Computes a distance map from a starting point to all reachable pixels.
     * Uses the Breadth-first_search algorithm to find the shortest distance (in steps) to each cell.
     * Obstacles are ignored and marked with -1.
     * @param start the starting pixel
     * @param obsColor the color of pixels that act as obstacles
     * @param cyclic whether the map should be treated as wrapping around its edges
     * @return a Map2D where each cell contains its distance from start, or -1 if unreachable
     */
    @Override
    public Map2D allDistance(Pixel2D start, int obsColor, boolean cyclic) {
        Map2D ans = new Map(getWidth(), getHeight(), -1);
        if (start == null || !isInside(start) || obsColor == getPixel(start)) {
            return ans;
        }
        setPixel(start, 0);
        Queue<Pixel2D> queue = new LinkedList<>();
        queue.add(start);
        int[] dx = {1, -1, 0, 0};
        int[] dy = {0, 0, 1, -1};
        while (!queue.isEmpty()) {
            Pixel2D curr_p = queue.poll();
            int diss = ans.getPixel(curr_p);
            for (int x = 0; x < dx.length; x++) {
                int next_x = curr_p.getX() + dx[x];
                int next_y = curr_p.getY() + dy[x];
                if (cyclic) {
                    next_x = (curr_p.getX() + dx[x]) % getWidth();
                    next_y = (curr_p.getY() + dy[x]) % getHeight();
                }
                Pixel2D next_dis = new Index2D(next_x, next_y);
                if (isInside(next_dis) && getPixel(next_dis) != obsColor && ans.getPixel(next_dis) == -1 ) {
                    ans.setPixel(next_dis, diss + 1);
                    queue.add(next_dis);
                }
            }

        }
        return ans;
    }
    ////////////////////// Private Methods ///////////////////////
}
