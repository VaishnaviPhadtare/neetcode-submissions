class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String,List<String>> map=new HashMap<>();
        List<List<String>> ans=new ArrayList<>();
        for(int i=0;i<strs.length;i++)
        {
            String newstr=sort(strs[i]);
            if(map.containsKey(newstr)){
                    List<String>list=map.get(newstr);
                    list.add(strs[i]);

            }
            else{
                map.put(newstr, new ArrayList<>(List.of(strs[i])));            
            }
        }
        for(Map.Entry<String,List<String>> entry:map.entrySet()){
            ans.add(entry.getValue());
        }
        return ans;
    }

    public String sort(String s){
        char[] chars=s.toCharArray();
        Arrays.sort(chars);
        String sorted=new String(chars);
        return sorted;
    }
}
