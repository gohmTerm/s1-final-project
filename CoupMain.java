import javax.swing.*;


public class CoupMain {
    Coup c = new Coup();

    public CoupMain(){
        boolean screwup = false;
        int OnlyOne = 0;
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
                        int choice1 = c.showChoiceDialog("Opponent says 'I have a duke to block your aid'. Trust them?", "Trust", "Call Bluff");
                        if(choice1 == 0){
                            c.SetMSG("Aid was canceled by duke");
                        }else if(choice==1){
                            if(c.CallBluff("block", false)){
                                c.SelfPunish();
                                c.SetMSG("They did have a duke, you lose a card.");
                            }else{
                                c.OppPunish();
                                c.SetMSG("You successfully called their bluff, taking out a card.");
                                c.aid();
                                c.SetMSG("You gain 2 coins.");
                            }
                        }
                    }else{
                        c.aid();
                        c.SetMSG("You gain 2 coins.");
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
                        c.ContinueDialog("Opponent says 'I believe you are bluffing about having a Duke'.");
                        if(c.CallBluff("duk", true)){
                            c.OppPunish();
                            c.SetMSG("You did have a Duke, they lose a card.");
                            c.duke();
                            c.SetMSG("You gain 3 coins.");
                        }else{
                            c.SelfPunish();
                            c.SetMSG("They successfully called your bluff, taking out a card.");
                        }
                    }else{
                        c.duke();
                        c.SetMSG("You gain 3 coins");
                    }   
                }else if(choice == 4){
                   if(c.Pcoins < 3){
                        c.ContinueDialog("You don't have enough coins! You need 3 in total!");
                        screwup = true;
                   }else{
                        c.SetMSG("Awaiting opponent response.");
                        c.alert(5);
                        if(c.r.nextBoolean()){
                            OnlyOne = 1;
                            c.ContinueDialog("Opponent says 'I believe you are bluffing about having an assassin'.");
                            if(c.CallBluff("ass", true)){
                                c.OppPunish();
                                c.SetMSG("You did have an assassin, they lose a card.");
                                c.ass();
                                c.SetMSG("Your assassin kills one of their cards, but you lose 3 coins.");
                            }else{
                                c.SelfPunish();
                                c.SetMSG("They successfully called your bluff, taking out a card.");
                            }
                        }else if(c.r.nextBoolean() && OnlyOne == 0){
                            c.alert(8);
                            int choice1 = c.showChoiceDialog("Opponent says 'I have a contessa to block your assassin'. Trust them?", "Trust", "Call Bluff");
                            if(choice1 == 0){
                                c.SetMSG("Assassin was canceled by Contessa.");
                            }else if(choice==1){
                                if(c.CallBluff("block", true)){
                                    c.SelfPunish();
                                    c.SetMSG("They did have a Contessa, you lose a card.");
                                }else{
                                    c.OppPunish();
                                    c.SetMSG("You successfully called their bluff, taking out a card.");
                                    c.ass();
                                    c.SetMSG("Your assassin kills one of their cards, but you lose 3 coins.");
                                }}
                        }else{
                            c.ass();
                            c.SetMSG("Your assassin kills one of their cards, but you lose 3 coins.");
                        }   
                   }
                }else if(choice == 5){
                    c.SetMSG("Awaiting opponent response.");
                    c.alert(6);
                    if(c.r.nextBoolean()){
                        c.ContinueDialog("Opponent says 'I believe you are bluffing about having an ambassador'.");
                        if(c.CallBluff("amb", true)){
                            c.OppPunish();
                            c.SetMSG("You did have an ambassador, they lose a card.");
                            c.amb();
                            c.SetMSG("You successfully switch out your hand.");
                        }else{
                            c.SelfPunish();
                            c.SetMSG("They successfully called your bluff, taking out a card.");
                        }
                    }else{
                        c.duke();
                        c.SetMSG("You successfully switch out your hand.");
                    }   
                }else if(choice == 6){
                    c.SetMSG("Awaiting opponent response.");
                    c.alert(7);
                    if(c.r.nextBoolean()){
                        OnlyOne = 1;
                        c.ContinueDialog("Opponent says 'I believe you are bluffing about having a Captain'.");
                        if(c.CallBluff("cap", true)){
                            c.OppPunish();
                            c.SetMSG("You did have a Captain, they lose a card.");
                            c.cap();
                            c.SetMSG("Your Captain smuggles 2 coins from the opponent.");
                        }else{
                            c.SelfPunish();
                            c.SetMSG("They successfully called your bluff, taking out a card.");
                        }
                    }else if(c.r.nextBoolean() && OnlyOne == 1){
                        c.alert(8);
                        int choice1 = c.showChoiceDialog("Opponent says 'I have a Captain to block your Captain'. Trust them?", "Trust", "Call Bluff");
                        if(choice1 == 0){
                            c.SetMSG("Your Captain was canceled by their Captain.");
                        }else if(choice==1){
                            if(c.CallBluff("block", true)){
                                c.SelfPunish();
                                c.SetMSG("They did have a Captain, you lose a card.");
                            }else{
                                c.OppPunish();
                                c.SetMSG("You successfully called their bluff, taking out a card.");
                                c.cap();
                                c.SetMSG("Your Captain smuggles 2 coins from the opponent.");
                            }}
                    }else{
                        c.cap();
                        c.SetMSG("Your Captain smuggles 2 coins from the opponent.");
                    }   
                }         
                if (screwup==true) {
                    c.PTurn = true;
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
                    if(c.Pcoins < 7){
                        screwup = true;
                    }else{
                        c.coupAct();
                        c.SetMSG("They couped one of your cards.");
                    }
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
                if (screwup==true) {
                    c.PTurn = false;
                }else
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
