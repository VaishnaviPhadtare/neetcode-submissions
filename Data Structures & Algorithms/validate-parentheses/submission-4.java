class Solution {
    public boolean isValid(String s) {
        int n=s.length();
        if(n%2!=0){
            return false;
        }

        Stack<Character> st=new Stack<>();
        HashMap<Character,Character> map=new HashMap<>();

        map.put('(',')');
        map.put('{','}');
        map.put('[',']');

        for(int i=0;i<n;i++){
            if(map.containsKey(s.charAt(i))){
                st.push(s.charAt(i));
            }
            else if(st.isEmpty() && !map.containsKey(s.charAt(i))){
                return false;
            }
            
            else if(!st.isEmpty() && s.charAt(i)!=map.get(st.pop())){
                return false;
            }
        }
        if(st.isEmpty()){
            return true;
        }
        return false;
        
    }
}
