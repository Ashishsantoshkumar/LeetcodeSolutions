class Solution {
    public int lastStoneWeight(int[] stones) {
        List<Integer>ans=new ArrayList<>();
        for(int n:stones){
            ans.add(n);
        }
        while(ans.size()>1){
            Collections.sort(ans);
            Collections.reverse(ans);

            int x=ans.get(0);
            int y=ans.get(1);

            ans.remove(0);
            ans.remove(0);
            if(x!=y){
                ans.add(Math.abs(x-y));
            }
        }

        return ans.size()==0?0:ans.get(0);
        

        
    }
}