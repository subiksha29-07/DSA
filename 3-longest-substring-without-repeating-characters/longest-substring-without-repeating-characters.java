class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n =s.length();
        char[] ch = s.toCharArray();
        int l =0;
        int max = 0;
        HashSet<Character> h = new HashSet<>();
        for(int r =0;r<n;r++){
            if(!h.contains(ch[r])){
                h.add(ch[r]);
            }
            else{
                while(ch[l]!=ch[r]  && l<n){
                    h.remove(ch[l]);
                    l++;
                }
                h.remove(ch[l]);
                l++;
                h.add(ch[r]);
            }
            max= Math.max(max,h.size());

        }
        return max;
        
    }
}