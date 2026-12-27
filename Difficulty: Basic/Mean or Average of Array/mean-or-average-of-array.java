class Solution {
    public static int findMean(int[] arr) {
        // code here
        int n = arr.length;
        int sum = 0;
        for(int x : arr){
            sum += x;
        }
        return (int)Math.floor(sum/n);
    }
};