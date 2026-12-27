class Solution {
    public static String trafficSignal(int timer) {
        String s = "";
        if(timer == 0){
            s= s.concat("Green");
        }
        else if(timer == 30){
            s = s.concat("Orange");
        }
        else if(timer>30 && timer <= 90){
            s = s.concat("Red");
        }
        else{
            s = s.concat("Invalid");
        }
        return s;
        
    }
}