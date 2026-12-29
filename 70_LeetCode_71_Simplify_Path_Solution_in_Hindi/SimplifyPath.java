/**
 * LeetCode 71 - Simplify Path
 * Combined demo running both approaches on every test case.
 *
 * Concept:
 *   Folder names behave like a stack: ".." pops the previous folder, "." and
 *   empty pieces are ignored, everything else is pushed.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac SimplifyPath.java
 *   java SimplifyPath
 */
import java.util.ArrayDeque;
import java.util.Deque;
public class SimplifyPath {
    /** Approach 1: split by '/' and use a stack. */
    public static String withSplit(String path) {
        String[] parts = path.split("/");
        Deque<String> stack = new ArrayDeque<>();
        for (String part : parts) {
            if (part.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.removeLast();
                }
            } else if (!part.isEmpty() && !part.equals(".")) {
                stack.addLast(part);
            }
        }
        return join(stack);
    }
    /** Approach 2: manual scan (no split) and a stack. */
    public static String withScan(String path) {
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
        return join(stack);
    }
    private static String join(Deque<String> stack) {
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
            String first = withSplit(path);
            String second = withScan(path);
            System.out.println("\"" + path + "\" -> \"" + first + "\""
                    + (first.equals(second) ? "" : "  (MISMATCH: \"" + second + "\")"));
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
