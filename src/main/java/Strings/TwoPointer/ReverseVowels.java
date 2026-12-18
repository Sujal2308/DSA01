// https://leetcode.com/problems/reverse-vowels-of-a-string/
package Strings.TwoPointer;
public class ReverseVowels {
    public static void main(String[] args){

    }
    public String reverseVowels(String s) {

        char[] ch = s.toCharArray();
        //StringBuilder res = new StringBuilder();
        int p1 = 0;
        int p2 = ch.length-1;

        while(p1<p2){
            char ch1 = Character.toLowerCase(ch[p1]);
            char ch2 = Character.toLowerCase(ch[p2]);
            boolean b1= (ch1=='a' || ch1=='e' || ch1=='i' || ch1=='o' || ch1=='u');
            boolean b2 = (ch2=='a' || ch2=='e' || ch2=='i' || ch2=='o' || ch2=='u');
            if(b1 && b2){
                char temp = ch[p1];
                ch[p1] = ch[p2];
                ch[p2] = temp;
                p1++;
                p2--;
            }
            if(!b1){
                p1++;
            }
            if(!b2){
                p2--;
            }
        }

        return new String(ch);

    }
}
