public class Fibonacci {
     public static void main(String[]args){
        int num=4;
        int result=fibonnaciNumber(num);
        System.out.println(result);
     }

     public static int fibonnaciNumber(int num){
        int first=0;
        int second=1;

        for(int i=0; i<num; i++){
            int next=first+second;

            first=second;
            second=next;
        }

        return first;
     }
}
