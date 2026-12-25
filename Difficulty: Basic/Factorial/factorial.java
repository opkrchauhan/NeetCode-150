class Solution {
    int factorial(int n) {
        // code here
        if(n<=1){
            return 1;
        }
        int fact = 1 ;
        for(int i=2;i<=n;i++){
            fact *=i;
        }
        return fact;
    }
}
