class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int[] sfreq = new int[26];
        int[] pfreq = new int[26];
        for(int i = 0;i< p.length();i++){
            pfreq[p.charAt(i) - 'a']++;
        }
        int left = 0;
        int winsize = p.length();
        for(int i = 0 ; i< s.length() ;i++){
            sfreq[s.charAt(i) - 'a']++;
            if(i - left + 1 > winsize){
                sfreq[s.charAt(left) -'a']--;
                left++;
            }
            if(i - left + 1 == winsize && Arrays.equals(pfreq,sfreq)){
                ans.add(left);
            }
        }
        return ans;
    }
}