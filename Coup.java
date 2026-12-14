import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class Coup{

    CoupDisplay view;
    Random r = new Random();
    int Pcoins = 2;
    int CPUcoins = 2;
    boolean PTurn = true;
    ArrayList<String> CPUhand = new ArrayList<>();
    ArrayList<String> Phand = new ArrayList<>();
    ArrayList<String> Bureaucracy = new ArrayList<>();

    
    public ArrayList<String> draw = new ArrayList<>(Arrays.asList("duk", "duk", "duk", "ass", "ass", "ass", "amb", "amb", "amb", "cap", "cap", "cap", "con", "con", "con"));
    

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

    //Allows for pause before action initates but after action is chosen. This gives a turn for either the cpu or player to choose wheter to block
    public String alert(int identity){
        if(identity == 2){
            Bureaucracy.add("aid");
            return "aid";
        }
        else if(identity == 4){
            Bureaucracy.add("duk");
            return "duk";
        }
        else if(identity == 5){
            Bureaucracy.add("ass");
            return "ass";
        }
        else if(identity == 6){
            Bureaucracy.add("amb");
            return "amb";
        }
        else if(identity == 7){
            Bureaucracy.add("cap");
            return "cap";
        }
        else if(identity == 8){
            Bureaucracy.add("block");
            return "block";
        }
        else 
            return null;
    }

    public ArrayList testcheck(){
        return draw;
    }

    public void income(){
        if(PTurn)
            Pcoins++;
        else
            CPUcoins++;
    }

    public void aid(){
        if(PTurn)
            Pcoins = Pcoins + 2;
        else
            CPUcoins = CPUcoins + 2;
    }

    public void coupAct(){
        int c = r.nextInt(2);
        if(PTurn){
            Pcoins = Pcoins - 7;
            OppPunish();
        }
        else{
            CPUcoins = CPUcoins - 2;
            OppPunish();
        }
        }
            


    public void duke(){
        if(PTurn)
            Pcoins = Pcoins + 3;
        else
            CPUcoins = CPUcoins + 3;
    }
    
    public void ass(){
        int c = r.nextInt(2);
        if(PTurn){
            draw.add(CPUhand.get(c));
            CPUhand.remove(c);
        }else{
            draw.add(Phand.get(c));
            Phand.remove(c);
        }

    }

    public void amb(){
        if(PTurn){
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
    }

    public void cap(){
        if(PTurn){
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
}

    public boolean CallBluff(String suspect, boolean CardOrAct, String Who){
        if(CardOrAct = false){
            if(suspect == "aid"){
                suspect = "duk";
            }
            if(suspect == "block"){
                if(Bureaucracy.get(Bureaucracy.size()-1) == "ass"){
                    suspect = "con";
                }
                else if(Bureaucracy.get(Bureaucracy.size()-1) == "cap"){
                    suspect = "cap";
                }
            }
        }
        if(Who == "player"){
            for(int i = 0; i != Phand.size()+1; i++){
                if(Phand.get(i) == suspect){
                    return true;
                }
                else
                    return false;
            }
        }
        else{
            for(int i = 0; i != CPUhand.size()+1; i++){
                if(CPUhand.get(i) == suspect){
                    return true;
                }
                else
                    return false;
            }
        }
        return false;            
    }            

    public void SelfPunish(){
        int c = r.nextInt(2);
        if(PTurn){
            draw.add(Phand.get(c));
            Phand.remove(c);
        }else{
            draw.add(CPUhand.get(c));
            CPUhand.remove(c);
        }
    }

    public void OppPunish(){
        int c = r.nextInt(2);
        if(PTurn){
            draw.add(CPUhand.get(c));
            CPUhand.remove(c);
        }else{
            draw.add(Phand.get(c));
            Phand.remove(c);
        }
    }


    public int showChoiceDialog(String question, String firstOption, String secondOption) {
        return view.showChoiceDialog(question, firstOption, secondOption);
    }

    public int showChoiceDialog7(String question, String firstOption, String secondOption, String thirdOption, String fourthOption, String fifthOption, String sixthOption, String seventhOption) {
        return view.showChoiceDialog7(question, firstOption, secondOption, thirdOption, fourthOption, fifthOption, sixthOption, seventhOption);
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
        System.out.println(p.PTurn);
        //p. = false;
        p.OppPunish();
        System.out.println(p.Phand);
        System.out.println(p.CPUcoins);
        System.out.println(p.CPUhand);


    }
}