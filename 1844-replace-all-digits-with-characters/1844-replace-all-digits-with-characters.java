class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) >= '0' && s.charAt(i) <= '9'){
                int cur = s.charAt(i) - '0';
                char prev = s.charAt(i - 1);
                char ans = (char)(prev + cur);
                sb.append(ans);
            }
            else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}