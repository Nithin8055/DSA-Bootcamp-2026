import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 1496 - Path Crossing
 *
 * Concept: Simulate the walk from (0, 0), storing every visited coordinate
 * (as the string "x,y") in a HashSet. Return true as soon as a coordinate
 * is visited a second time.
 *
 * Complexity: Time O(n), Space O(n) (n = path length).
 *
 * Run:
 *   javac PathCrossing.java
 *   java PathCrossing
 */
public class PathCrossing {

    public static boolean isPathCrossing(String path) {
        Set<String> visited = new HashSet<>();
        int x = 0;
        int y = 0;
        visited.add(x + "," + y); // starting point counts as visited

        for (char c : path.toCharArray()) {
            if (c == 'N') {
                y++;
            } else if (c == 'S') {
                y--;
            } else if (c == 'E') {
                x++;
            } else { // 'W'
                x--;
            }
            String coordinate = x + "," + y;
            if (visited.contains(coordinate)) {
                return true;
            }
            visited.add(coordinate);
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(isPathCrossing("NES"));       // false
        System.out.println(isPathCrossing("NESWW"));     // true
        System.out.println(isPathCrossing("NS"));        // true
        System.out.println(isPathCrossing("NESWNW"));    // true
        System.out.println(isPathCrossing(""));          // false
    }
}

