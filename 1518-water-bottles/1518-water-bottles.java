class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int tot = numBottles;
        while(numBottles >= numExchange)
        {
               int q = numBottles / numExchange;
               int r = numBottles % numExchange;
               numBottles = q + r;
               tot = tot + q;
               
        }
        return tot;
        
    }
}