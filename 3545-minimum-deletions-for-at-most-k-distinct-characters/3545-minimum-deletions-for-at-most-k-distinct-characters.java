class Solution {
    public int minDeletion(String s, int k) {

        Map<Character,Integer>ans=new HashMap<>();

        for(char ch:s.toCharArray()){
            ans.put(ch,ans.getOrDefault(ch,0)+1);
        }
        int uniq=ans.size();

        ArrayList<Integer>list=new ArrayList<>(ans.values());

        Collections.sort(list);
        int count=0;
        for(int i=0;i<uniq-k;i++){
             count+=list.get(i);
        }
        return count;
    }
}