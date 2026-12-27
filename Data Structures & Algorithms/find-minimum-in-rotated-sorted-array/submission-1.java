class Solution {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length - 1;

        while (l < r) {
            // अगर मौजूदा range sorted है, तो पहला element ही minimum है।
            if (nums[l] <= nums[r]) {
                return nums[l];
            }

            int mid = l + (r - l) / 2;

            if (nums[l] <= nums[mid]) {
                // Drop mid के बाद है, इसलिए mid को छोड़ सकते हैं।
                l = mid + 1;
            } else {
                // mid खुद minimum हो सकता है, इसलिए उसे range में रखें।
                r = mid;
            }
        }

        return nums[l];
    }
}