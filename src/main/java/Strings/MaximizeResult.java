// https://leetcode.com/problems/remove-digit-from-number-to-maximize-result/
package Strings;

import java.util.ArrayList;

public class MaximizeResult {
    public String removeDigit(String number, char digit) {
        int n = number.length();
        ArrayList<String> list = new ArrayList<>();
        for(int i=0; i<n; i++){
            boolean b = number.charAt(i) == digit;
            String ans = "";
            if(b){
                if(i<n-1) ans = number.substring(0,i) + number.substring(i+1,n);
                else ans = number.substring(0,n-1);
            }
            list.add(ans);
        }

        String str = list.get(0);
        for(int i=1; i<list.size(); i++){
            String temp = list.get(i);
            if(str.compareTo(temp)<0){
                str = temp;
            }
        }

        return str;

    }
}
