//! https://leetcode.com/problems/lemonade-change/

package Greedy;
public class LemonadeChange {
    public boolean lemonadeChange(int[] bills) {
        // Arrays.sort(bills);

        int c5 = 0;
        int c10 = 0;
        int c20 = 0;
        for(int i : bills){
            if(i==5){
                c5++;
                continue;
            }
            if(i==10){
                if(c5<1) return false;
                c5--;
                c10++;
                continue;
            }
            if(i==20){
                if(c5>0 && c10>0){
                    c20++;
                    c5--;
                    c10--;
                }
                else if(c5>=3){
                    c5-=3;
                    c20++;
                }
                else{
                    return false;
                }
            }
        }

        return true;
    }
}
