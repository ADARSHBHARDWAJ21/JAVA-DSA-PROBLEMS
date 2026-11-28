class Solution {
    public int findGCD(int[] arr) {
        int n = arr.length;
        int sma = arr[0];
        int lar = arr[0];
        for(int i = 0; i<n; i++){
            if(arr[i]<sma){
                sma = arr[i];
            }
            if(arr[i]> lar){
                lar = arr[i];
            }
        }
        int gcd = 1;
        for(int i = sma; i>= 1; i--){
            if(sma%i == 0 && lar %i == 0){
                gcd = i;
                return i;
            }}   
        return 1;
    }
}