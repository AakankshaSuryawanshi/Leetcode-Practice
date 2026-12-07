
public class Sqrt {

    public static void main(String[] args) {

        int x = 8;

        int result = mySqrt(x);

        System.out.println("Square Root: " + result);
    }

    public static int mySqrt(int x) {

        int low = 0;
        int high = x;
        int ans = 0;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            long square = (long) mid * mid;

            if (square > x) {
                high = mid - 1;
            } 
            else {
                ans = mid;
                low = mid + 1;
            }
        }

        return ans;
    }
}
