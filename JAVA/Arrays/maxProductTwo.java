
public class maxProductTwo {

    public static int maxProduct(int[] nums) {

        int maxProduct = Integer.MIN_VALUE;
        int currentProduct;

        for (int i = 0; i < nums.length; i++) {

            for (int j = i + 1; j < nums.length; j++) {

                currentProduct = (nums[i] - 1) * (nums[j] - 1);

                maxProduct = Math.max(maxProduct, currentProduct);
            }
        }

        return maxProduct;
    }

    public static void main(String[] args) {

        int[] nums = {3, 4, 5, 2};

        System.out.println(maxProduct(nums));
    }
}
