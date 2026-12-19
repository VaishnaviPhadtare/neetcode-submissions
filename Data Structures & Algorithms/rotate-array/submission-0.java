class Solution {
    public void rotate(int[] nums, int k) {
        int n=nums.length;
        while(k>0){
            k--;
            
            int store=nums[n-1];
            int i=n-1;
            while(i>0){
                nums[i]=nums[i-1];
                i--;
            }
            nums[i]=store;
        }
        
    }
}