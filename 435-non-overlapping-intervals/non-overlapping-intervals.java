class Solution {
    public int eraseOverlapIntervals(int[][] arr) {
        int n = arr.length;
        int count  = 0;
        int j = 1;
        Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));
        int prev = arr[0][1];
        for(int i = 1;i<n;i++){
            if(arr[i][0] < prev){
                count++;
            }
            else{
                prev = arr[i][1]; 
            }
        }
        return count;
        
    }
}