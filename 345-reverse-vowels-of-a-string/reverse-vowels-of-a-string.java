class Solution {
    public String reverseVowels(String s) {
        char[] ch = s.toCharArray();
        int l =0;
        int r = ch.length - 1;
        while(l<r){
            if((ch[l] == 'A' || ch[l] == 'E' || ch[l] == 'I' || ch[l] == 'O' ||ch[l] == 'U' || ch[l] == 'a' || ch[l] == 'e' || ch[l] == 'i' ||ch[l] == 'o' || ch[l] == 'u') && (ch[r] == 'A' ||ch[r] == 'E' ||ch[r] == 'I' ||ch[r] == 'O' ||ch[r] == 'U' ||ch[r] == 'a' ||ch[r] == 'e' ||ch[r] == 'i' || ch[r] == 'o' ||ch[r] == 'u')){
                char c = ch[l];
                ch[l] = ch[r];
                ch[r] = c;
                l++;
                r--;
            }
            else if((ch[l] == 'A' || ch[l] == 'E' || ch[l] == 'I' || ch[l] == 'O' ||ch[l] == 'U' || ch[l] == 'a' || ch[l] == 'e' || ch[l] == 'i' ||ch[l] == 'o' || ch[l] == 'u') && (ch[r] != 'A' ||ch[r] != 'E' ||ch[r] != 'I' ||ch[r] != 'O' ||ch[r] != 'U' ||ch[r] != 'a' ||ch[r] != 'e' ||ch[r] != 'i' || ch[r] != 'o' ||ch[r] != 'u')){
                r--;
            }
            else if((ch[l] != 'A' || ch[l] != 'E' || ch[l] != 'I' || ch[l] != 'O' ||ch[l] != 'U' || ch[l] != 'a' || ch[l] != 'e' || ch[l] != 'i' ||ch[l] != 'o' || ch[l] != 'u') && (ch[r] == 'A' ||ch[r] == 'E' ||ch[r] == 'I' ||ch[r] == 'O' ||ch[r] == 'U' ||ch[r] == 'a' ||ch[r] == 'e' ||ch[r] == 'i' || ch[r] == 'o' ||ch[r] == 'u')){
                l++;
            }
            else{
                l++;
                r--;
            }
        }
        String t = new String(ch);
        return t;

        
    }
}