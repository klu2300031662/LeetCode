class Solution {
    public double averageWaitingTime(int[][] customers) {
        int t1 = customers[0][0], t2 = customers[0][1];
        int finishingTime = t1 + t2;
        double waitingTime = t2;
        for(int i=1; i<customers.length; i++){
            finishingTime = Math.max(customers[i][0] + customers[i][1], finishingTime + customers[i][1]);
            waitingTime += finishingTime - customers[i][0];
        }
        double n = customers.length;
        return waitingTime / n;
    }
}