class Solution {
    public int minStartValue(int[] nums) {
        int n = nums.length;
        // int preSum[] new int[n];
        // preSum[0] = nums[0];
        // for(int i=1; i<n; i++){
        //     preSum[i] = preSum[i-1] + nums[i];
        // }
        return function(1, nums, n);
    }
    static int function(int num, int[] nums, int n){
        int cnt = 0;
        int sum = num;
        for(int i=0; i<n; i++){
            sum += nums[i];
            if(sum >= 1){
                cnt++;
            }
        }
        if(cnt == n){
            return num;
        }
        return function(num+1, nums, n);
    }
    
}