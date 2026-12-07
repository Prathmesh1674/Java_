import java.util.*;
import java.lang.*;

class oneNinetyEight {
    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) {
            return nums[0];
        }
        int[] dp = new int[n];

        dp[0] = nums[0];
        dp[1] = Math.max(dp[0], nums[1]);

        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }
        return dp[n - 1];

    }

    public static void main(String[] args) {
        oneNinetyEight obj = new oneNinetyEight();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of houses: ");
        int n = sc.nextInt();
        int[] nums = new int[n];
        System.out.println("Enter the amount of money in each house:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.println(obj.rob(nums));
    }
}