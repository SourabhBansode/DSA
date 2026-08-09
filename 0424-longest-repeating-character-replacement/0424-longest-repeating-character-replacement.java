class Solution {
    public int characterReplacement(String s, int k) {
        int[] frequency=new int[26];
        int left=0;
        int max=0;
        int maxlength=0;
        for(int right=0;right<s.length();right++){
            frequency[s.charAt(right)-'A']++;

            max=Math.max(max,frequency[s.charAt(right)-'A']);

            while(right-left+1-max>k){
                frequency[s.charAt(left)-'A']--;
                left++;
            }
            maxlength=Math.max(maxlength,right-left+1);
        }
        return maxlength;
    }
}