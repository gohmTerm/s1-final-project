import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Coup{

    CoupDisplay view;
    Random r = new Random();
    int Pcoins = 2;
    int CPUcoins = 2;
    boolean PTurn = true;
    int PrevDec = 0;
    ArrayList<String> CPUhand = new ArrayList<>();
    ArrayList<String> Phand = new ArrayList<>();
    ArrayList<String> Beauracracy = new ArrayList<>();
    
    private ArrayList<String> draw = new ArrayList<>(Arrays.asList("duk", "duk", "duk", "ass", "ass", "ass", "amb", "amb", "amb", "cap", "cap", "cap", "con", "con", "con"));
    

    public Coup(){
        view = new CoupDisplay();
        view.setImage("duk");
        CPUhand = drawingHand(CPUhand);
        Phand = drawingHand(Phand);
        System.out.println(Phand);
        System.out.println(CPUhand);
        System.out.println(draw);
    }

    public ArrayList drawingHand(ArrayList drawer){
        String c = draw.get(r.nextInt(draw.size()));
        drawer.add(c);
        draw.remove(c);
        c = draw.get(r.nextInt(draw.size()));
        drawer.add(c);
        draw.remove(c);
        return drawer;
    }

    public ArrayList testcheck(){
        return draw;
    }

    public void income(){
        if(PTurn = true)
            Pcoins++;
        else
            CPUcoins++;
        PrevDec = 1;
    }

    public void aid(){
        if(PTurn = true)
            Pcoins = Pcoins + 2;
        else
            CPUcoins = CPUcoins + 2;
        PrevDec = 2;
    }

    public void coupAct(){
        if(PTurn = true)
            Pcoins = Pcoins - 7;
        else
            CPUcoins = CPUcoins - 2;
        PrevDec = 3;
    }

    public void duke(){
        if(PTurn = true)
            Pcoins = Pcoins + 3;
        else
            CPUcoins = CPUcoins + 3;
        PrevDec = 4;
    }
    
    public void ass(){
        int c = r.nextInt(1);
        if(PTurn = true){
            Beauracracy.set(0, CPUhand.get(c));
            draw.add(CPUhand.get(c));
            CPUhand.remove(c);
        }else{
            Beauracracy.set(0, Phand.get(c));
            draw.add(Phand.get(c));
            Phand.remove(c);
        }

        PrevDec = 5;
    }

    public void amb(){
        if(PTurn = true){
            drawingHand(Phand);
            if(Phand.size()==4){
                Phand.remove(0);
                Phand.remove(0);
            }else
                Phand.remove(0);
            System.out.println(Phand);
        }else
            drawingHand(CPUhand);
            if(CPUhand.size()==4){
                CPUhand.remove(0);
                CPUhand.remove(0);
            }else
                CPUhand.remove(0);
        PrevDec = 6;
    }

    public void cap(){
        if(PTurn = true){
            if(CPUcoins <= 1){
                Pcoins = Pcoins + CPUcoins;
                CPUcoins = 0;
            }else{
                Pcoins = Pcoins + 2;
                CPUcoins = CPUcoins - 2;
            }

        }else{
            if(Pcoins <= 1){
                CPUcoins = CPUcoins + Pcoins;
                Pcoins = 0;
            }else{
                CPUcoins = CPUcoins + 2;
                Pcoins = Pcoins - 2;
            }
            }
        PrevDec = 7;
}

    public void block(){
        if(PrevDec == 2){
            if(PTurn = true){
                CPUcoins = CPUcoins - 2;
            }else{
                Pcoins = Pcoins - 2;
            }
        }else if(PrevDec == 7){
            if(PTurn = true){
                if(CPUcoins <= 1){
                    Pcoins = Pcoins + CPUcoins;
                    CPUcoins = 0;
                }else{
                    Pcoins = Pcoins + 2;
                    CPUcoins = CPUcoins - 2;
                }
            }else
                if(Pcoins <= 1){
                    CPUcoins = CPUcoins + Pcoins;
                    Pcoins = 0;
                }else{
                    CPUcoins = CPUcoins + 2;
                    Pcoins = Pcoins - 2;
                }
        }else if(PrevDec == 5){
            if(PTurn = true){

            }else{
                
            }
        }

    }


            
    public int showChoiceDialog(String question, String firstOption, String secondOption) {
        return view.showChoiceDialog(question, firstOption, secondOption);
    }

    public void CallBluff(){
    }
        

    public boolean end(){
        if(Phand.size()==0 || CPUhand.size()==0)
            return true;
        else
            return false;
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
        p.amb();

    }
}