// https://leetcode.com/problems/second-largest-digit-in-a-string/description/
package Strings.TwoPointer;
public class FindSecondLargest {
    public int secondHighest(String s) {
        int l = -1;
        int sl = -1;

        for(char c : s.toCharArray()){
            if(c>='0' && c<='9'){
                if(c>l){
                    sl = l;
                    l = c;
                }

                if(c<l && c>sl) sl = c;
            }
        }
        return sl==-1?-1:sl-'0';
    }
}
