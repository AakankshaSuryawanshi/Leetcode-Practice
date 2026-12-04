import java.util.HashMap;
import java.util.Map;

public class ContinuousSubArray {
    public static void main(String[]args){
        int nums[]={23,2,4,6,7};
        int k=6;
        boolean result=subArray(nums,k);
        System.out.println(result);

    }

    public static boolean subArray(int[] nums,int k){
        Map<Integer,Integer>map=new HashMap<>();
        map.put(0,-1);
        int currentSum=0;

        for(int i=0; i<nums.length; i++){
            currentSum=currentSum+nums[i];

            int remainder=currentSum % k;
            if(map.containsKey(remainder)){
                 int previousSum=map.get(remainder);
            if(i - previousSum >= 2){
                return true;
            }
            else{
                map.put(remainder,i);
            }
            }
            
        }
        return false;
    }
}
