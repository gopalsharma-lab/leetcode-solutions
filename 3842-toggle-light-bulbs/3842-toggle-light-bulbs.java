class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        HashSet<Integer> set = new HashSet<>();
         int n = bulbs.size();
        for(int i = 0; i<n; i++){
            if(!set.contains(bulbs.get(i))){
                set.add(bulbs.get(i));
            }
            else{
                set.remove(bulbs.get(i));
            }
        }
        ArrayList<Integer> arr = new ArrayList<>(set);
        Collections.sort(arr);
        return arr;
    }
}