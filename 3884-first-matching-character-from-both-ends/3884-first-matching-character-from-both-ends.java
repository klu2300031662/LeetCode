class Solution {
    public int firstMatchingIndex(String s) {
        int p1 = 0, p2 = s.length() - 1;
        while(p1 <= p2){
            if(s.charAt(p1) == s.charAt(p2)){
                return p1;
            }
            p1++;
            p2--;
        }
        return -1;
    }
}