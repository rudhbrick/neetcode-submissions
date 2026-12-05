class Solution{
    public int lengthOfLongestSubstring(String s){
        HashSet<Character> st=new HashSet<>();
        int left=0,longest=0;
        for(int right=0;right<s.length();right++){
            while(!st.isEmpty()&&st.contains(s.charAt(right))){
                st.remove(s.charAt(left));
                left++;
            }
            st.add(s.charAt(right));
            longest=Math.max(longest,right-left+1);
        }
        return longest;
    }
}