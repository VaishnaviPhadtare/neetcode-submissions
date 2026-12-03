class Solution {

    private boolean isAlphanumeric(char ch) {
        return (ch >= 'a' && ch <= 'z')
            || (ch >= 'A' && ch <= 'Z')
            || (ch >= '0' && ch <= '9');
    }
    public boolean isPalindrome(String s) {
        
        int n=s.length();
        // for(int i=0;i<s.length()/2;i++){
        //     if(s.charAt(i)!=s.charAt(n-1)){
        //         return false;
        //     }
        // }
        // return true;
        int i=0;
        int j=s.length()-1;

        while(i<j){
           while( i<j && !isAlphanumeric(s.charAt(i))){
                i++;
            }
            while(i<j  && !isAlphanumeric(s.charAt(j))){
                j--;
            }
            if(Character.toLowerCase(s.charAt(i))!=Character.toLowerCase(s.charAt(j))){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}
