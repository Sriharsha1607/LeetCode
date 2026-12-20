class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;
        for(int i=0;i<n;i++){
            int mn = Integer.MAX_VALUE;
            int mx = Integer.MIN_VALUE;
            for(int j=i;j<n;j++){
                mn = Math.min(mn, nums[j]);
                mx = Math.max(mx, nums[j]);
                ans += (long)mx-mn;
            }
        }
        return ans;
    }
}