package Arrays;

public class JumpGame {
    static void main() {
        int[] nums = {2,3,1,1,4};
//        int[] nums = {1};
        System.out.println(canJump(nums));
    }

    public static boolean canJump(int[] nums) {
        int goal = nums.length - 1;

        for (int i = nums.length - 2; i >= 0; i--) {
            if (i + nums[i] >= goal) {
                goal = i;
            }
        }

        return goal == 0;
    }
}
