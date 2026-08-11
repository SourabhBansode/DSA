import java.util.*;

class Solution {
    public String minWindow(String s, String t) {

        if (t.length() > s.length()) {
            return "";
        }

        HashMap<Character, Integer> need = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();

        // Count characters required by t
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);

            need.put(
                ch,
                need.getOrDefault(ch, 0) + 1
            );
        }

        int left = 0;
        int formed = 0;
        int required = need.size();

        int minLength = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            // Add character to window
            window.put(
                ch,
                window.getOrDefault(ch, 0) + 1
            );

            // Requirement satisfied
            if (need.containsKey(ch)
                    && window.get(ch).equals(need.get(ch))) {

                formed++;
            }

            // Try to shrink
            while (formed == required) {

                // Update minimum
                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    start = left;
                }

                // Remove left character
                char leftChar = s.charAt(left);

                window.put(
                    leftChar,
                    window.get(leftChar) - 1
                );

                // Requirement broken
                if (need.containsKey(leftChar)
                        && window.get(leftChar) < need.get(leftChar)) {

                    formed--;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + minLength);
    }
}