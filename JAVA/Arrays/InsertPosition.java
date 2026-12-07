
public class InsertPosition {

    public static void main(String[] args) {

        int nums[] = {1, 3, 5, 6};
        int target = 5;

        int result = searchInsert(nums, target);

        System.out.println("Insert Position: " + result);
    }

    public static int searchInsert(int[] nums, int target) {

        int n = nums.length;

        for (int i = 0; i < n; i++) {

            if (nums[i] >= target) {
                return i;
            }
        }

        return n;
    }
}
