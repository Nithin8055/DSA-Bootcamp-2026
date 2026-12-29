/**
 * LeetCode 71 - Simplify Path
 * Approach 2: scan the path manually (no split) and keep a stack.
 *
 * Concept:
 *   Same stack logic, but folder names are extracted by walking the string
 *   with an index, skipping runs of '/', instead of calling split.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac ScanWithoutSplit.java
 *   java ScanWithoutSplit
 */
import java.util.ArrayDeque;
import java.util.Deque;
public class ScanWithoutSplit {
    public static String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        int i = 0;
        int n = path.length();
        while (i < n) {
            while (i < n && path.charAt(i) == '/') {
                i++;
            }
            int start = i;
            while (i < n && path.charAt(i) != '/') {
                i++;
            }
            String part = path.substring(start, i);
            if (part.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.removeLast();
                }
            } else if (!part.isEmpty() && !part.equals(".")) {
                stack.addLast(part);
            }
        }
        StringBuilder result = new StringBuilder();
        for (String name : stack) {
            result.append('/').append(name);
        }
        return result.length() == 0 ? "/" : result.toString();
    }
    public static void main(String[] args) {
        String[] cases = {
                "/home/",
                "/home//foo/",
                "/home/user/./Desktop/../Movies/",
                "/../",
                "/.../a/../b/c/../d/./",
                "/a/../../b/../c//.//",
                "/"
        };
        for (String path : cases) {
            System.out.println("\"" + path + "\" -> \"" + simplifyPath(path) + "\"");
        }
        // Expected output:
        // "/home/" -> "/home"
        // "/home//foo/" -> "/home/foo"
        // "/home/user/./Desktop/../Movies/" -> "/home/user/Movies"
        // "/../" -> "/"
        // "/.../a/../b/c/../d/./" -> "/.../b/d"
        // "/a/../../b/../c//.//" -> "/c"
        // "/" -> "/"
    }
}
