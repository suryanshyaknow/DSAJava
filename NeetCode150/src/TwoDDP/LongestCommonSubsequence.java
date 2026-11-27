package TwoDDP;

import java.util.*;

public class LongestCommonSubsequence {

    public int longestCommonSubsequence(String text1, String text2) {

        // Intuition: The idea is to compare the characters from
        // both strings simultaneously via pick and not pick mech.
        // Upon match we can reduce both the substrings and proceed
        // w the rest of the remaining chars of both.
        // And if there's no match, then we can pick one char from
        // either string and skip the other's char. PLUS vice-versa.
        //
        // f(i, j): Represents the longest common subsequence of
        // s1 and s2 from their ith and jth character till the end
        // respectively.

        int N = text1.length();
        int M = text2.length();
        int[][] dp = new int[N][M];
        for (int i=0; i < N; i++) Arrays.fill(dp[i], -1);

        return helper(0, 0, text1, text2, dp);

        // Time: O(2^N * 2^M)
        // Space: O(N + M)
    }

    private int helper(int i, int j, String s1, String s2, int[][] dp) {
        int N = s1.length();
        int M = s2.length();
        if (i == N || j == M)
            return 0;

        if (dp[i][j] != -1) return dp[i][j];

        // If curr chars of both strings match
        if (s1.charAt(i) == s2.charAt(j))
            return 1 + helper(i + 1, j + 1, s1, s2, dp);

        // Curr chars DO NOT match
        int pickS1 = helper(i, j + 1, s1, s2, dp);
        int pickS2 = helper(i + 1, j, s1, s2, dp);

        return dp[i][j] = Math.max(pickS1, pickS2);
    }

    public int longestCommonSubsequenceTabulation(String text1, String text2) {

        // Intuition: The idea is to compare the characters from
        // both strings simultaneously via pick and not pick mech.
        // Upon match we can reduce both the substrings and proceed
        // w the rest of the remaining chars of both.
        // And if there's no match, then we can pick one char from
        // either string and skip the other's char. PLUS vice-versa.
        //
        // f(i, j): Represents the longest common subsequence of
        // s1 and s2 from their ith and jth charcter till the end
        // respectively.

        int N = text1.length();
        int M = text2.length();
        int[][] dp = new int[N + 1][M + 1];
        // for (int i=0; i < N; i++) Arrays.fill(dp[i], -1);

        for (int i=N; i >= 0; i--) {
            for (int j=M; j >= 0; j--) {
                if (i == N || j == M) {
                    dp[i][j] = 0;
                    continue;
                }

                if (text1.charAt(i) == text2.charAt(j)) {
                    dp[i][j] = 1 + dp[i + 1][j + 1];
                    continue;
                }

                int pickS1 = dp[i][j + 1];
                int pickS2 = dp[i + 1][j];
                dp[i][j] = Math.max(pickS1, pickS2);
            }
        }

        return dp[0][0];
    }

}