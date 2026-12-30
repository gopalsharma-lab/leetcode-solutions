class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        Queue<String> q = new LinkedList<>();
        int n = arr.length;
        for(int i = 0; i<n; i++){
            String s = arr[i];
            if(!map.containsKey(s)){
                map.put(s,1);
            }
            else{
                int freq = map.get(s);
                map.put(s,freq+1);
            }
            q.add(s);

        }
        int count = 0;
        while(q.size()>0){
            String a = q.peek();
            
            if(map.get(a)>1){
                q.poll();
                continue;
            }
            else{
                count++;
            }
            if(count == k){
                return a;
            }
            q.poll();
        }
        if(count<k){
            return "";
        }
        return "";
    }
}