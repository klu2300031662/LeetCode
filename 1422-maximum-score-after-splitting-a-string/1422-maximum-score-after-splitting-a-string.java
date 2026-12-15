class Solution {
    public int maxScore(String s) {
        int n = s.length();
        int maxScore = 0, ones = 0, zeros = 0;
        for(int i=0; i<n; i++){
            if(s.charAt(i) == '1'){
                ones++;
            }
        }
        for(int i=0; i<n-1; i++){
            if(s.charAt(i) == '0'){
                zeros++;
                maxScore = Math.max(maxScore, zeros + ones);
            }
            else{
                if(ones >= 1){
                    ones--;
                }
                maxScore = Math.max(maxScore, zeros + ones);
            }
        }
        return maxScore;
    }
}