class Solution {
    public int climbStairs1(int n) {
        if(n<=2) return n;
        int past = 1, prev = 2, curr = 0;
        for(int i=3; i<=n; i++) {
          curr = past + prev;
          past = prev;
          prev = curr;
        }

        return curr;
    }
    public int climbStairs(int n) {
         if(n<=2) return n;

        int[] dp = new int[n+1];
        dp[1] = 1;
        dp[2] = 2;
        for(int i=3; i<=n; i++) {
          dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];
    }
}
