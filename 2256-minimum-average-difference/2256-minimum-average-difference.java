class Solution {
    public int minimumAverageDifference(int[] nums) {
        long prefixSum = 0;
        int prefixCnt = nums.length;
        for(int i=0; i<nums.length; i++){
            prefixSum += nums[i];
        }
        long minAvgDiff = Long.MAX_VALUE;
        long sum = 0;
        int index = 0;
        int ans = 0;
        for(int i=0; i<nums.length; i++){
            sum += nums[i];
            prefixSum -= nums[i];
            index++;
            prefixCnt--;
            long leftAvg = sum / index;
            long rightAvg = 0;
            if(prefixCnt != 0){
                rightAvg = prefixSum / prefixCnt;
            }
            System.out.println(sum+" "+prefixSum);
            long temp = Math.abs(leftAvg - rightAvg);
            if(temp < minAvgDiff){
                minAvgDiff = temp;
                ans = i;
            }
        }
        return ans;
    }
}