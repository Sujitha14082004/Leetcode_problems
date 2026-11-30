class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum = 0;
        int maxsum = 0;
        for(int i=0;i<k;i++){
            sum = sum+nums[i];
        }
        maxsum = sum;
        for(int j=k;j<nums.length;j++){
            sum = sum-nums[j-k];
            sum =sum+nums[j];
            maxsum = Math.max(maxsum,sum);
        }
        return (double) maxsum/k;
    }
}