class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer>ans=new HashMap<>();

        for(int n:bulbs){
            ans.put(n,ans.getOrDefault(n,0)+1);
        }
        List<Integer>num=new ArrayList<>();

        for(int m:ans.keySet()){
            int freq=ans.get(m);

            if(freq%2!=0){
                num.add(m);
            }
        }

        Collections.sort(num);
        return num;
        
    }
}