class Solution {
    public int maxArea(int[] heights) {
        
        int i=0;
        int j=heights.length-1;
        int amt=0;
        while(i<j){
            int len=Math.min(heights[i],heights[j]);
            int width=j-i;
            amt=Math.max(amt,len*width);
            if(heights[i]<=heights[j]){
                i++;
            }
            else{
                j--;
            }
        }
        return amt;
    }
}
