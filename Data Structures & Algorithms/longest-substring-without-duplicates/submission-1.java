class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int i=0;
        int j=i+1;
        int len=0;
        if(!s.isEmpty()){
            len=1;
            set.add(s.charAt(0));
        }
        while(i<j && j<s.length()){
            if(!set.add(s.charAt(j))){

                while(s.charAt(i)!=s.charAt(j) && i<j){
                    set.remove(s.charAt(i));
                    i++;
                }
                i++;
                
            }
           
            j++;
            len=Math.max(len,j-i);
        }

        return len;
    }
}
