import java.util.Arrays;
import java.util.Stack;

/**
 * LeetCode 735 - Asteroid Collision
 * Combined demo: runs both approaches on every test case and checks that
 * they agree.
 *
 * Approaches:
 *   1. Stack with a shouldPush flag   - Time O(n), Space O(n)
 *   2. Array + pointer as the stack   - Time O(n), Space O(n)
 *
 * Run:
 *   javac AsteroidCollision.java
 *   java AsteroidCollision
 */
public class AsteroidCollision {

    public static int[] stackWithFlag(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        for (int a : asteroids) {
            boolean shouldPush = true;
            while (!stack.isEmpty() && shouldPush && stack.peek() > 0 && a < 0) {
                int top = stack.peek();
                if (Math.abs(top) < Math.abs(a)) {
                    stack.pop();
                } else if (Math.abs(top) == Math.abs(a)) {
                    stack.pop();
                    shouldPush = false;
                } else {
                    shouldPush = false;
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

    public static int[] arrayStack(int[] asteroids) {
        int[] stack = new int[asteroids.length];
        int top = -1;
        for (int a : asteroids) {
            boolean alive = true;
            while (alive && a < 0 && top >= 0 && stack[top] > 0) {
                if (stack[top] < -a) {
                    top--;
                } else {
                    if (stack[top] == -a) {
                        top--;
                    }
                    alive = false;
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
            int[] first = stackWithFlag(input);
            int[] second = arrayStack(input);
            System.out.println(Arrays.toString(input) + " -> " + Arrays.toString(first)
                    + " (approaches agree: " + Arrays.equals(first, second) + ")");
        }
        // Expected output:
        // [5, 10, -5] -> [5, 10] (approaches agree: true)
        // [8, -8] -> [] (approaches agree: true)
        // [10, 2, -5] -> [10] (approaches agree: true)
        // [-2, -1, 1, 2] -> [-2, -1, 1, 2] (approaches agree: true)
        // [-2, -2, 1, -2] -> [-2, -2, -2] (approaches agree: true)
        // [1, 1, -1, -2] -> [-2] (approaches agree: true)
    }
}

