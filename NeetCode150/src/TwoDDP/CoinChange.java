package TwoDDP;

import java.util.*;

public class CoinChange {

    private static final int INF = 1_000_000_000; // inf sentinel

    public int coinChangeTabulation(int[] coins, int amount) {
        int N = coins.length;

        // Given: Need to form target using min number
        // of given coins.
        // Can use one coin any number of times.
        // Intuition: Since to form a target, we can pick
        // any number of any coin and still have to ensure
        // min number of coins, I'm thinking of using recursion
        // to come up w every possible combination and choose
        // the best outta them -- min number of coins.

        // Representation of my recurrence fn:
        // f(i, T) -> represents the min number of coins
        // from 0th till ith coin to sum up to T amount;

        int[][] dp = new int[N][amount + 1];

        for (int i=0; i < N; i++) {
            for (int t=0; t <= amount; t++) {
                if (t == 0) {
                    dp[i][t] = 0;
                    continue;
                }
                if (i == 0) {
                    if (t % coins[i] == 0) dp[i][t] = t / coins[0];
                    else return dp[i][t] = INF;
                    continue;
                }

                // Take
                int take = INF;
                if (coins[i] <= t) {
                    int res = dp[i][t - coins[i]]; // Can still pick the same coin
                    if (res != INF) take = 1 + res;
                }

                // Not take
                int notTake = dp[i - 1][t];

                dp[i][t] = Math.min(take, notTake);
            }
        }

        return (dp[N - 1][amount] == INF) ? -1 : dp[N - 1][amount];
        // Time: O(N * T)
        // Space: O(N * T)
    }

    public int coinChange(int[] coins, int amount) {
        int N = coins.length;

        // Given: Need to form target using min number
        // of given coins.
        // Can use one coin any number of times.
        // Intuition: Since to form a target, we can pick
        // any number of any coin and still have to ensure
        // min number of coins, I'm thinking of using recursion
        // to come up w every possible combination and choose
        // the best outta them -- min number of coins.

        // Representation of my recurrence fn:
        // f(i, T) -> represents the min number of coins
        // from 0th till ith coin to sum up to T amount.
        int[][] dp = new int[N][amount + 1];
        for (int i=0; i < N; i++) Arrays.fill(dp[i], -1);

        int res = helper(N - 1, coins, amount, dp);
        return (res != INF) ? res : -1;
    }

    private int helper(int i, int[] nums, int amt, int[][] dp) {
        if (amt == 0) return 0;
        if (i == 0 && amt % nums[0] == 0) return amt / nums[0];
        if (i == 0) return INF; // Can't form the required amt

        if (dp[i][amt] != -1) return dp[i][amt];

        int pick = (nums[i] <= amt) ? helper(i, nums, amt - nums[i], dp) : INF;
        pick = (pick == INF) ? pick : (pick + 1);

        int notPick = helper(i - 1, nums, amt, dp);

        return dp[i][amt] = Math.min(pick, notPick);
    }

}