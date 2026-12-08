package Stack;

import java.util.*;

public class DecodeString {

    public String decodeString(String s) {
        int N = s.length();

        // Intuition:
        // Brackets give us an idea of employing a stack
        // to keep track of open brackets and do something
        // the moment we encounter a closing one.
        //
        // We're gonna keep adding the chars to the stack
        // till we encounter an closing bracket. Then we're
        // gonna retirve the digit to repeat the chars that
        // may time, multiply, and append back to the stack.

        Deque<Character> st = new ArrayDeque<>();

        // Iterate over the string
        for (char ch : s.toCharArray()) {
//            char ch = s.charAt(i);
            // Keep pushing to the st till a closing bracket is found
            if (ch != ']') {
                st.offerLast(ch);
            } else {
                // Closing bracket is found
                // Keep popping and form a substring to decode
                StringBuilder decoded = new StringBuilder();
                while (!st.isEmpty() && st.peekLast() != '[') {
                    decoded.append(st.pollLast());
                } // O(K) pop + insert back decoded where k -> final decoded string length
                decoded.reverse(); // Cuz we're popping from the st

                st.pollLast(); // pop the open bracket

                // Now form the digit to decode the string
                StringBuilder numStr = new StringBuilder();
                while (!st.isEmpty() && Character.isDigit(st.peekLast())) {
                    numStr.append(st.pollLast());
                }
                int num = Integer.parseInt(numStr.reverse().toString());
                // Repeat the substring to decode
                StringBuilder sb = new StringBuilder();
                for (int j=0; j < num; j++) sb.append(decoded); // O(N) across every iteration

                // Push the decoded string back to the stack
                for (int k=0; k < sb.length(); k++) st.offerLast(sb.charAt(k)); // O(K)
            }
        }

        // Now form the whole decoded string from st
        StringBuilder res = new StringBuilder();
        while (!st.isEmpty()) res.append(st.pollFirst());

        return res.toString();

        // Time: O(N + K)
        // Space: O(N + K)
    }

}