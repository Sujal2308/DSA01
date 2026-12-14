package Maths;// https://leetcode.com/problems/number-of-1-bits/

class NumberOfBits {
    public int hammingWeight(int n) {
        String s = Integer.toBinaryString(n);
        int count1 = 0;
        for(char c : s.toCharArray()){
            if(c=='1'){
                count1++;
            }
        }
        return count1;
    }
}
