class Solution {
    public String trafficSignal(int timer) {

        String st = "";

        if(timer == 0){
            
            st = "Green";
        }else if(timer == 30){

            st = "Orange";
        }else if(30 < timer && timer <= 90){

            st = "Red";
        }else{

            return "Invalid";
        }

        return st;
        
    }
}