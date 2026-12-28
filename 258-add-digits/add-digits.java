class Solution {
    public int count(int num){
        int c = 0;

        while(num > 0){
            int d = num % 10;
            c++;
            num = num/10;
        }
        return c;
    }
    public int addDigits(int num) {
        if(num == 0 || num == 1 || num == 2 || num == 3 || num == 4 || num == 5 || num == 6 || num == 7 || num == 8 || num == 9){
            return num;
        }
        int val;
        while(count(num) > 1){
            val = 0;
            while(num > 0){
                int f = num % 10;
                val += f;
                num /= 10; 
            }
            num = val;
        }
        return num;


        
    }
}