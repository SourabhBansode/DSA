import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        List<Integer> result = new ArrayList<>();

        if (p.length() > s.length()) {
            return result;
        }

        int[] countP = new int[26];
        int[] countWindow = new int[26];

       
        for (int i = 0; i < p.length(); i++) {
            countP[p.charAt(i) - 'a']++;
        }

        
        for (int i = 0; i < p.length(); i++) {
            countWindow[s.charAt(i) - 'a']++;
        }

        
        if (Arrays.equals(countP, countWindow)) {
            result.add(0);
        }

        
        for (int right = p.length(); right < s.length(); right++) {

            
            countWindow[s.charAt(right) - 'a']++;

            
            int left = right - p.length();
            countWindow[s.charAt(left) - 'a']--;

            
            if (Arrays.equals(countP, countWindow)) {
                result.add(left + 1);
            }
        }

        return result;
    }
}