import java.util.*;
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }
        int[] count1=new int[26];
        int[] count2=new int[26];
        for(int i=0;i<s1.length();i++){
            count1[s1.charAt(i)-'a']++;
        }

        for(int i=0;i<s1.length();i++){
            count2[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(count1,count2)){
            return true;
        }

            for(int j=s1.length();j<s2.length();j++){

                count2[s2.charAt(j)-'a']++;

                int i=j-s1.length();
                count2[s2.charAt(i)-'a']--;


                if(Arrays.equals(count1,count2)){
                    return true;
                }


            }
        return false;
        
    }
}