
public class removeElement {

    public static void main(String[] args) {

        int nums[] = {3, 2, 2, 3};

        int val = 3;

        int result = removeElement(nums, val);

        System.out.println("Number of remaining elements: " + result);

        System.out.println("Updated Array:");

        for (int i = 0; i < result; i++) {
            System.out.print(nums[i] + " ");
        }
    }

    public static int removeElement(int nums[], int val) {

        int j = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != val) {

                nums[j] = nums[i];

                j++;
            }
        }

        return j;
    }
}
