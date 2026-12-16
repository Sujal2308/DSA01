package Recursion;
public class GenerateParenthesis {
    public static void main(String[] args){
        generate(3,"",0,0);
    }

    public static void generate(int n , String s, int openCnt, int closeCnt){
        if(s.length()==2*n){

                System.out.println(s);

            return;
        }

        if(openCnt<n){
            generate(n,s+"(",openCnt+1,closeCnt);
        }

        if(closeCnt<openCnt){
            generate(n,s+")",openCnt, closeCnt+1);
        }
    }

}
