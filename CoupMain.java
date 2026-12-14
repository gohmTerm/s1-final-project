import javax.swing.*;

//PLEASE PRESS RUN TO START CODE, SOME PARTS ARE BUGGY BUT THE CODE IS TOO CONVULUTED TO FIX.




public class CoupMain {
    Coup c = new Coup();

    public CoupMain(){
        boolean screwup = false;
        int OnlyOne = 0;
        this.waitABeat(1000);
        c.ContinueDialog("In this game, you start with two cards. Every card has abilities, but you don't need to have a \nspecific card to use an ability. You can use other abilites by pretending you have the \ncorresponding card. However, the other player can call your bluff, and if you get caught, \nyou lose a card. \nIf you lose both cards, you lose the game. Last one with cards wins. \nOther actions will be displayed on a cheat sheet, but the choices are simple.");
        this.waitABeat(1000);
        while(c.end() != true){
            OnlyOne = 0;
            if(c.PTurn == true){
                c.SetMSG("You have " + c.Pcoins + " coins");
                if(c.Phand.size()==2)
                    c.SetMSG("Your hand is: " + c.Phand.get(0) + " " + c.Phand.get(1));
                else
                    c.SetMSG("Your hand is: " + c.Phand.get(0));
                int choice = c.showChoiceDialog7("What do you choose?", "Income", "Foreign Aid", "Coup", "Duke", "Assassin", "Ambassador", "Captain");
                this.waitABeat(1000);
                if(choice == 0){
                    c.SetMSG("You gain 1 coin.");
                    c.income();
                }else if(choice == 1){
                    c.SetMSG("Awaiting opponent response.");
                    c.alert(2);
                    if(c.r.nextBoolean()){
                        c.alert(8);
                        int choice1 = c.showChoiceDialog("Opponent says 'I have a duke to block your aid'. Trust them?", "Trust", "Call Bluff");
                        c.view.setImage("duk");
                        if(choice1 == 0){
                            c.SetMSG("Aid was canceled by duke");
                        }else if(choice1==1){
                            if(c.CallBluff("aid", false, "CPU")){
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
                        c.view.setImage("duk");
                        c.ContinueDialog("Opponent says 'I believe you are bluffing about having a Duke'.");
                        if(c.CallBluff("duk", true, "player")){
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
                        c.view.setImage("ass");
                        c.SetMSG("Awaiting opponent response.");
                        c.alert(5);
                        if(c.r.nextBoolean()){
                            OnlyOne = 1;
                            c.ContinueDialog("Opponent says 'I believe you are bluffing about having an assassin'.");
                            if(c.CallBluff("ass", true, "player")){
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
                            int choice2 = c.showChoiceDialog("Opponent says 'I have a contessa to block your assassin'. Trust them?", "Trust", "Call Bluff");
                            c.view.setImage("con");
                            if(choice2 == 0){
                                c.SetMSG("Assassin was canceled by Contessa.");
                            }else if(choice2==1){
                                if(c.CallBluff("block", true, "CPU")){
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
                    c.view.setImage("amb");
                    c.SetMSG("Awaiting opponent response.");
                    c.alert(6);
                    if(c.r.nextBoolean()){
                        c.ContinueDialog("Opponent says 'I believe you are bluffing about having an ambassador'.");
                        if(c.CallBluff("amb", true, "player")){
                            c.OppPunish();
                            c.SetMSG("You did have an ambassador, they lose a card.");
                            c.amb();
                            c.SetMSG("You successfully switch out your hand.");
                        }else{
                            c.SelfPunish();
                            c.SetMSG("They successfully called your bluff, taking out a card.");
                        }
                    }else{
                        c.amb();
                        c.SetMSG("You successfully switch out your hand.");
                    }   
                }else if(choice == 6){
                    c.view.setImage("cap");
                    c.SetMSG("Awaiting opponent response.");
                    c.alert(7);
                    if(c.r.nextBoolean()){
                        OnlyOne = 1;
                        c.ContinueDialog("Opponent says 'I believe you are bluffing about having a Captain'.");
                        if(c.CallBluff("cap", true, "player")){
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
                        int choice3 = c.showChoiceDialog("Opponent says 'I have a Captain to block your Captain'. Trust them?", "Trust", "Call Bluff");
                        if(choice3 == 0){
                            c.SetMSG("Your Captain was canceled by their Captain.");
                        }else if(choice3==1){
                            if(c.CallBluff("block", true, "CPU")){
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
                int x = 0;
                System.out.println(x);
                c.SetMSG("You have " + c.Pcoins + " coins");
                if(c.Phand.size()==2)
                    c.SetMSG("Your opponent has " + c.CPUcoins + " coins");
                this.waitABeat(1000);
                if(x==0){
                    c.income();
                }else if(x==1){
                    c.alert(2);
                    int choice4 = c.showChoiceDialog("Your opponent is attempting to obtain foreign aid, will you block them?", "Yes", "No, that's mean :(");
                    if(choice4 == 0){
                        c.view.setImage("duk");
                        c.SetMSG("Awaiting opponent resposne.");
                        c.alert(8);
                        if(c.r.nextBoolean()){
                            c.ContinueDialog("Your opponent says 'I think you're bluffing. No way you have a Duke'.");
                            if(c.CallBluff("aid", false, "player")){
                                c.SetMSG("You did have a Duke, they lose a card.");
                                c.SelfPunish();
                            }
                        }else{
                            c.SetMSG("They called your bluff, and you lost a card.");
                            c.OppPunish();
                            c.aid();
                        }
                    }else if(choice4 == 1){
                        c.aid();
                    }
                    c.aid();
                }else if(x==2){
                    if(c.CPUcoins < 7){
                        screwup = true;
                    }else{
                        c.coupAct();
                        c.SetMSG("They couped one of your cards.");
                    }
                }else if(x==3){
                    c.alert(4);
                    c.view.setImage("duk");
                    int choice5 = c.showChoiceDialog("Your opponent is attempting to gain taxes with their Duke, will you call their bluff?", "Yes", "No, that's mean :(");
                    if(choice5 == 0){
                        if(c.CallBluff("duk", true, "CPU")){
                            c.OppPunish();
                            c.SetMSG("They did have a duke, so you lost a card.");
                            c.duke();
                            c.SetMSG("They gain 3 coins.");
                        }else{
                            c.SelfPunish();
                            c.SetMSG("You called their bluff, so they lost a card.");
                        }
                    }else if(choice5 == 1){
                        c.duke();
                        c.SetMSG("They gain 3 coins.");
                    }
                }else if(x==4){
                    c.view.setImage("ass");
                    c.alert(5);
                    if(c.Pcoins < 3){
                        screwup = true;
                    }else{
                        int choice6 = c.showChoiceDialog("Your opponent is attempting to assassinate one of your cards, will you call their bluff?", "Yes", "No");
                        if(choice6 == 0){
                            if(c.CallBluff("ass", true, "CPU")){
                                c.OppPunish();
                                c.SetMSG("They did have an assassin, lose a card.");
                                c.ass();
                                c.SetMSG("They assassinate one of your cards.");
                            }else{
                                c.SelfPunish();
                                c.SetMSG("You called their bluff, they lose a card.");
                            }
                        }else if(choice6 == 1){
                            int choice7 = c.showChoiceDialog("Then, will you block the assassination?", "Yes", "No");
                            if(choice7 == 0){
                                c.view.setImage("con");
                                if(c.r.nextBoolean()){
                                    c.ContinueDialog("I believe you're bluffing about having a Contessa!");
                                    if (c.CallBluff("con", true, "player")) {
                                        c.SelfPunish();
                                        c.SetMSG("You had a Contessa, so they lost a card.");
                                    }else{
                                        c.OppPunish();
                                        c.SetMSG("They called your bluff, and you lost a card.");
                                        c.ass();
                                        c.SetMSG("They assassinate one of your cards.");
                                    }
                                }else{
                                    //nothing
                                }
                            }else if(choice7 == 1){
                                c.ass();
                                c.SetMSG("They assassinate one of your cards.");
                            }
                        }
                    }
                }else if(x==5){
                    
                    c.alert(6);
                    System.out.println("one");
                    int choice8 = c.showChoiceDialog("Your opponent is attempting to mulligan with an Ambassador, will you call their bluff?", "Yes", "No, that's mean :(");
                    c.view.setImage("amb");
                    if(choice8 == 0){
                        if(c.CallBluff("amb", true, "CPU")){
                            c.OppPunish();
                            c.SetMSG("They did have a Ambassador, so you lost a card.");
                            c.amb();
                            c.SetMSG("They switch out their hand.");
                        }else{
                            c.SelfPunish();
                            c.SetMSG("You called their bluff, so they lost a card.");
                        }
                    }else if(choice8 == 1){
                        c.amb();
                        c.SetMSG("They switch out their hand.");
                    }
                }else if(x==6){
                    c.alert(7);
                    c.view.setImage("cap");
                    int choice9 = c.showChoiceDialog("Your opponent is attempting to smuggle 2 of your coins with a Captain, will you call their bluff?", "Yes", "No");
                    if(choice9 == 0){
                        if(c.CallBluff("cap", true, "CPU")){
                            c.OppPunish();
                            c.SetMSG("They did have a Captain, lose a card.");
                            c.ass();
                            c.SetMSG("They smuggle 2 of your coins.");
                        }else{
                            c.SelfPunish();
                            c.SetMSG("You called their bluff, they lose a card.");
                        }
                    }else if(choice9 == 1){
                        int choice10 = c.showChoiceDialog("Then, will you block the smuggling?", "Yes", "No");
                        if(choice10 == 0){
                            if(c.r.nextBoolean()){
                                c.ContinueDialog("I believe you're bluffing about having another Captain!");
                                if (c.CallBluff("cap", true, "player")) {
                                    c.SelfPunish();
                                    c.SetMSG("You had a Captain, so they lost a card.");
                                }else{
                                    c.OppPunish();
                                    c.SetMSG("They called your bluff, and you lost a card.");
                                    c.cap();
                                    c.SetMSG("They smuggle 2 of your coins.");
                                }
                            }else{
                                //nothing because i said so jk i just didn't want an empty space this interaction makes it so nothing occurs here
                            }
                        }else if(choice10 == 1){
                            c.cap();
                            c.SetMSG("They smuggle 2 of your coins.");
                        }
                    }
                }
                if (screwup == true) {
                    c.PTurn = false;
                }else
                    c.PTurn = true;
                }
            }
            if(c.CPUhand.size()==0){
                c.ContinueDialog("YOU WON!!! Good Job!");
            }else if(c.Phand.size()==0){
                c.ContinueDialog("You Lost... Better luck next time!");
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
