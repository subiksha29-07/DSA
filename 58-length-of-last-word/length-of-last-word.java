class Solution {
    public int lengthOfLastWord(String t) {
        String s = t.trim();
        int n = s.length();
        char[] ch = s.toCharArray();
        int count = 0;
        //if(s.length() == 1){
            
        //}
        for(int i = n-1;i >= 0;i--){
            if(ch[i] != ' '){
                count++;
            }
            else{
                break;
            }
        }
        return count;
        
    }
}