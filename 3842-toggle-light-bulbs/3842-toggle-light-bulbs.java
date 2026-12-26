class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> arr = new ArrayList<>();
         int n = bulbs.size();
        for(int i = 0; i<n; i++){
            if(!arr.contains(bulbs.get(i))){
                arr.add(bulbs.get(i));
            }
            else{
                arr.remove(bulbs.get(i));
            }
        }
        Collections.sort(arr);
        return arr;
    }
}