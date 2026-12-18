// https://leetcode.com/problems/merge-strings-alternately/
package Strings;
public class MergeStrings {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder s = new StringBuilder();

        int p = 0;

        while(p<word1.length() && p<word2.length()){
            s.append(word1.charAt(p));
            s.append(word2.charAt(p));
            p++;
        }

        while(p<word1.length()){
            s.append(word1.charAt(p));
            p++;
        }

        while(p<word2.length()){
            s.append(word2.charAt(p));
            p++;
        }

        return s.toString();
    }
}
