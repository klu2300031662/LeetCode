class Solution {
    public int minDeletion(String s, int k) {
        int[] cntArray = new int[26];
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            cntArray[ch-'a']++;
        }
        int sum = 0;
        for(int i=0; i<26; i++){
            if(cntArray[i] != 0){
                sum++;
            }
        }
        int needToRemove = 0;
        if(sum > k){
            while(sum > k){
                int minValue = findMinValue(cntArray);
                needToRemove += minValue;
                sum--;
            }
        }
        return needToRemove;
    }
    static int findMinValue(int[] cntArray){
        int idx = 0;
        //System.out.println(Arrays.toString(cntArray));
        int minValue = Integer.MAX_VALUE;
        for(int i=0; i<cntArray.length; i++){
            if(cntArray[i] != 0){
                if(cntArray[i] < minValue){
                    minValue = cntArray[i];
                    idx = i;
                }
            }
        }
        cntArray[idx] = 0;
        if(minValue == Integer.MAX_VALUE){
            return 0;
        }
        return minValue;
    }
}