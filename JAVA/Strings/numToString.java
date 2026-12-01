public class numToString {
   
    public static void main(String[]args){
        int nums=100;
        String result=convertToBase7(nums);
        System.out.println(result);
    }

  public static  String convertToBase7(int nums){
           
        if(nums== 0){
            return "0";
        }
        
        int n=Math.abs(nums);
        String ans="";

        while( n > 0){
            int rem=n % 7;
            ans=rem+ans;
            n=n/7;
        }

        if( nums < 0){
            ans="-"+ans;
        }

        return ans;
     }
}
