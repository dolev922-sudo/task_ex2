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
        Pixel2D p = new Index2D (2,3);
        assertEquals(3, m.getPixel(2, 3));
        Pixel2D outOfBounds = new Index2D(12, 10);
        assertEquals(-1, m.getPixel(outOfBounds));
    }
}