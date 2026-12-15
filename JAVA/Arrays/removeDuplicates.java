
public class removeDuplicates {

    public static void main(String[] args) {

        int nums[] = {1, 1, 2, 2, 3, 4, 4};

        int result = removeDuplicates(nums);

        System.out.println("Number of unique elements: " + result);

        System.out.println("Updated Array:");

        for (int i = 0; i < result; i++) {
            System.out.print(nums[i] + " ");
        }
    }

    public static int removeDuplicates(int nums[]) {

        int j = 0;

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] != nums[j]) {

                j++;

                nums[j] = nums[i];
            }
        }

        return j + 1;
    }
}
