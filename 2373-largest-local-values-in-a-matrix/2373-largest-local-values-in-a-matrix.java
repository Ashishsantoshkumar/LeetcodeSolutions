class Solution {

    public int findMax(int[][] grid,int st,int end){
        int maxNo=-1;
        for(int i=st;i<st+3;i++){
            for(int j=end;j<end+3;j++){
                maxNo=Math.max(maxNo,grid[i][j]);
            }
        }
        return maxNo;
    }
    public int[][] largestLocal(int[][] grid) {
        int n=grid.length;
        
        int [][]maxLo=new int[n-2][n-2];

        for(int i=0;i<n-2;i++){
            for(int j=0;j<n-2;j++){
                maxLo[i][j]=findMax(grid,i,j);
            }

        }
        return maxLo;

        

        
    }
}