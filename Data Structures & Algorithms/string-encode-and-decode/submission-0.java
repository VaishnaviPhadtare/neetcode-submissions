class Solution {

    public String encode(List<String> strs) {

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<strs.size();i++){
            sb.append(strs.get(i).length());
            sb.append("#");
            sb.append(strs.get(i));

        }

        return sb.toString();

    }

    public List<String> decode(String str) {

        int i=0;
        int j=0;
        List<String> list=new ArrayList<>();
        while(j<str.length()){
            while(str.charAt(j)!='#'){
                j++;
            }
            
            String len=str.substring(i,j);
            int n=Integer.parseInt(len);
            j++;
            String word=str.substring(j,j+n);
            list.add(word);
            j=j+n;
            i=j;

        }

        return list;

    }
}
