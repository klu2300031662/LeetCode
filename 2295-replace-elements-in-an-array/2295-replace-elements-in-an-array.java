class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> hmNums = new HashMap<>();
        for(int i=0; i<n; i++){
            hmNums.put(nums[i], i);
        }
        HashMap<Integer, Integer> hmRows = new HashMap<>();
        for(int i=0; i<n; i++){
            hmRows.put(i, nums[i]);
        }
        for(int i=0; i<operations.length; i++){
            int oldKey = operations[i][0], newKey = operations[i][1];
            if(hmNums.containsKey(oldKey)){
                Integer row = hmNums.get(oldKey);
                hmNums.remove(oldKey);
                hmRows.remove(row);
                hmNums.put(newKey, row);
                hmRows.put(row, newKey);
            }
        }
        System.out.println(hmRows);
        for(int i=0; i<n; i++){
            nums[i] = hmRows.get(i);
        }
        return nums;
    }
}