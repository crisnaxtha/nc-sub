class Solution {
    public int lengthOfLongestSubstring(String s) {
        int res = 0;

        Set<Character> charSet = new HashSet<>();

        int l = 0, r = 0;
        while(r < s.length()) {
            while(charSet.contains(s.charAt(r))) {
                charSet.remove(s.charAt(l));
                l++;
            }
            charSet.add(s.charAt(r));
            
            r++;

            res = Math.max(res, charSet.size());
        } 
        return res;
    }
}