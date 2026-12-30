//! https://leetcode.com/problems/kth-distinct-string-in-an-array/
package Array.HashMap;

import java.util.HashMap;

public class KthDistinctString {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();

        for(String s: arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }

        int i = 0;
        String ans = "";
        while(i<arr.length && k>0){
            if(map.get(arr[i])==1) k--;

            if(k==0) ans = arr[i];

            i++;
        }

        return ans;
    }
}
