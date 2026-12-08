class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        for (int n : nums) {
            total += n;
        }
        long prefix = 0;
        int result=0;
        long avg = Long.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            prefix += nums[i];
            long suffix = total - prefix;
            long prefixAvg=prefix/(i+1);
            long suffixAvg=(i==nums.length-1)?0:suffix/(nums.length-i-1);
            long ans = Math.abs(prefixAvg - suffixAvg);
            if(ans<avg){
                avg=ans;
                result=i;
            }
        }
        return result;

    }
}