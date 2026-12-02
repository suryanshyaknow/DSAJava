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

        StringBuilder res = new StringBuilder();
        Stack<String> st = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (ch != ']') st.push(Character.toString(ch));
            else {
                StringBuilder sb = new StringBuilder();
                while (!st.isEmpty() && !st.peek().equals("[")) {
                    sb.append(st.pop());
                } // O(K) pop + insert back decoded where k -> final decoded string length
                sb.reverse();

                // Pop the open bracket
                st.pop();

                // Now fetch the digits
                int num = 0;
                int place = 1;
                while (!st.isEmpty() && Character.isDigit(st.peek().charAt(0))) {
                    int digit = Integer.parseInt(st.pop());
                    num += digit * place;
                    place *= 10;
                } // O(N) across every iteration

                // Repeat the string and push into stack
                String decoded = sb.toString();
                StringBuilder repeated = new StringBuilder();
                for (int i=0; i < num; i++) {
                    repeated.append(decoded);
                } // O(K)
                st.push(repeated.toString());
            }
        } // O(N)

        while (!st.isEmpty()) {
            res.append(st.pop());
        }
        res.reverse(); // O(K)

        return res.toString();

        // Time: O(N + K)
        // Space: O(N + K)
    }

}