class Solution {
    public int climbStairs(int n) {
        int n0 = 1;
        int n1 = 1,n2 = 0;
        if(n == 1 || n == 0){
            return 1;
        }
        for(int i = 2;i<=n;i++){
            n2 = n0 + n1;
            n0 = n1;
            n1 = n2;
        }
        return n2;
        
    }
}