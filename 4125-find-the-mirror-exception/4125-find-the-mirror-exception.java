class Solution {

    public int reverse(int x) {
        String sb = new StringBuilder(String.valueOf(x)).reverse().toString();

        int n = Integer.parseInt(sb);
        return n;
    }

    public int findMirrorException(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        for (int u : nums) {
            ans.add(u);

        }
        for (int a : nums) {
            int y = reverse(a);
            if(!ans.contains(y)){
                return a;
            }
        }
        return -1;

    }
}