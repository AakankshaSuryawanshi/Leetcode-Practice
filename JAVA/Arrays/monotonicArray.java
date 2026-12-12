
public class monotonicArray {

    public static void main(String[] args) {

        int nums[] = {9, 7, 5, 3, 1};

        boolean result = isMonotonic(nums);

        System.out.println(result);
    }

    public static boolean isMonotonic(int nums[]) {

        int n = nums.length;

        boolean increasing = true;
        boolean decreasing = true;

        for (int i = 0; i < n - 1; i++) {

           
            if (nums[i] > nums[i + 1]) {
                increasing = false;
            }

            
            if (nums[i] < nums[i + 1]) {
                decreasing = false;
            }
        }

        return increasing || decreasing;
    }
}
