import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Coup{

    CoupDisplay view;
    Random r = new Random();
    int Pcoins = 0;
    int CPUcoins = 0;
    boolean PTurn = true;
    
    private ArrayList<String> draw = new ArrayList<>(Arrays.asList("duk", "duk", "duk", "ass", "ass", "ass", "amb", "amb", "amb", "cap", "cap", "cap", "con", "con", "con"));

    public Coup(){
        ArrayList<String> hand = new ArrayList<>();
        String c = draw.get(r.nextInt(draw.size()));
        hand.add(c);
        draw.remove(c);
        c = draw.get(r.nextInt(draw.size()));
        hand.add(c);
        draw.remove(c);
        System.out.println(hand);
    }

    public ArrayList testcheck(){
        return draw;
    }

    public void income(){
        if(PTurn = true)
            Pcoins++;
        else
            CPUcoins++;
    }

    public void aid(){
        if(PTurn = true)
            Pcoins = Pcoins + 2;
        else
            CPUcoins = CPUcoins + 2;
    }

    public void coupAct(){
        if(PTurn = true)
            Pcoins = Pcoins - 7;
        else
            CPUcoins = CPUcoins - 2;
    }

    public void duke(){
        if(PTurn = true)
            Pcoins = Pcoins + 3;
        else
            CPUcoins = CPUcoins + 3;
    }
    
    public void ass(){

    }

    public void amb(){
        
    }

    public void cap(){
        if(PTurn = true){
            if(CPUcoins == 1){
                Pcoins++;
                CPUcoins--;
            }
            Pcoins = Pcoins + 2;
            CPUcoins = CPUcoins - 2;
    }
        else
            if(Pcoins == 1){
                Pcoins--;
                CPUcoins++;
            }
            CPUcoins = CPUcoins + 2;
            Pcoins = Pcoins - 2;
    }

    public void block(){

    }


            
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
    
    public static void main(String[] args) {
        Coup p = new Coup();
        System.out.println(p.testcheck());
    }

}