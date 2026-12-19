class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        Set<List<Integer>> set=new HashSet<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(int i=0;i<n;i++){


            for(int j=i+1;j<n;j++){
                int check=0-(nums[i]+nums[j]);
                int count=1;
                if(check==nums[i]){
                    count++;
                }
                if(check==nums[j]){
                    count++;
                }
                ArrayList<Integer> list=new ArrayList<>();
                if(map.getOrDefault(check, 0)>=count){
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(check);
                    Collections.sort(list);
                    set.add(list);
                }
                
            }
        }

      return new ArrayList<>(set);
        
    }
}
