import javax.swing.*;


public class CoupMain {
    Coup c = new Coup();

    public CoupMain(){
        boolean screwup = false;
        this.waitABeat(1000);
        c.ContinueDialog("In this game, you start with two cards. Every card has abilities, but you don't need to have a \nspecific card to use an ability. You can use other abilites by pretending you have the \ncorresponding card. However, the other player can call your bluff, and if you get caught, \nyou lose a card. \nIf you lose both cards, you lose the game. Last one with cards wins. \nOther actions will be displayed on a cheat sheet, but the choices are simple.");
        this.waitABeat(1000);
        while(c.end() != true){
            if(c.PTurn == true){
                int choice = c.showChoiceDialog7("What do you choose?", "Income", "Foreign Aid", "Coup", "Duke", "Assassin", "Ambassador", "Captain");
                if(choice == 0){
                    c.SetMSG("You gain 1 coin.");
                }else if(choice == 1){
                    c.SetMSG("Awaiting opponent response.");
                    c.alert(2);
                    if(c.r.nextBoolean()){
                        c.alert(8);
                    }
                }else if(choice == 2){
                    if(c.Pcoins < 7){
                        c.ContinueDialog("You don't have enough coins! You need 7 in total!");
                        screwup = true;
                    }else{
                        c.coupAct();
                        c.SetMSG("You have couped one of their cards!");
                    }
                }else if(choice == 3){
                    c.SetMSG("Awaiting opponent response.");
                    c.alert(4);
                    if(c.r.nextBoolean()){
                        if(c.CallBluff("duk", true)){
                            c.BluffFail();
                        }else{
                            c.CallFail();
                        }
                    }else{
                        c.duke();
                        c.SetMSG("You gain 3 coins");
                    }   
                }else if(choice == 4){
                    c.SetMSG("Ass");
                }else if(choice == 5){
                    c.SetMSG("Amb");
                }else if(choice == 6){
                    c.SetMSG("Cap");
                }
                if (screwup==true) {
                }else
                    c.PTurn = false;
            }else{
                int x = c.r.nextInt(7);
                if(x==0){
                    c.income();
                }else if(x==1){
                    c.alert(2);
                    c.aid();
                }else if(x==2){
                    c.coupAct();
                }else if(x==3){
                    c.alert(4);
                    c.duke();
                }else if(x==4){
                    c.alert(5);
                    c.ass();
                }else if(x==5){
                    c.alert(6);
                    c.amb();
                }else if(x==6){
                    c.alert(7);
                    c.cap();
                }
                c.PTurn = true;
            }
        }
    }


 
    public void waitABeat(int ms) {
        try {
            Thread.sleep(ms); // milliseconds
        } catch (Exception e) {

        }
    }

 public String askForInput(String q) {
        String s = (String) JOptionPane.showInputDialog(
                new JFrame(),
                q,
                "Input Dialog",
                JOptionPane.PLAIN_MESSAGE);
        return s;
    }

    public static void main(String[] args) {
        new CoupMain();
    }
}
