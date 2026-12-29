class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
//first part if no. of letter isnt equal return false
        int[] counts = new int[26];
        //26 alphabets of english

        
        
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
            counts[t.charAt(i) - 'a']--;
        }
        // Count characters in s and subtract characters in t.
        // If the strings are anagrams, the counts will balance out.

        for (int count : counts) {
            if (count != 0) {
                return false;
            }
            // Any nonzero count means a character appeared a different number of times.
        }

        return true;
    }
}