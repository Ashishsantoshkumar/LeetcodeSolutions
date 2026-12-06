class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n = nums.length;

        for (int i = 0; i < k; i++) {
            int[] ans = nums.clone();

            for (int j = 0; j < n; j++) {
                if (j > 0 && nums[j] > nums[j - 1]) {
                    ans[j]++;
                }
                if (j < n - 1 && nums[j] <= nums[j + 1]) {
                    ans[j]--;
                }
            }
            nums = ans;
        }

        return nums;
    }
}