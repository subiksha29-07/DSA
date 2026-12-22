class Solution {
    public int strStr(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(m>n){
            return -1;
        }
        if(m==0){
            return 0;
        }
        int i =0,j=0;
        int f = -1;
        while(i<n && j<m){
            if(s.charAt(i) == t.charAt(j)){
                if(f == -1){
                    f = i;
                }
                i++;
                j++;
            }
            else{
                if(f != -1){
                    i = f + 1;
                    f = -1;

                }
                else{
                    i++;
                }
                j=0;
            }
        }
        return (j == m) ? f : -1;
        
    }
}