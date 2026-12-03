
public class runningSum {

    public static void main(String[] args) {

        int nums[] = {1, 2, 3, 4, 5};

        Solution obj = new Solution();

        int result[] = obj.runningSum(nums);

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}

class Solution {

    public int[] runningSum(int[] nums) {

        int prefixSumwithZero[] = new int[nums.length + 1];

        prefixSumwithZero[0] = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSumwithZero[i + 1] =
                    prefixSumwithZero[i] + nums[i];
        }

        int result[] = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            result[i] = prefixSumwithZero[i + 1];
        }

        return result;
    }
}
