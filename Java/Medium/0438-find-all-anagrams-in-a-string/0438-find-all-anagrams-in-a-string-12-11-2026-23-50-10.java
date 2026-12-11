class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int left = 0;
        int winsize = p.length();
        for (int i = 0; i <= s.length() - winsize; i++) {
            String sub = s.substring(i, i + winsize);
            if (isAnagram(sub, p)) {
                ans.add(i);
            }
        }
        return ans;
    }
    boolean isAnagram(String s, String p){
        int[] freq = new int[26];
        for(int i = 0;i<s.length();i++){
            freq[s.charAt(i) - 'a']++;
            freq[p.charAt(i)-'a']--;
        }
        for(int i = 0;i<26;i++){
            if(freq[i] != 0)return false;
        }
        return true;
    }
}