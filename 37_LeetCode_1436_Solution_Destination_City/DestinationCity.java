import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * LeetCode 1436 - Destination City
 *
 * Concept: The destination city is the one that never appears as a path's
 * starting city. Put every starting city in a HashSet, then return the
 * ending city that is not in the set.
 *
 * Complexity: Time O(n) (n = number of paths), Space O(n).
 *
 * Run:
 *   javac DestinationCity.java
 *   java DestinationCity
 */
public class DestinationCity {

    public static String destCity(List<List<String>> paths) {
        Set<String> starts = new HashSet<>();
        for (List<String> path : paths) {
            starts.add(path.get(0));
        }
        for (List<String> path : paths) {
            if (!starts.contains(path.get(1))) {
                return path.get(1);
            }
        }
        return ""; // unreachable for valid input
    }

    public static void main(String[] args) {
        List<List<String>> p1 = Arrays.asList(
                Arrays.asList("London", "New York"),
                Arrays.asList("New York", "Lima"),
                Arrays.asList("Lima", "Sao Paulo"));
        System.out.println(destCity(p1)); // Sao Paulo

        List<List<String>> p2 = Arrays.asList(
                Arrays.asList("B", "C"),
                Arrays.asList("D", "B"),
                Arrays.asList("C", "A"));
        System.out.println(destCity(p2)); // A

        List<List<String>> p3 = Arrays.asList(
                Arrays.asList("A", "Z"));
        System.out.println(destCity(p3)); // Z
    }
}

