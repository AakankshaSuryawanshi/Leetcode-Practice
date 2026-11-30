
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] hash = new int[256];

        int maxLength = 0;
        int right = 0;
        int left = 0;

        while (right < s.length()) {

            if (hash[s.charAt(right)] == 0) {
                hash[s.charAt(right)]++;

                maxLength = Math.max(maxLength, right - left + 1);
                right++;
            }
            else {
                hash[s.charAt(left)] = 0;
                left++;
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        Solution obj = new Solution();

        String s = "abcabcbb";

        System.out.println(obj.lengthOfLongestSubstring(s));
    }
}
