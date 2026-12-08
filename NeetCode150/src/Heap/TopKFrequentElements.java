package Heap;

import java.util.*;

public class TopKFrequentElements {

    public int[] topKFrequent(int[] nums, int k) {
        int N = nums.length;

        // Intuition: Think of maintaining a fixed size min heap.
        // Where the head of the heap is the smallest entity.
        // Get rid of the smallest entity from the head of the
        // queue when it exceed k elements.

        // Hash the elements
        HashMap<Integer, Integer> hash = new HashMap<>();
        for (int i=0; i < N; i++) {
            hash.put(nums[i], hash.getOrDefault(nums[i], 0) + 1);
        } // O(N)

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> a[1] - b[1]);
        for (Map.Entry entry : hash.entrySet()) {
            int[] arr = {(int) entry.getKey(), (int) entry.getValue()};
            pq.offer(arr);
            if (pq.size() > k) pq.poll();
        } // O(N log k)

        int[] res = new int[k];
        for (int i=0; i < k; i++) {
            res[i] = pq.poll()[0];
        } // O(k)

        return res;

        // Time: O(N log k)
        // Space: O(k)
    }

}