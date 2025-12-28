package assignments.Ex2;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.lang.reflect.Field;
import javax.swing.*;

/**
 * This class represents a Graphical User Interface (GUI) for the Map2D project.
 * It provides a visual window using the {@code StdDraw} library, allowing users to
 * interact with a 2D map through mouse and keyboard inputs.
 */
public class Ex2_GUI {

    private static Pixel2D lastClicked = null;
    private static String currentMode = "None (Draw)";

    private static final int C_EMPTY = 0;
    private static final int C_WALL  = 1;
    private static final int C_START = 2;
    private static final int C_PATH  = 3;
    private static final int C_FILL  = 4;
    private static final int C_DIST  = 5;

    public static void main(String[] a) {
        String mapFile = "map.txt";
        Map2D map = loadMap(mapFile);

        if (map == null) {
            map = new Map(50, 50, C_EMPTY);
        }

        StdDraw.setCanvasSize(800, 800);
        StdDraw.enableDoubleBuffering();

        initMenu(map);

        while(true) {
            drawMap(map);
            handleInput(map);
            StdDraw.pause(50);
        }
    }

    /**
     * Initializes the custom "Tools" menu in the StdDraw window using Java Reflection.
     * This method accesses the private JFrame field within the StdDraw class
     * to retrieve its JMenuBar. It then appends a new "Tools" menu containing
     * interactive options such as drawing shapes, running pathfinding algorithms,
     * and managing file I/O.
     * @param map The current Map2D instance provided for context, though
     * the menu primarily updates currentMode.
     */
    private static void initMenu(Map2D map) {
        try {
            Field field = StdDraw.class.getDeclaredField("frame");
            field.setAccessible(true);
            JFrame frame = (JFrame) field.get(null);

            JMenuBar menuBar = frame.getJMenuBar();
            JMenu toolsMenu = new JMenu("Tools");

            addMenuItem(toolsMenu, "Draw Wall", "Set color to black");
            addMenuItem(toolsMenu, "Erase", "Set color to white");
            toolsMenu.addSeparator();
            addMenuItem(toolsMenu, "Fill", "Click to start flood fill");
            addMenuItem(toolsMenu, "Circle", "Click to draw circle (radius 4)");
            addMenuItem(toolsMenu, "Rectangle", "Click two corners");
            addMenuItem(toolsMenu, "Line", "Click two points");
            toolsMenu.addSeparator();
            addMenuItem(toolsMenu, "Shortest Path", "Click start then end");
            addMenuItem(toolsMenu, "Distance Map", "Click source to show distances");
            toolsMenu.addSeparator();
            addMenuItem(toolsMenu, "Save Map", "Save to map.txt");
            addMenuItem(toolsMenu, "Clear Map", "Reset map to white");

            menuBar.add(toolsMenu);
            menuBar.revalidate();

        } catch (Exception e) {
            System.err.println("Menu initialization failed: " + e.getMessage());
        }
    }
    /**
     * Creates and adds a JMenuItem to a specified menu, configuring its behavior and visual cues.
     * This helper method streamlines the creation of interactive menu options.
     * @param menu    the {@code JMenu} component to which the new item will be appended.
     * @param title   the text label displayed on the menu item, also used to define the {@code currentMode}.
     * @param tooltip a short description of the tool's purpose shown upon hovering.
     */
    private static void addMenuItem(JMenu menu, String title, String tooltip) {
        JMenuItem item = new JMenuItem(title);
        item.setToolTipText(tooltip);
        item.addActionListener(e -> {
            currentMode = title;
            lastClicked = null;
            System.out.println("Mode: " + currentMode);
        });
        menu.add(item);
    }

