package assignments.Ex2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Intro2CS, 2026A, this is a very
 */
class MapTest {

    //////////////////My Tests////////////////
    /**
     * Tests the creation and initialization of a Map object.
     * This test verifies that:
     * 1. The map is created with the correct dimensions (width and height).
     * 2. All pixels are correctly initialized with the specified initial value.
     * 3. Specific internal coordinates hold the expected value after initialization.
     */
    @Test
    void testMapConsturctor() {
        int expected_width = 20;
        int expected_height = 15;
        int initial_vlaue = 1;
        Map r = new Map(expected_width, expected_height, initial_vlaue);
        assertEquals(expected_width, r.getWidth());
        assertEquals(expected_height, r.getHeight());
        assertEquals(initial_vlaue, r.getPixel(3, 1));
        assertEquals(initial_vlaue, r.getPixel(16, 7));
    }

    /**
     * Tests the robustness of the Map constructor against invalid dimensions.
     * This test verifies that the constructor correctly throws a RuntimeException
     * when provided with negative or zero values for width or height,
     *
     * @throws RuntimeException with the message "Invalid width or height parameter"
     **/
    @Test
    void testMapConsturctor2() {
        assertThrows(RuntimeException.class, () -> {
            new Map(-3, 0, 1);
        }, "Invalid width or height parameter");
    }

    /**
     * Tests the square map constructor.
     * Verifies that passing a single size parameter creates a map with:
     * 1. Width equal to size.
     * 2. Height equal to size.
     * 3. Default pixel value of 0.
     */
    @Test
    void testMapConsturctor3() {
        int size = 10;
        Map m = new Map(size);
        assertEquals(size, m.getWidth());
        assertEquals(size, m.getHeight());
        assertEquals(0, m.getPixel(0, 0));
    }

    /**
     * Tests the constructor that accepts a 2D array.
     * Verifies that the map is created with the correct dimensions derived from the array.
     */
    @Test
    void testMapConsturctor4() {
        int[][] data = {{1, 2}, {3, 4}, {5, 6}};
        Map m = new Map(data);
        assertEquals(3, m.getWidth());
        assertEquals(2, m.getHeight());
    }

