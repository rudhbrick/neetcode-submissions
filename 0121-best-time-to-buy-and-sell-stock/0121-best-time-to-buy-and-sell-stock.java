class Solution{
    public int maxProfit(int[] prices){
        int curr=Integer.MAX_VALUE,profit=0;
        for(int p:prices){
            curr=Math.min(curr,p);
            profit=Math.max(profit,p-curr);
        }
        return profit;
    }
}