import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayMax(nums) - sumSubarrayMin(nums);
    }

    // Calculates sum of maximums of all subarrays
    private long sumSubarrayMax(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];  // Distance to Previous Greater Element (strict)
        int[] right = new int[n]; // Distance to Next Greater or Equal Element
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }

        stack.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }

        long totalMax = 0;
        for (int i = 0; i < n; i++) {
            totalMax += (long) nums[i] * left[i] * right[i];
        }
        return totalMax;
    }

    // Calculates sum of minimums of all subarrays
    private long sumSubarrayMin(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];  // Distance to Previous Smaller Element (strict)
        int[] right = new int[n]; // Distance to Next Smaller or Equal Element
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] > nums[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }

        stack.clear();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && nums[stack.peek()] >= nums[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n - i : stack.peek() - i;
            stack.push(i);
        }

        long totalMin = 0;
        for (int i = 0; i < n; i++) {
            totalMin += (long) nums[i] * left[i] * right[i];
        }
        return totalMin;
    }
}