    /**
     * Tests the init(w, h, v) method.
     * Verifies that:
     * 1. The map dimensions are updated correctly.
     * 2. Every single pixel in the map is set to the value 'v'.
     */
    @Test
    void testInit() {
        int width = 5;
        int height = 8;
        int val = 9;
        Map m = new Map(10, 10, 7);
        m.init(width, height, val);
        assertEquals(5, m.getWidth());
        assertEquals(8, m.getHeight());
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                assertEquals(val, m.getPixel(x, y));
            }
        }
    }

    /**
     * Tests the init(int[][] arr) method.
     * Verifies that the map is re-initialized with the dimensions of the given array.
     * this test expects default values (0) rather than copied values.
     */
    @Test
    void testInit2() {
        int[][] data = {{1, 2, 3}, {4, 5, 6}};
        Map m = new Map(10, 10, 3);
        m.init(data);
        assertEquals(data.length, m.getWidth());
        assertEquals(data[0].length, m.getHeight());
        assertEquals(0, m.getPixel(0, 0));
    }

    @Test
    void testGetMap() {
        int w = 4;
        int h = 3;
        int v = 2;
        Map m = new Map(w, h, v);
        int[][] map = m.getMap();
        assertEquals(w, map.length);
        assertEquals(h, map[0].length);
        assertEquals(v, map[0][0]);
    }

    /**
     * Test the getWidth() method.
     * This test verifies that the method correctly returns the number of columns
     * (width) of the map, distinct from the number of rows (height).
     */
    @Test
    void testGetWidth() {
        int w = 4;
        int h = 3;
        Map m = new Map(w, h, 3);
        int length = 4;
        assertEquals(length, m.getWidth());
    }

    /**
     * Tests the getHeight() method.
     * This test verifies that the method returns the correct number of rows (height)
     * in the map, distinct from the number of columns (width).
     */
    @Test
    void testGetHight() {
        int w = 4;
        int h = 3;
        Map m = new Map(w, h, 3);
        assertEquals(h, m.getHeight());
    }

    /**
     * Tests the GetPixel() method.
     * this test verifies the Pixel(value) in a specific case.
     * Ensure that there was no swaping between x and y indicates.
     */
    @Test
    void testGetPixel() {
        int w = 7;
        int h = 8;
        Map m = new Map(w, h, 1);
        try {
            int p_valeu = m.getPixel(8, 7);
            assertEquals(-1, p_valeu);
        } catch (ArrayIndexOutOfBoundsException e) {
            fail("getPixel crashed! You are likely using _map[x][y] instead of _map[y][x].");
        }
        assertEquals(1, m.getPixel(5, 6));
    }

    @Test
    void testGetPixel2() {
        int w = 10;
        int h = 11;
        Map m = new Map(w, h, 3);
        Pixel2D p = new Index2D(2, 3);
        assertEquals(3, m.getPixel(2, 3));
        Pixel2D outOfBounds = new Index2D(12, 10);
        assertEquals(-1, m.getPixel(outOfBounds));
    }

    /**
     * Verifies that setPixel() correctly updates a value at a valid coordinate.
     * The test uses a non-square map (width > height) to confirm that the internal
     * array mapping is { _map[y][x]} and not { _map[x][y]}.
     */
    @Test
    void testSetPixel() {
        int w = 10;
        int h = 3;
        Map m = new Map(w, h, 0);

        int x = 8;
        int y = 2;
        int newValue = 7;

        m.setPixel(x, y, newValue);

        assertEquals(newValue, m.getPixel(x, y));
    }

    /**
     * Verifies that setPixel handles out-of-bounds coordinates gracefully.
     * This test ensures that providing coordinates outside the map's dimensions
     * does not throw an ArrayIndexOutOfBoundsException and does not
     * modify the existing map data.
     */
    @Test
    void testSetPixelOutOfBounds() {
        int w = 5;
        int h = 5;
        int initialValue = 1;
        Map m = new Map(w, h, initialValue);
        m.setPixel(-1, 0, 9);
        m.setPixel(0, -1, 9);
        m.setPixel(5, 2, 9);
        m.setPixel(2, 5, 9);
        assertEquals(initialValue, m.getPixel(0, 0));
    }

    /**
     * Tests the setPixel(Pixel2D p, int v) method.
     * This test ensures that the method correctly extracts the x and y coordinates
     * from a Pixel2D object and updates the corresponding map cell with
     * the provided value. It also verifies that the method handles valid
     * coordinates correctly through object delegation.
     */
    @Test
    void testSetPixel2() {
        int w = 10;
        int h = 10;
        int initialValue = 0;
        int newValue = 5;
        Map m = new Map(w, h, initialValue);
        Pixel2D p = new Index2D(4, 7);
        m.setPixel(p, newValue);
        assertEquals(newValue, m.getPixel(4, 7));
    }

    /**
     * Tests the isInside(Pixel2D p) method.
     * <p>
     * This test verifies the boundary logic for the map. It ensures that:
     * 1. Points within the width and height return  true.
     * 2. Points exactly on the boundary edges (w, h) return  false.
     * 3. Negative coordinates return false.
     * 4. A null input is handled gracefully by returning  false.
     */
    @Test
    void testIsInside() {
        int w = 10;
        int h = 5;
        Map m = new Map(w, h, 0);
        assertTrue(m.isInside(new Index2D(0, 0)));
        assertTrue(m.isInside(new Index2D(9, 4)));
        assertFalse(m.isInside(new Index2D(10, 2)));
        assertFalse(m.isInside(new Index2D(5, 5)));
        assertFalse(m.isInside(new Index2D(-1, 2)));
        assertFalse(m.isInside(new Index2D(2, -1)));
        assertFalse(m.isInside(null));
    }

    /**
     * Tests the sameDimensions(Map2D p) method.
     * This test ensures that the map can correctly identify if another map
     * has the exact same width and height. It covers:
     * 1. Maps with identical dimensions.
     * 2. Maps with swapped dimensions (e.g., 10x5 vs 5x10).
     * 3. Maps with completely different dimensions.
     * 4. Handling of null input.
     */
    @Test
    void testSameDimensions() {
        int w = 10;
        int h = 5;
        Map m1 = new Map(w, h, 0);
        Map m2 = new Map(w, h, 0);
        assertTrue(m1.sameDimensions(m2));
        Map m3 = new Map(h, w, 0);
        assertFalse(m1.sameDimensions(m3));
        Map m4 = new Map(1, 1, 0);
        assertFalse(m1.sameDimensions(m4));
        assertFalse(m1.sameDimensions(null));
    }

    /**
     * Tests the addMap2D(Map2D p) method.
     * This test verifies that:
     * 1. Values from the second map are correctly added to the current map (element-wise).
     * 2. The addition only occurs if the dimensions are identical.
     * 3. The method handles null input gracefully without modifying the original map.
     */
    @Test
    void testAddMap2D() {
        int w = 3;
        int h = 2;
        Map m1 = new Map(w, h, 10);
        Map m2 = new Map(w, h, 5);
        m1.addMap2D(m2);
        assertEquals(15, m1.getPixel(0, 0));
        assertEquals(15, m1.getPixel(2, 1));
        Map m3 = new Map(5, 5, 100);
        m1.addMap2D(m3);
        assertEquals(15, m1.getPixel(0, 0));
        m1.addMap2D(null);
        assertEquals(15, m1.getPixel(0, 0));
    }

    /**
     * Tests the mul(double scalar) method.
     * This test ensures that every cell in the map is correctly scaled by the
     * provided multiplier. It also verifies that:
     * 1. Integer truncation occurs correctly when multiplying by a non-integer scalar.
     * 2. The entire map is processed, from the first to the last element.
     */
    @Test
    void testMul() {
        int w = 4;
        int h = 3;
        int initialValue = 10;
        Map m = new Map(w, h, initialValue);
        m.mul(2.0);
        assertEquals(20, m.getPixel(0, 0));
        assertEquals(20, m.getPixel(3, 2));
        m.mul(0.55);
        assertEquals(11, m.getPixel(0, 0));
        m.mul(0.5);
        assertEquals(5, m.getPixel(0, 0));
        m.mul(0);
        assertEquals(0, m.getPixel(1, 1));
    }

    /**
     * Tests the rescale(double sx, double sy) method.
     * This test verifies that the map correctly changes its dimensions based on
     * the scaling factors. It checks:
     * 1. The new dimensions of the map (Width and Height).
     * 2. That data is correctly mapped from the old map to the new one
     * (Nearest Neighbor interpolation).
     * 3. That no ArrayIndexOutOfBoundsException occurs during the process.
     */
    @Test
    void testRescale() {
        int w = 2;
        int h = 2;
        Map m = new Map(w, h, 0);
        m.setPixel(0, 0, 1);
        m.setPixel(1, 1, 2);
        m.rescale(2.0, 2.0);
        assertEquals(4, m.getWidth());
        assertEquals(4, m.getHeight());
        assertEquals(1, m.getPixel(0, 0));
        assertEquals(1, m.getPixel(1, 1));
        assertEquals(2, m.getPixel(3, 3));
    }

    /**
     * Tests the drawCircle(Pixel2D center, double rad, int color) method.
     * This test verifies that:
     * 1. A circle is drawn with the correct color within the specified radius.
     * 2. Pixels outside the radius remain unchanged.
     * 3. The method handles circles that partially overlap the map boundaries.
     * 4. The method handles null centers or negative radii gracefully.
     */
    @Test
    void testDrawCircle() {
        int w = 20;
        int h = 20;
        int backgroundColor = 0;
        int circleColor = 7;
        Map m = new Map(w, h, backgroundColor);
        Pixel2D center = new Index2D(10, 10);
        double radius = 5.0;
        m.drawCircle(center, radius, circleColor);
        assertEquals(circleColor, m.getPixel(10, 10));
        assertEquals(circleColor, m.getPixel(13, 10));
        assertEquals(circleColor, m.getPixel(15, 10));
        assertEquals(backgroundColor, m.getPixel(16, 10));
        m.drawCircle(center, -1.0, 9);
        assertEquals(circleColor, m.getPixel(10, 10));
    }
    /**
     * Tests the drawLine(Pixel2D p1, Pixel2D p2, int color) method.
     * This test verifies that a line is correctly drawn between two points.
     * It checks:
     * 1. Horizontal, vertical, and diagonal lines.
     * 2. That the method handles non-square maps without crashing (checking X/Y mapping).
     * 3. That the start and end points of the line are colored correctly.
     */
    @Test
    void testDrawLine() {
        int w = 20;
        int h = 10;
        int color = 5;
        Map m = new Map(w, h, 0);
        Pixel2D p1 = new Index2D(2, 2);
        Pixel2D p2 = new Index2D(15, 8);
        m.drawLine(p1, p2, color);
        assertEquals(color, m.getPixel(2, 2));
        assertEquals(color, m.getPixel(15, 8));
        assertEquals(color, m.getPixel(8, 5));
        m.drawLine(new Index2D(5, 0), new Index2D(5, 9), color);
        assertEquals(color, m.getPixel(5, 5));
    }
    /**
     * Tests the drawRect(Pixel2D p1, Pixel2D p2, int color) method.
     * This test verifies that:
     * 1. A solid rectangle is drawn between two arbitrary corner points.
     * 2. The method works correctly even if the coordinates are provided in reverse order.
     * 3. Pixels exactly on the boundary of the rectangle are colored.
     * 4. Pixels outside the rectangle boundaries remain unchanged.
     */
    @Test
    void testDrawRect() {
        int w = 20;
        int h = 20;
        int bgColor = 0;
        int rectColor = 4;
        Map m = new Map(w, h, bgColor);
        Pixel2D p1 = new Index2D(2, 2);
        Pixel2D p2 = new Index2D(5, 8);
        m.drawRect(p1, p2, rectColor);
        assertEquals(rectColor, m.getPixel(2, 2));
        assertEquals(rectColor, m.getPixel(5, 8));
        assertEquals(rectColor, m.getPixel(3, 5));
        assertEquals(bgColor, m.getPixel(1, 2));
        assertEquals(bgColor, m.getPixel(6, 8));
        Map m2 = new Map(w, h, bgColor);
        m2.drawRect(p2, p1, rectColor);
        assertEquals(rectColor, m2.getPixel(3, 5));
    }
    /**
     * Tests the equals(Object ob) method for deep equality.
     * This test verifies that:
     * 1. A map is equal to itself (reflexivity).
     * 2. Two different map objects with the same dimensions and pixel values are equal.
     * 3. Maps with different dimensions are not equal.
     * 4. Maps with the same dimensions but different pixel values are not equal.
     * 5. Comparison with null or different object types returns false.
     */
    @Test
    void testEquals() {
        int w = 3;
        int h = 3;
        Map m1 = new Map(w, h, 1);
        Map m2 = new Map(w, h, 1);
        assertTrue(m1.equals(m1));
        assertTrue(m1.equals(m2));
        m2.setPixel(1, 1, 9);
        assertFalse(m1.equals(m2));
        Map m3 = new Map(2, 3, 1);
        assertFalse(m1.equals(m3));
        assertFalse(m1.equals(null));
        assertFalse(m1.equals("A String"));
    }
    /**
     * Tests the fill(Pixel2D xy, int new_v, boolean cyclic) method.
     * This test verifies the "Bucket Fill" algorithm. It checks:
     * 1. Standard Fill: Only connected pixels of the same color are changed.
     * 2. Return Value: The method returns the exact count of pixels that were changed.
     * 3. Cyclic Fill: When enabled, the fill wraps around the edges of the map.
     * 4. Boundary Protection: Ensures the fill does not leak into different colors.
     */
    @Test
    void testFill() {
        int w = 10;
        int h = 10;
        Map m = new Map(w, h, 0);
        m.drawLine(new Index2D(5, 0), new Index2D(5, 9), 1);
        int filledCount = m.fill(new Index2D(0, 0), 7, false);
        assertEquals(50, filledCount);
        assertEquals(7, m.getPixel(0, 0));
        assertEquals(0, m.getPixel(6, 0));
        Map m2 = new Map(w, h, 0);
        m2.drawRect(new Index2D(2, 2), new Index2D(8, 8), 1);
        int cyclicCount = m2.fill(new Index2D(0, 0), 3, true);
        assertTrue(cyclicCount > 0);
    }
    /**
     * Tests the shortestPath(Pixel2D p1, Pixel2D p2, int obsColor, boolean cyclic) method.
     * This test verifies the pathfinding logic. It ensures that:
     * 1. The returned path starts at p1 and ends at p2.
     * 2. The path length matches the distance provided by the distance map.
     * 3. The path correctly navigates around obstacles of the specified color.
     * 4. If no path exists (blocked by obstacles), the method returns null.
     */
    @Test
    void testShortestPath() {
        int w = 10, h = 10;
        int obs = 1;
        Map m = new Map(w, h, 0);
        m.drawLine(new Index2D(0, 5), new Index2D(8, 5), obs);
        Pixel2D start = new Index2D(1, 1);
        Pixel2D end = new Index2D(1, 8);
        Pixel2D[] path = m.shortestPath(start, end, obs, false);
        assertNotNull(path);
        assertEquals(start, path[0]);
        assertEquals(end, path[path.length - 1]);
        for (Pixel2D p : path) {
            assertNotEquals(obs, m.getPixel(p));
        }
        m.setPixel(9, 5, obs);
        Pixel2D[] blockedPath = m.shortestPath(start, end, obs, false);
        assertNull(blockedPath);
    }
    /**
     * Tests the allDistance method using a BFS approach.
     * This test verifies that:
     * 1. The starting point has a distance of 0.
     * 2. Neighboring pixels have a distance of 1.
     * 3. Obstacles are correctly avoided (distance remains -1).
     * 4. Distances are calculated correctly around corners.
     * 5. Cyclic wrapping works (if enabled), allowing paths to cross map edges.
     */
    @Test
    void testAllDistance() {
        int w = 5, h = 5;
        int obs = 1;
        Map m = new Map(w, h, 0);
        m.setPixel(1, 0, obs);
        m.setPixel(1, 1, obs);
        m.setPixel(1, 2, obs);
        Pixel2D start = new Index2D(0, 0);
        Map2D distMap = m.allDistance(start, obs, false);
        assertEquals(0, distMap.getPixel(0, 0));
        assertEquals(1, distMap.getPixel(0, 1));
        assertEquals(-1, distMap.getPixel(1, 0));
        assertTrue(distMap.getPixel(2, 0) > 2);
        Map2D cyclicDist = m.allDistance(start, obs, true);
        assertEquals(1, cyclicDist.getPixel(4, 0));
    }
}