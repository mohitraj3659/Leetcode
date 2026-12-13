class Solution {
    public String replaceDigits(String s) {
        StringBuilder s1=new StringBuilder();
        char prev=' ';
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(i%2==1){
                int digit=(ch-'0');
                s1.append((char)(prev+digit));
            }
            else{
                s1.append(ch);
                prev=ch;
            }
        }
        return s1.toString();
    }
}