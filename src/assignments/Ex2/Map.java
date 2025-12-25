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
    @Override
    public void init(int w, int h, int v) {
        _map = new int[w][h];
        for (int i = 0; i < w; i++) {
            for (int j = 0; j < h; j++) {
                _map[i][j] = v;
            }
        }
    }

    @Override
    public void init(int[][] arr) {
        if (arr == null || arr.length == 0)
            return;
        int w = arr.length;
        int h = arr[0].length;
        _map = new int[w][h];
    }

    @Override
    public int[][] getMap() {
        int[][] ans = null;

        return ans;
    }

    @Override
    public int getWidth() {
        return _map.length;
    }

    @Override
    public int getHeight() {
        if (_map.length == 0) return 0;
        return _map[0].length;
    }

    @Override
    public int getPixel(int x, int y) {
        return _map[x][y];
    }

    @Override
    public int getPixel(Pixel2D p) {
        return getPixel(p.getX(), p.getY());
    }

    @Override
    public void setPixel(int x, int y, int v) {
        _map[x][y] = v;
    }

    @Override
    public void setPixel(Pixel2D p, int v) {
        setPixel(p.getX(), p.getY(), v);

    }

    @Override
    public boolean isInside(Pixel2D p) {
        boolean ans = true;
        int x = p.getX();
        int y = p.getY();
        if (x < 0 || y < 0 || x >= getWidth() || y >= getHeight()) {
            ans = false;
        }
        return ans;
    }

    @Override
    public boolean sameDimensions(Map2D p) {
        boolean ans = true;
        if (getWidth() != p.getWidth() || getHeight() != p.getHeight()) {
            ans = false;
        }
        return ans;
    }

    @Override
    public void addMap2D(Map2D p) {
        int[][] new_map = new int[getWidth()][getHeight()];
        if (p.sameDimensions(this)) {
            for (int i = 0; i < p.getWidth(); i++) {
                for (int j = 0; j < p.getHeight(); j++) {
                    int combinedValue = this.getPixel(i, j) + p.getPixel(i, j);
                    this.setPixel(i, j, combinedValue);
                }
            }
        }
    }

    @Override
    public void mul(double scalar) {
        for (int i = 0; i < _map.length; i++) {
            for (int j = 0; j < _map[i].length; j++) {
                _map[i][j] *= scalar;
            }
        }
    }

    @Override
    public void rescale(double sx, double sy) {
        double newWidth = getWidth() * sx;
        double newHeight = getHeight() * sy;
        int roundedWidth = (int) Math.round(newWidth);
        int roundedHeight = (int) Math.round(newHeight);
        int[][] newMap = new int[roundedWidth][roundedHeight];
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

    @Override
    public void drawCircle(Pixel2D center, double rad, int color) {
        if (rad < 0) return;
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

    @Override
    public void drawLine(Pixel2D p1, Pixel2D p2, int color) {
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

    @Override
    public void drawRect(Pixel2D p1, Pixel2D p2, int color) {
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
                setPixel(x,y,color);
            }
        }

    }

    @Override
    public boolean equals(Object ob) {

        if( this == ob)
            return true;
        if(!(ob instanceof Map2D))
            return false;
        Map2D other = (Map2D)ob;
        if(this.getWidth() != other.getWidth() || this.getHeight() != other.getHeight())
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

    @Override
    /**
     * Fills this map with the new color (new_v) starting from p.
     * https://en.wikipedia.org/wiki/Flood_fill
     */
    public int fill(Pixel2D xy, int new_v, boolean cyclic) {
       int old_color = getPixel(xy);
       if (old_color ==  new_v)
           return 0;
       int count = 0 ;
       if (!isInside(xy)){
           return 0;
       }
       Queue<Pixel2D> queue = new LinkedList<>();
       queue.add(xy);
       setPixel(xy.getX(), xy.getY(), new_v);
       count++;
       int [] dx ={1,-1,0,0};
       int [] dy ={0,0,1,-1};
       while (!queue.isEmpty()) {
           Pixel2D curr_xy = queue.poll();
           for (int x = 0; x < dx.length; x++) {
               int next_x = curr_xy.getX() + dx[x];
               int next_y = curr_xy.getY() + dy[x];
               if (cyclic) {
                   next_x = (curr_xy.getX() + dx[x])%_map.length;
                   next_y = (curr_xy.getY() + dy[x])%_map[0].length;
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

    @Override
    /**
     * BFS like shortest the computation based on iterative raster implementation of BFS, see:
     * https://en.wikipedia.org/wiki/Breadth-first_search
     */
    public Pixel2D[] shortestPath(Pixel2D p1, Pixel2D p2, int obsColor, boolean cyclic) {
        Map2D dist_map = allDistance(p1,obsColor,cyclic);
        int distance = dist_map.getPixel(p2);
        Pixel2D[] ans =  new Pixel2D[distance + 1];
        if (distance == -1)
            return ans = null;
        Pixel2D curr = p2;
        int [] dx ={1,-1,0,0};
        int [] dy ={0,0,1,-1};
        for (int d = distance; d >=0 ; d--) {
            ans [d] =curr;
            if (d == 0){
                break;
            }
            boolean found_next = false;
            for (int x = 0; x < dx.length && !found_next; x++) {
                int next_x = curr.getX() + dx[x];
                int next_y = curr.getY() + dy[x];
                if (cyclic){
                    next_x = (curr.getX() + dx[x])%getWidth();
                    next_y = (curr.getY() + dy[x])%getHeight();
                }
                Pixel2D next_p = new Index2D(next_x, next_y);
                if(isInside(next_p)|| dist_map.getPixel(next_p) ==distance +1){
                    curr = next_p;
                    found_next = true;
                }
            }
        }
        return ans;
    }

    @Override
    public Map2D allDistance(Pixel2D start, int obsColor, boolean cyclic) {
        Map2D ans = new Map(getWidth(), getHeight(),-1);
        if(start == null || !isInside(start) || obsColor == getPixel(start)){
            return ans;
        }
        setPixel(start,0);
        Queue<Pixel2D> queue = new LinkedList<>();
        queue.add(start);
        int [] dx ={1,-1,0,0};
        int [] dy ={0,0,1,-1};
        while (!queue.isEmpty()) {
            Pixel2D curr_p = queue.poll();
            int diss = ans.getPixel(curr_p);
            for (int x = 0; x < dx.length; x++) {
                int next_x = curr_p.getX() + dx[x];
                int next_y = curr_p.getY() + dy[x];
                if (cyclic) {
                    next_x = (curr_p.getX() + dx[x])%getWidth();
                    next_y = (curr_p.getY() + dy[x])%getHeight();
                }
                Pixel2D next_dis = new Index2D(next_x, next_y);
                if(isInside(next_dis) && getPixel(next_dis) != obsColor && ans.getPixel(next_dis) == obsColor){
                    ans.setPixel(next_dis,diss + 1);
                    queue.add(next_dis);
                }
            }

        }
        return ans;
    }
    ////////////////////// Private Methods ///////////////////////
}
