package Intervals;

import java.util.*;

public class MeetingRooms {

    static boolean canAttend(int[][] arr) {
        // code here

        int N = arr.length; // meetings

        // Intuition: We're just to check for any overlappig
        // meetings, if there's one, then one can't attend all
        // meetings.
        // Invariant: currStartTime >= prevEndTime

        // First off, we're to sort the intervals by start times
        // in order to process them in a chronological manner.
//        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));

        // Now in a nutshell, we just need to find any overlaps
        // If there's even one overlap, one can't attend 'em all.
        for (int i = 1; i < N; i++) {
            int currStartTime = arr[i][0];
            int prevEndTime = arr[i - 1][1];
            if (currStartTime >= prevEndTime) continue;
            else return false;
        }

        return true;

        // Time: O(N)
    }

}