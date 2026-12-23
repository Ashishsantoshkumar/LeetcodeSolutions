class Solution {
    public List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {

        Map<Integer, Integer> ans = new HashMap<>();
        for (int n : nums1) {
            ans.put(n, ans.getOrDefault(n, 0) + 1);
        }


        Map<Integer, Integer> ans1 = new HashMap<>();
        for (int n : nums2) {
            ans1.put(n, ans1.getOrDefault(n, 0) + 1);
        }

        Set<Integer> num = new HashSet<>();

        for (int i = 0; i < nums3.length; i++) {
            if (ans.containsKey(nums3[i]) || ans1.containsKey(nums3[i])){
                num.add(nums3[i]);
            }
        }

        for(int m:ans.keySet()){
            if(ans1.containsKey(m)){
                num.add(m);
            }
        }
        

        return new ArrayList<>(num);
    }
}