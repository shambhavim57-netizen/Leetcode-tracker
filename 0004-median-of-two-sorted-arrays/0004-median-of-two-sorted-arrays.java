    class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // Ensure nums1 is the smaller array to minimize search space and avoid out-of-bounds
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int low = 0, high = m;

        while (low <= high) {
            int i = low + (high - low) / 2;
            int j = (m + n + 1) / 2 - i;

            // Use Integer.MIN_VALUE and Integer.MAX_VALUE for out-of-bounds partitions
            int maxLeft1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int minRight1 = (i == m) ? Integer.MAX_VALUE : nums1[i];

            int maxLeft2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int minRight2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

            // Check if the partition is valid
            if (maxLeft1 <= minRight2 && maxLeft2 <= minRight1) {
                // Odd total length
                if ((m + n) % 2 == 1) {
                    return (double) Math.max(maxLeft1, maxLeft2);
                } 
                // Even total length
                else {
                    return (Math.max(maxLeft1, maxLeft2) + Math.min(minRight1, minRight2)) / 2.0;
                }
            } 
            // Too far right in nums1, move left
            else if (maxLeft1 > minRight2) {
                high = i - 1;
            } 
            // Too far left in nums1, move right
            else {
                low = i + 1;
            }
        }

        throw new IllegalArgumentException("Input arrays are not sorted.");
    }
}