class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;

        // First window ka sum nikaalo
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxSum = sum;

        // Window ko aage slide karo: naya element add, purana subtract
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k];
            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        return (double) maxSum / k;
    }
}