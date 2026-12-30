import java.util.Arrays;

/**
 * LeetCode 735 - Asteroid Collision
 * Approach 2 (bonus): array + pointer as the stack, `alive` flag, and the
 * result is a copy of the stack contents (no conversion loop needed).
 *
 * Complexity: Time O(n), Space O(n)
 *
 * Run:
 *   javac ArrayStackSurvivors.java
 *   java ArrayStackSurvivors
 */
public class ArrayStackSurvivors {

    public static int[] asteroidCollision(int[] asteroids) {
        int[] stack = new int[asteroids.length];
        int top = -1; // index of the top; -1 means empty
        for (int a : asteroids) {
            boolean alive = true;
            while (alive && a < 0 && top >= 0 && stack[top] > 0) {
                if (stack[top] < -a) {
                    top--;                    // top explodes, current continues
                } else {
                    if (stack[top] == -a) {
                        top--;                // both explode
                    }
                    alive = false;            // current explodes
                }
            }
            if (alive) {
                stack[++top] = a;
            }
        }
        return Arrays.copyOf(stack, top + 1);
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

