import javax.swing.*;

public class CoupMain {
    Coup c = new Coup();
    public CoupMain(){
        this.waitABeat(1000);
        c.ContinueDialog("In this game, you follow the escapades of one Finnias, as he tries to make it through his day eating food. \n You have 2 stats to keep track of, HP, and Saturation. \n If you HP reaches zero, you perish. If your saturation reaches zero, your HP begins to lower.");
        this.waitABeat(1000);
        int choice = c.showChoiceDialog("Good Morning! What to eat?", "Pizza", "Salad");
        if(choice == 0){
            c.SetMSG("dig");
        }
        else{
            c.SetMSG("sugma");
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
