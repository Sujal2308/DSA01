package Greedy;
public class JumpGame {
    public static void main(String[] args){
        int[] arr = {2,3,1,1,4};

        for(int i=0; i<arr.length-1; i++){
           boolean b =  jump(i,1,arr);
           if(b){
               System.out.println(b);
           }
        }

    }

    public  static boolean jump(int i, int step, int[] arr){

        if(step==0 && step!=arr.length) return false;
        if(step==arr.length-1) return true;
        if(step>arr.length) return false;

        int jumps = arr[i];
        return jump(i+step, jumps, arr);
    }
}
