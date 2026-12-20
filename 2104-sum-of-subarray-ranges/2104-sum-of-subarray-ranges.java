class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        int n = nums.length;
        for(int i=0; i<n; i++){
            for(int j=i; j<n; j++){
                int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
                for(int k=i; k<=j; k++){
                    max = Math.max(nums[k], max);
                    min = Math.min(nums[k], min);
                }
                sum += max - min;
            }
        }
        return sum;
    }

}