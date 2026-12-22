// https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
package Greedy;

import java.util.Arrays;

public class MinDeletions {
    public int minDeletion(String s, int k) {
        int[] arr = new int[26];

        for(char c : s.toCharArray()){
            arr[c-'a']++;
        }

        Arrays.sort(arr);
        int cnt = 0;
        for(int i = arr.length-1; i>=0; i--){
            if(k<=0){
                cnt+=arr[i];
            }
            if(arr[i]!=0){
                k--;
            }
        }

        return cnt;
    }
}
