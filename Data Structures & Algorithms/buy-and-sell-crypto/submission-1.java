class Solution {
    public int maxProfit(int[] prices) {
        int buy=prices[0];
        int n=prices.length;
        int profit=0;
        int mprofit=0;
        int i=0;
        int j=i+1;
        while(i<n && j<n && i<j){
            if(prices[i]<=buy){
                buy=prices[i];
            }
            profit=Math.max(profit,prices[j]-buy);
                    
            i++;
            j++;
            }
            return profit;
        }
        
    }

