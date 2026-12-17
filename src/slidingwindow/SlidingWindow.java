package slidingwindow;

import java.util.Stack;

public class SlidingWindow {
    static void main() {
        int [] nums = {1,2,3,4,5,6};
        int length = 3;
//        System.out.println(maxSubArray(nums, length));

//        int[] nums2 = {4, 2, 1, 7, 3, 2};
        int[] nums3 = {12, -1, -7, 8, -15, 30, 16, 28};

        int k = 3;
        System.out.println(minSubArray(nums3, length));

    }

    private static void firstNegative(int[] nums, int k) {
        for (int i = 0; i < nums.length; i++) {

        }
    }
    public static boolean find132pattern(int[] nums) {
        int[] stack = new int[nums.length];
        int top = 0;
        int second = Integer.MIN_VALUE;
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] < second) {
                return true;
            }
            while (top > 0 && nums[i] > stack[top - 1]) {
                second = stack[--top];
            }
            stack[top++] = nums[i];
        }
        return false;

    }
    private static int minSubArray(int[] nums, int length) {
        int sum = 0;
        for (int i = 0; i < length; i++) {
            sum += nums[i];
        }
        int minSum = sum;
        int len = 0;
        for (int i = length; i < nums.length; i++) {
            sum += nums[i];
            sum -= nums[len++];

            minSum = Math.min(sum, minSum);

        }
        return minSum;
    }
    private static int maxSubArray(int[] nums, int length) {
        int sum = 0;
        for (int i = 0; i < length; i++) {
            sum += nums[i];
        }
        int maxSum = sum;

        int len = 0;
        for (int i = length; i < nums.length; i++) {
            sum += nums[i];
            sum -= nums[len++];

            maxSum = Math.max(sum, maxSum);

        }
        return maxSum;
    }
}
