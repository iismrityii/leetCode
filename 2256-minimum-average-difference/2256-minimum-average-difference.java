class Solution {
    public int minimumAverageDifference(int[] nums) {
        long prefix[] = new long[nums.length];
        prefix[0] = nums[0]; 
        for(int i = 1; i < nums.length; i++) {
            prefix[i] = nums[i] + prefix[i - 1];
        }

        long min = Integer.MAX_VALUE;
        int idx = 0;
        for(int i = 0; i < prefix.length - 1; i++) {
            long leftSum = prefix[i];
            long rightSum = prefix[prefix.length - 1] - prefix[i];
            long val = Math.abs(
                (leftSum/(i + 1)) - (rightSum/(prefix.length - (i + 1)))
            );
            if(val < min) {
                min = val;
                idx = i;
            }

        }

        long leftSum = prefix[prefix.length - 1];
        long rightSum = 0;
        long val = Math.abs(
                (leftSum/(prefix.length))
            );
            if(val < min) {
                min = val;
                idx = prefix.length - 1;
            }
        
        return idx;
    }
}