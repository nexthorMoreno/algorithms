package org.tpsnexus.algorithm.miscellaneous;

import java.time.chrono.IsoEra;
import java.util.Arrays;

public class LongestIncreasingSubsequence {

    public static void main(String[] args) {
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("LIS Length: " + lengthOfLIS(nums)); // Output: 4
    }

    public static int lengthOfLIS(int[] nums) {
        int arrayLength = nums.length;
        int[] dynamic = new int[arrayLength];
        int maxLen = 1;


        if (nums == null || nums.length == 0) {
            return 0;
        }

        Arrays.stream(nums).forEach(System.out::println);

        Arrays.fill(dynamic, 1);

        for (int i = 1; i < arrayLength; i++) {
            for (int j = 0; j < i; j++) {
                System.out.println("Checking " + nums[j] + " " + nums[i]);
                if (nums[j] < nums[i]) {
                    dynamic[i] = Math.max(dynamic[i], dynamic[j] + 1);
                    System.out.println(dynamic[i]);
                }
            }
        }

        for (int len : dynamic) {
            maxLen = Math.max(maxLen, len);
        }

        return maxLen;
    }
}


