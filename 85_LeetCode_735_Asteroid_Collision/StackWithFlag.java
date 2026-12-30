import java.util.Arrays;
import java.util.Stack;

/**
 * LeetCode 735 - Asteroid Collision
 * Approach 1: stack with a shouldPush flag (the direct translation of the rules).
 *
 * Idea: the stack holds the surviving asteroids. A collision can only happen
 * when the top is moving right (positive) and the new one is moving left
 * (negative). Smaller one explodes, equal sizes both explode.
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac StackWithFlag.java
 *   java StackWithFlag
 */
public class StackWithFlag {

    public static int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (int a : asteroids) {
            boolean shouldPush = true;
            while (!stack.isEmpty() && shouldPush && stack.peek() > 0 && a < 0) {
                int top = stack.peek();
                if (Math.abs(top) < Math.abs(a)) {
                    stack.pop();              // top explodes, keep checking
                } else if (Math.abs(top) == Math.abs(a)) {
                    stack.pop();              // both explode
                    shouldPush = false;
                } else {
                    shouldPush = false;       // current explodes
                }
            }
            if (shouldPush) {
                stack.push(a);
            }
        }
        int[] result = new int[stack.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = stack.get(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] inputs = {{5, 10, -5}, {8, -8}, {10, 2, -5}, {-2, -1, 1, 2}, {-2, -2, 1, -2}, {1, 1, -1, -2}};
        for (int[] input : inputs) {
            System.out.println(Arrays.toString(input) + " -> " + Arrays.toString(asteroidCollision(input)));
        }
        // Expected output:
        // [5, 10, -5] -> [5, 10]
        // [8, -8] -> []
        // [10, 2, -5] -> [10]
        // [-2, -1, 1, 2] -> [-2, -1, 1, 2]
        // [-2, -2, 1, -2] -> [-2, -2, -2]
        // [1, 1, -1, -2] -> [-2]
    }
}

