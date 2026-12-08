
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDifference = Long.MAX_VALUE;
        int answer = 0;

        // Check every index
        for (int i = 0; i < n; i++) {

            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = (totalSum - prefixSum) / (n - i - 1);
            }

            long difference = Math.abs(leftAvg - rightAvg);

            if (difference < minDifference) {
                minDifference = difference;
                answer = i;
            }
        }

        return answer;
    }
}