    /**
     * Renders the visual representation of the map to the graphical window.
     * @param map the Map2D object containing the pixel data to be rendered.
     */
    public static void drawMap(Map2D map) {
        StdDraw.clear(Color.WHITE);

        int w = map.getWidth();
        int h = map.getHeight();


        StdDraw.setXscale(0, w);
        StdDraw.setYscale(0, h);

        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                int v = map.getPixel(x, y);
                if (v != C_EMPTY) {
                    StdDraw.setPenColor(getColor(v));

                    StdDraw.filledSquare(x + 0.5, y + 0.5, 0.5);
                }
            }
        }


        StdDraw.setPenColor(Color.LIGHT_GRAY);
        StdDraw.setPenRadius(0.001);
        for (int i = 0; i <= w; i++) StdDraw.line(i, 0, i, h);
        for (int i = 0; i <= h; i++) StdDraw.line(0, i, w, i);

        if (lastClicked != null) {
            StdDraw.setPenColor(Color.BLUE);
            StdDraw.circle(lastClicked.getX() + 0.5, lastClicked.getY() + 0.5, 0.3);
        }

        StdDraw.setPenColor(Color.BLACK);
        StdDraw.textLeft(0.5, h - 0.5, "Mode: " + currentMode);
        StdDraw.show();



        StdDraw.setPenColor(Color.LIGHT_GRAY);
        StdDraw.setPenRadius(0.001);
        for (int i = 0; i <= w; i++) StdDraw.line(i, 0, i, h);
        for (int i = 0; i <= h; i++) StdDraw.line(0, i, w, i);


        if (lastClicked != null) {
            StdDraw.setPenColor(Color.BLUE);
            StdDraw.circle(lastClicked.getX() + 0.5, lastClicked.getY() + 0.5, 0.3);
        }


        StdDraw.setPenColor(Color.BLACK);
        StdDraw.textLeft(0.5, h - 0.5, "Mode: " + currentMode);

        StdDraw.show(); //
    }

    /**
     * Processes user input via the mouse and executes map operations based on the active tool mode.
     * This method is called repeatedly within the main loop. It captures the current mouse coordinates
     * and converts them into Pixel2D coordinates. If the mouse is pressed and the coordinates
     * are within the map boundaries, it performs an action based on the global currentMode:
     * @param map the Map2D instance to be modified based on user interaction.
     */
    private static void handleInput(Map2D map) {
        if (StdDraw.isMousePressed()) { //
            int x = (int) StdDraw.mouseX();
            int y = (int) StdDraw.mouseY();
            Pixel2D curr = new Index2D(x, y); //

            if (!map.isInside(curr)) return; //

            switch (currentMode) {
                case "Draw Wall":
                    map.setPixel(curr, C_WALL); //
                    break;
                case "Erase":
                    map.setPixel(curr, C_EMPTY);
                    break;
                case "Fill":
                    map.fill(curr, C_FILL, false); //
                    StdDraw.pause(200);
                    break;
                case "Circle":
                    map.drawCircle(curr, 4.0, C_FILL); //
                    StdDraw.pause(200);
                    break;
                case "Rectangle":
                    if (lastClicked == null) {
                        lastClicked = curr;
                        StdDraw.pause(200);
                    } else {
                        map.drawRect(lastClicked, curr, C_FILL); //
                        lastClicked = null;
                        StdDraw.pause(200);
                    }
                    break;
                case "Line":
                    if (lastClicked == null) {
                        lastClicked = curr;
                        StdDraw.pause(200);
                    } else {
                        map.drawLine(lastClicked, curr, C_FILL); //
                        lastClicked = null;
                        StdDraw.pause(200);
                    }
                    break;
                case "Shortest Path":
                    if (lastClicked == null) {
                        lastClicked = curr;
                        map.setPixel(lastClicked, C_START);
                        StdDraw.pause(200);
                    } else {
                        Pixel2D[] path = map.shortestPath(lastClicked, curr, C_WALL, false); //
                        if (path != null) {
                            for (Pixel2D p : path) map.setPixel(p, C_PATH);
                        }
                        lastClicked = null;
                        StdDraw.pause(200);
                    }
                    break;
                case "Distance Map":
                    Map2D dMap = map.allDistance(curr, C_WALL, false); //
                    visualizeDistances(map, dMap);
                    StdDraw.pause(200);
                    break;
                case "Clear Map":
                    map.init(map.getWidth(), map.getHeight(), C_EMPTY); //
                    break;
                case "Save Map":
                    saveMap(map, "map.txt");
                    StdDraw.pause(200);
                    break;
            }
        }
    }
    /**
     * Synchronizes the visual representation of the main map with the results of a distance calculation.
     * This method iterates through every coordinate of the provided distance map (dMap).
     * For every pixel that was successfully reached during the distance calculation (indicated by
     * a value other than -1), the corresponding pixel on the primary map is updated
     * to the C_DIST color.
     * This is primarily used to provide immediate visual feedback to the user after selecting
     * the "Distance Map" tool, highlighting all reachable areas from the source.
     * @param map  the primary Map2D instance used for display in the GUI.
     * @param dMap the Map2D result returned by the allDistance algorithm
     */
    private static void visualizeDistances(Map2D map, Map2D dMap) {
        for (int x = 0; x < map.getWidth(); x++) {
            for (int y = 0; y < map.getHeight(); y++) {
                if (dMap.getPixel(x, y) != -1) {
                    map.setPixel(x, y, C_DIST);
                }
            }
        }
    }

    private static Color getColor(int v) {
        switch(v) {
            case C_EMPTY: return Color.WHITE;
            case C_WALL:  return Color.BLACK;
            case C_START: return Color.BLUE;
            case C_PATH:  return Color.YELLOW;
            case C_FILL:  return Color.RED;
            case C_DIST:  return new Color(144, 238, 144);
            default:      return Color.GRAY;
        }
    }
    /**
     * Loads a Map2D object from a formatted text file.
     * This method reads a file where each line represents a row in the map and values
     * are separated by commas (CSV format).
     * If the file cannot be read or is empty, the method returns null.
     * @param fileName the path to the text file containing the map data.
     * @return a Map2D object populated with the data from the file, or null if an error occurs.
     */
    public static Map2D loadMap(String fileName) {
        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) lines.add(line);
        } catch (IOException e) { return null; }

        if (lines.isEmpty()) return null;
        int h = lines.size();
        int w = lines.get(0).split(",").length;
        Map2D ans = new Map(w, h, 0); //
        for (int y = 0; y < h; y++) {
            String[] vals = lines.get(y).split(",");
            for (int x = 0; x < w; x++) {
                ans.setPixel(x, y, Integer.parseInt(vals[x].trim()));
            }
        }
        return ans;
    }
    /**
     * Exports the current state of a Map2D object to a text file in CSV format.
     * This method iterates through the map's grid row by row (Y-axis) and column by column (X-axis).
     * It constructs a comma-separated string for each row and writes it as a new line in the
     * specified file. The resulting file is compatible with the loadMap method.
     * to ensure the file stream is closed automatically.
     * @param map The Map2D instance containing the data to be saved.
     * @param fileName The destination path and name of the file (e.g., "map.txt").
     */
    public static void saveMap(Map2D map, String fileName) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (int y = 0; y < map.getHeight(); y++) {
                StringBuilder sb = new StringBuilder();
                for (int x = 0; x < map.getWidth(); x++) {
                    sb.append(map.getPixel(x, y)).append(x == map.getWidth() - 1 ? "" : ",");
                }
                pw.println(sb.toString());
            }
            System.out.println("Saved to " + fileName);
        } catch (IOException e) { e.printStackTrace(); }
    }
}