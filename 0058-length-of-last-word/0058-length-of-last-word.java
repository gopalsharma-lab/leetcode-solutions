class Solution {
    public int lengthOfLastWord(String s) {

        int n = s.length();
        if(n == 1) return n;
        int i = n-1;
        int size = 0;
        while(i>=0){
            if(s.charAt(i) == ' ' && size == 0){
                i--;
            }
            else if(s.charAt(i) != ' '){
                size++;
                i--;
            }
            else if(s.charAt(i) == ' ' && size>0){
                return size;
            }

        }
        return size;
        
    }
}