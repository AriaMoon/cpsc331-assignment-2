import java.util.ArrayList;

/*
 * Implementation rules:
 * 1. Do NOT modify method signatures.
 * 2. Do NOT print anything inside these methods.
 * 3. Stack solutions must use only MyStack<T> (plus ArrayList/Arrays where noted).
 * 4. Queue solutions must use only MyQueue<T> (plus ArrayList/Arrays where noted).
 * 5. Do NOT use any other java.util data structures.
 */
public class Algorithms {

    /*
     * =========================================================================
     * Question 1: Next Greater Element
     * =========================================================================
     *
     * Given a non-null integer array arr of length n, return an integer array
     * result of the same length where result[i] is the first element to the
     * RIGHT of arr[i] that is strictly greater than arr[i].
     * If no such element exists to the right, result[i] = -1.
     *
     * Example:
     *   arr    = [2, 1, 5, 3, 6]
     *   result = [5, 5, 6, 6, -1]
     *
     * Edge cases:
     *   - null input  -> throw IllegalArgumentException("Input cannot be null")
     *   - empty array -> return new int[0]
     */

    /** Solve Next Greater Element using MyStack<Integer>. */
    public static int[] nextGreaterStack(int[] arr) {
        // TODO: Implement using MyStack<Integer>.
        return new int[0];
    }

    /** Solve Next Greater Element using MyQueue<Integer>. */
    public static int[] nextGreaterQueue(int[] arr) {
        // TODO: Implement using MyQueue<Integer> and ArrayList.
        return new int[0];
    }


    /*
     * =========================================================================
     * Question 2: Trapping Rain Water
     * =========================================================================
     *
     * Given a non-null array of non-negative integers 'height' where height[i]
     * is the elevation at position i, compute the total units of water trapped
     * between the bars after rain.
     *
     * Examples:
     *   height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]  ->  6
     *   height = [4, 2, 0, 3, 2, 5]                      ->  9
     *
     * Edge cases:
     *   - null input     -> throw IllegalArgumentException("Input cannot be null")
     *   - length < 3     -> return 0  (no valley can form)
     */

    /** Solve Trapping Rain Water using MyStack<Integer>. */
    public static int trapWaterStack(int[] height) {
        // TODO: Implement using MyStack<Integer>.
        return 0;
    }

    /** Solve Trapping Rain Water using MyQueue<Integer> and ArrayList. */
    public static int trapWaterQueue(int[] height) {
        // TODO: Implement using MyQueue<Integer> and ArrayList.
        return 0;
    }
}
