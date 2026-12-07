class Solution {
    public int fib1(int n) {
        if(n<=1) return n;
        int past = 0, prev = 1, curr = 0;

        for(int i=2; i<=n; i++) {
          curr = past + prev;
          past = prev;
          prev = curr;
        }

        return curr; // o(n), o(1)
    }

     public int fib(int n) {
        if(n<=1) return n;

        int[] dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;
        for(int i=2; i<=n; i++) {
          dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n]; // o(2n), o(n)
    }
}
