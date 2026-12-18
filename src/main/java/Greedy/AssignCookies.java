package Greedy;

// https://leetcode.com/problems/assign-cookies/

import java.util.Arrays;
public class AssignCookies {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);

        int p1 =0;
        int p2 =0;
        int cnt = 0;
        while(p1<s.length && p2<g.length){

            if(s[p1]>=g[p2]){
                cnt++;
                p2++;
            }
            p1++;
        }

        return cnt;
    }
}
