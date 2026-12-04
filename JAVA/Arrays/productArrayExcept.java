import java.util.Arrays;

public class productArrayExcept {
    public static void main(String[]args){
        int nums[]={1,2,3,4};
        int[] answer=productArrayExcludeExcept(nums);
        System.out.println(Arrays.toString(answer));
        

    }

    public static int[] productArrayExcludeExcept(int[] nums){
        int n=nums.length;
        int left[]=new int[n];
        int leftProduct=1;
        for(int i=0;i<n;i++){
            left[i]=leftProduct;
            leftProduct=leftProduct * nums[i];
        }

        int right[]=new int[n];
        int rightProduct=1;

        for(int i=n-1; i>=0; i--){
            right[i]=rightProduct;
            rightProduct=rightProduct * nums[i];
        }

        int[] ans=new int[n];

        for(int i=0;i<n; i++){
            ans[i]=left[i] * right[i];
        }

        return ans;
    }
}
