import javax.swing.*;

public class CoupMain {
    Coup c = new Coup();
    public CoupMain(){
        c.ContinueDialog("How do you do fellow countrymen?");
        int choice = c.showChoiceDialog("English or spanish", "English", "Spanish");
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
