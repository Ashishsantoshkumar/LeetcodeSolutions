class Solution {
    public int possibleStringCount(String word) {

        int sum=1;
        // Map<Character,Integer>ans=new HashMap<>();

        StringBuilder sb=new StringBuilder();
        for(char ch:word.toCharArray()){
            if(sb.length()>0 && sb.charAt( sb.length()-1)==ch){
                sum++;
            }

            sb.append(ch);
        }

        

        return sum;
        
    }
}