import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Coup{

    CoupDisplay view;
    int coins = 0;
    ArrayList<String> Draw = new ArrayList<>(Arrays.asList("duk", "duk", "duk", "ass", "ass", "ass", "amb", "amb", "amb", "cap", "cap", "cap", "con", "con", "con"));

    

    


            
    public int showChoiceDialog(String question, String firstOption, String secondOption) {
        return view.showChoiceDialog(question, firstOption, secondOption);
    }

    public void check(){
    }
        

    public void victory(){
    }

        
    public void SetMSG(String msg){
        view.setMessage(msg);
        }

    public void waitTime(int time){
        try {
            Thread.sleep(time); // milliseconds
            } catch (Exception e) {

            }
    }

    public void ContinueDialog(String msg){
        view.showContinueDialog(msg);
    }
    
    

}