package Strings;

import java.util.Arrays;

// https://leetcode.com/problems/longest-common-prefix/
// TC : O(n) , SC : O(1)
class LongestCommonPrefix{
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String s1 = strs[0];
        String s2 = strs[strs.length-1];
        StringBuilder str = new StringBuilder();
        for(int i = 0 ;i <s1.length() ; i++){
            if(s1.charAt(i)==s2.charAt(i)){
                str.append(s1.charAt(i));
            }else{
                break;
            }
        }
        return str.toString();
    }
}
