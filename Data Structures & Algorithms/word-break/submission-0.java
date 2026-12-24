class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        HashSet<String> set = new HashSet<>();
        int maxLen = 0;
        int n = wordDict.size();
        for(int i = 0; i < n; i++){
            set.add(wordDict.get(i));
            maxLen = Math.max(maxLen, wordDict.get(i).length());
        }
        boolean dp[] = new boolean[s.length()+1];
        dp[0]=true;
        for(int i = 1; i <= s.length(); i++){
            for(int j = i-1; j >= Math.max(0, i-maxLen ); j--){
                if(dp[j] && set.contains(s.substring(j,i))){
                    dp[i]= true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
}
