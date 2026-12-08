class Solution {
    public String decryptMessage(String s) {
        StringBuilder ans=new StringBuilder();
        String[]letter=s.split(" ");
        for(int i=0;i<letter.length;i++){
            String word=letter[i];
            int ind=word.indexOf('#');
            String words=word.substring(0,ind);
            int change=Integer.parseInt(word.substring(ind+1));
            change=change%26;
            for(int j=0;j<words.length();j++){
                char ch=words.charAt(j);
                char changed=(char)('a'+ (ch-'a'-change+26)%26);
                ans.append(changed);
            }
            if(i<letter.length-1){
                ans.append(" ");
            }
        }
        return ans.toString();
    }
}