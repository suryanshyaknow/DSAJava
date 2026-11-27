package OneDDP;

import java.util.*;

public class LongestIncreasingSubsequence {

    public int lengthOfLIS(int[] nums) {
        int N = nums.length;

        // Intuition: To form a longest strictly increasing subsequence
        // at every idx I've got two choices, either I can pick it if
        // it fits in my subsequence or I can directly skip it.
        // And by doing so Ive to form a longest increasing subsequence.
        //
        // f(i, prevIdx) -> Represents the longest increasing subsequence if I
        // start off from idx 0 till idx i, where the prev ele picked
        // was from prevIdx idx.

        return helper(0, -1, nums); // -1 means there's no restriction of prev ele

        // Time: O(2^N)
        // Space: O(N)
    }

    private int helper(int i, int prevIdx, int[] nums) {
        int N = nums.length;
        if (i == N) return 0; // No ele to pick

        int pick = 0;
        // Cna only pick if current ele is greate than the prev
        // or prev ele idx is -1
        if (prevIdx == -1 || nums[i] > nums[prevIdx])
            pick += 1 + helper(i + 1, i, nums);

        int notPick = helper(i + 1, prevIdx, nums);

        return Math.max(pick, notPick);
    }

    public int lengthOfLISMemo(int[] nums) {
        int N = nums.length;

        // Intuition: To form a longest strictly increasing subsequence
        // at every idx I've got two choices, either I can pick it if
        // it fits in my subsequence or I can directly skip it.
        // And by doing so Ive to form a longest increasing subsequence.
        //
        // f(i, prevIdx) -> Represents the longest increasing subsequence if I
        // start off from idx 0 till idx i, where the prev ele picked
        // was from prevIdx idx.

        // Caching the subproblems
        // note that since -1 is to be accounted for so we gotta offset
        // second prevIdx param
        int[][] dp = new int[N][N + 1];
        for (int i=0; i < N; i++) Arrays.fill(dp[i], -1);

        return helperMemo(0, -1, nums, dp); // -1 means there's no restiction of prev ele

    }

    private int helperMemo(int i, int prevIdx, int[] nums, int[][] dp) {
        int N = nums.length;
        if (i == N) return 0; // No ele to pick

        if (dp[i][prevIdx + 1] != -1) return dp[i][prevIdx + 1];

        int pick = 0;
        // Cna only pick if current ele is greater than the prev
        // or prev ele idx is -1
        if (prevIdx == -1 || nums[i] > nums[prevIdx])
            pick += 1 + helperMemo(i + 1, i, nums, dp);

        int notPick = helperMemo(i + 1, prevIdx, nums, dp);

        return dp[i][prevIdx + 1] = Math.max(pick, notPick);
    }

    public int lengthOfLISTabulation(int[] nums) {
        int N = nums.length;

        // Intuition: To form a longest strictly increasing subsequence
        // at every idx I've got two choices, either I can pick it if
        // it fits in my subsequence or I can directly skip it.
        // And by doing so Ive to form a longest increasing subsequence.
        //
        // f(i, prevIdx) -> Represents the longest increasing subsequence if I
        // start off from idx 0 till idx i, where the prev ele picked
        // was from prevIdx idx.

        // Caching the subproblems
        // note that since -1 is to be accounted for so we gotta offset
        // second prevIdx param
        int[][] dp = new int[N + 1][N + 1];

        for (int i = N - 1; i >= 0; i--) {
            for (int j = 0; j <= N; j++) {
                if (i == N) {
                    dp[i][j] = 0;
                    continue;
                }

                int pick = 0;
                if (j - 1 == -1 || nums[i] > nums[j - 1]) {
                    pick = 1 + dp[i + 1][i + 1];
                }
                int notPick = dp[i + 1][j];

                dp[i][j] = Math.max(pick, notPick);
            }
        }
        return dp[0][0]; // -1 means there's no restiction of prev ele
    }

}