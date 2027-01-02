class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;
        for(int i = 0; i<n; i++){
            int m = (int)s.charAt(i);
            if(m < 97){
                int a = m - '0';
                if(a > max){
                    secMax = max;
                    max = a;

                }
                if(a < max && a > secMax){
                    secMax = a;
                }
            }
        }
        if(secMax == Integer.MIN_VALUE){
            return -1;
        }
        else return secMax;
        
    }
}