class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int count = 0;
        for (List<String> a : items) {
            if (a.size() == 3) {
                if(ruleKey.equals("color") && a.get(1).equals(ruleValue)){
                    count++;
                }
               else  if(ruleKey.equals("type") && a.get(0).equals(ruleValue)){
                    count++;
                }
                else  if(ruleKey.equals("name") && a.get(2).equals(ruleValue)){
                    count++;
                }
                
            }

        }
        return count;

    }
}