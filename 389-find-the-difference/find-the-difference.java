class Solution {
    public char findTheDifference(String s, String t) {
        if(s.length() == 0){
            return t.charAt(0);
        }
        char[] ch1 = s.toCharArray();
        Arrays.sort(ch1);
        String ss = new String(ch1);

        char[] ch2 = t.toCharArray();
        Arrays.sort(ch2);
        String st = new String(ch2);

        int i = 0,j=0;
        while(i<s.length()){
            if(ss.charAt(i) != st.charAt(j)){
                return st.charAt(j);
            }
            i++;
            j++;
        }
        return st.charAt(st.length() - 1);

        
        
    }
}