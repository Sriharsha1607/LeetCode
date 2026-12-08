class Solution {
    public long countSubarrays(int[] nums, long k) {
        if(k <= 1) return 0;
        long cnt = 0;
        int i = 0;
        long sum = 0;
        for(int j=0;j<nums.length;j++){
            sum += nums[j];
            while(sum*(j-i+1) >= k){
                sum -= nums[i];
                i++;
            }
            cnt += j-i+1;
        }
        return cnt;
    }
}