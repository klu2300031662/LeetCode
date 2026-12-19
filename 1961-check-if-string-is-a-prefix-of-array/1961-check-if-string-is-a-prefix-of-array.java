class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<words.length; i++){
            String temp = words[i];
            if(sb.length() < s.length()){
                sb.append(temp);
            }
        }
        if(sb.length() > s.length() || sb.length() < s.length()){
            return false;
        }
        int p1 = 0, p2 = 0;
        while(p1 < sb.length() && p2 < s.length()){
            if(sb.charAt(p1) != s.charAt(p2)){
                return false;
            }
            p1++;
            p2++;
        }
        return true;

    }
}