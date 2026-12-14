class Solution {
    public int getMaximumGenerated(int n) {
        if(n==0) return 0;
        int[] ans=new int[n+1];
        ans[0]=0;
        ans[1]=1;
        int maxNo=-1;
        for(int i=1;i<n;i++){
            if(2*i<=n){
                ans[2*i]=ans[i];
            }
            if(2*i+1<=n){
                ans[2*i+1]=ans[i]+ans[i+1];
            }
        } 

        for(int m:ans){
            maxNo=Math.max(maxNo,m);
        }
        return maxNo;
        
    }
}