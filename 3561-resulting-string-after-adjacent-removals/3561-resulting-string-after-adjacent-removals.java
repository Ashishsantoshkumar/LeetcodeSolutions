class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(sb.length()>0){
                int x=sb.charAt(sb.length()-1)-'a';
                int y=ch-'a';
                if(Math.abs(x-y)==1 || Math.abs(x-y)==25){
                    sb.deleteCharAt(sb.length()-1);
                }else{
                    sb.append(ch);
                }
            }
            else{
                sb.append(ch);
            }
        }
        return sb.toString();
        
    }
}