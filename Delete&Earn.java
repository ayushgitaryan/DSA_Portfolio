class Solution {
    public int deleteAndEarn(int[] nums) {
        int n = nums.length;
        int max = nums[0];

        for(int i : nums) {
            max = Math.max( i , max);
        }

        int [] house = new int[max + 1];
        for(int i=0;i<n;i++){
            house[nums[i]] +=nums[i];        // to store total points
        }

        int [] dp = new int[max+1];
        dp[0] = house[0];
        if(max>=1) {
            dp[1] = Math.max(house[0] , house[1]);
        }

        for(int i=2;i<=max;i++){
            int pick = dp[i-2] + house[i];
            int skip = dp[i-1];
            dp[i] = Math.max(pick , skip);
        }
        return dp[max];
    }
}
