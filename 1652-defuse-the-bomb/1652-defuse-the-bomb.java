class Solution {
    public int[] decrypt(int[] code, int k) {
        int n = code.length;
        int[] ans = new int[n];
        for(int i=0; i<n; i++){
            int sum = 0;
            if(k > 0){
                int temp = k;
                int j = i + 1;
                while(temp > 0 && j < n){
                    sum += code[j];
                    temp--;
                    j++;
                }
                j = 0;
                while(temp > 0 && j < n){
                    sum += code[j];
                    temp--;
                    j++;
                }
            }
            else if(k < 0){
                int temp = Math.abs(k);
                int j = i - 1;
                while(temp > 0 && j >= 0){
                    sum += code[j];
                    temp--;
                    j--;
                }
                j = n - 1;
                while(temp > 0 && j >= 0){
                    System.out.println(temp+" "+j);
                    sum += code[j];
                    temp--;
                    j--;
                }
            }
            ans[i] = sum;
        }
        return ans;
    }

}