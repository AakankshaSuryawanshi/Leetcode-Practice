
public class nondecreasingArray {

    public static void main(String[] args) {

        int nums[] = {-1, 4, 2, 3};

        boolean result = checkPossibility(nums);

        System.out.println(result);
    }

    public static boolean checkPossibility(int nums[]) {

        int n = nums.length;
        int count = 0;

        for (int i = 0; i < n - 1; i++) {

            if (nums[i] > nums[i + 1]) {

                count++;

                if (count > 1) {
                    return false;
                }

                if (i == 0 || nums[i - 1] <= nums[i + 1]) {

                    nums[i] = nums[i + 1];

                } else {

                    nums[i + 1] = nums[i];
                }
            }
        }

        return true;
    }
}
