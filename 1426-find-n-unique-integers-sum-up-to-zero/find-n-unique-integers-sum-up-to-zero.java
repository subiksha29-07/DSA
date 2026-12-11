
class Solution {
    public int[] sumZero(int n) {

        int[] arr = new int[n];

        int val = 1;

        if (n % 2 == 0) {

            for (int i = 0; i < n / 2; i++) {
                arr[i] = -val;
                arr[i + n / 2] = val;
                val++;
            }

        } else {

            arr[n / 2] = 0;

            for (int i = 0; i < n / 2; i++) {
                arr[i] = -val;
                arr[i + n / 2 + 1] = val;
                val++;
            }
        }

        return arr;
    }
}
