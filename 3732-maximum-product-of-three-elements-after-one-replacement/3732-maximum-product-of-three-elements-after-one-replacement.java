class Solution {
    public long maxProduct(int[] arr) {
        long a = 0;
        long b = 0;
        int n = arr.length;
        for(int i = 0; i<n; i++){
            if(Math.abs(arr[i])>a){
                b = a;
                a = Math.abs(arr[i]);
            }
            else if(Math.abs(arr[i])>b){
                b = Math.abs(arr[i]);
            }
        }
        return a*b*100000;
    }
}