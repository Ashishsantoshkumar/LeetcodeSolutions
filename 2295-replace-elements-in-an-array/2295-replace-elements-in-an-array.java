class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       Map<Integer,Integer>ans=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        ans.put(nums[i],i);
       }

       for(int i=0;i<operations.length;i++){
        int x=operations[i][0];
        int y=operations[i][1];

        int index=ans.get(x);
        nums[index]=y;
        ans.put(y,index);
       }
       return nums;

        
    }
}