class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = s.length();
        int ans = 0;
        Map<Character,Integer> mp = new HashMap<>();
        int left = 0;
        int right = 0;
        while(right<len){
            while(mp.containsKey(s.charAt(right))){
                char left_char=s.charAt(left);
                if(mp.get(left_char)<=1)mp.remove(left_char);
                else mp.put(left_char,mp.get(left_char)-1);
                left++;
            }
            mp.put(s.charAt(right),mp.getOrDefault(s.charAt(right),0)+1);
            ans = Math.max(ans,right-left+1);
            right++;
        }
        return ans;
    }
}