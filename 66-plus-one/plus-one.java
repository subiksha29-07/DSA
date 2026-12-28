import java.math.BigInteger;

class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length, i = 0;
        BigInteger r = BigInteger.ZERO;
        
        while (n-- > 0) {
            r = r.multiply(BigInteger.TEN).add(BigInteger.valueOf(digits[i]));
            i++;
        }
        
        r = r.add(BigInteger.ONE);
        String s = r.toString();
        int[] arr = new int[s.length()];
        
        for (int j = 0; j < s.length(); j++) {
            arr[j] = s.charAt(j) - '0';
        }
        
        return arr;
    }
}
