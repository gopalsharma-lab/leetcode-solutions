class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String w = "";
        int n = words.length;
        for(int i = 0; i<n ; i++){
            w = w.concat(words[i]);
            if(s.equals(w)){
                return true;
            }
        

        }

        return false;
    }   
        
}

// if(w.length() == s.length()){
//                 int m = s.length();
//                 int k = 0;
//                 int j = 0;
//                 while(k<m){
//                     if(s.charAt(k) == w.charAt(j)){
//                         k++;
//                         j++;
//                     }
//                     else return false;
//                 }   
//                 return true;
                
//             }


            