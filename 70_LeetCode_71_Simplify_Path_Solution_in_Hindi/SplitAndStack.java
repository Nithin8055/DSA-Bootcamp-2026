/**
 * LeetCode 71 - Simplify Path
 * Approach 1: split by '/' and keep a stack of folder names.
 *
 * Concept:
 *   Split the path on '/', then read each piece. ".." pops the last folder
 *   (only if the stack is not empty), "" and "." are ignored, and anything
 *   else is pushed. Joining the stack with '/' gives the canonical path.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac SplitAndStack.java
 *   java SplitAndStack
 */
import java.util.ArrayDeque;
import java.util.Deque;
public class SplitAndStack {
    public static String simplifyPath(String path) {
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
