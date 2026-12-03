
public class pivotIndex {

    public static void main(String[] args) {

        int nums[] = {1, 7, 3, 6, 5, 6};

        Solution obj = new Solution();

        int result = obj.pivotIndex(nums);

        System.out.println("Pivot Index: " + result);
    }
}

class Solution {

    public int pivotIndex(int[] nums) {

        int totalSum = 0;

        // Step 1: Calculate total sum
        for (int i = 0; i < nums.length; i++) {
            totalSum = totalSum + nums[i];
        }

        int leftSum = 0;

        // Step 2: Find pivot index
        for (int i = 0; i < nums.length; i++) {

            int rightSum = totalSum - nums[i] - leftSum;

            if (leftSum == rightSum) {
                return i;
            }

            leftSum = leftSum + nums[i];
        }

        return -1;
    }
}
