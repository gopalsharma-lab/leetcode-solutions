class Solution {
    public int minDeletion(String s, int k) {
         HashMap<Character,Integer> map = new HashMap<>();
        int n = s.length();
        for(int i = 0; i<n; i++){
            char c = s.charAt(i);
            if(!map.containsKey(c)){
                map.put(c,1);
            }
            else{
                int freq = map.get(c);
                map.put(c,freq+1);
            }
        }
        if(map.size()<=k){
            return 0;
        }
        else{
            ArrayList<Integer> arr = new ArrayList<>(map.values());
            Collections.sort(arr);
            int m = arr.size();
            int delete = 0;
            for(int i = 0; i<(m-k); i++){
                delete += arr.get(i);
            }
            return delete;
        }
        
    }
}