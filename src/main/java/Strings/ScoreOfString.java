// https://leetcode.com/problems/score-of-a-string/
package Strings;
public class ScoreOfString {
    public int scoreOfString(String s) {
        int ans = 0;
        for(int i=0; i<s.length()-1; i++){
            //! we can perform arithmetic op on characters , it underhood performs on ascii values and store result ascii in int
            int diff = s.charAt(i) - s.charAt(i+1);
            if(diff<0) diff*=-1;
            ans+=diff;
        }

        return ans;
    }
}
