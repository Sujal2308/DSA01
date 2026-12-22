//! https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/
package Array.SlidingWindow;

import java.util.Arrays;

public class MinDifference {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int res = Integer.MAX_VALUE;

        int low = 0;
        int high = k;

        res = Math.min(res, nums[high-1]-nums[low]);

        while(high<nums.length){
            low++;
            res = Math.min(res,nums[high]-nums[low]);
            high++;
        }

        return res;
    }
}
