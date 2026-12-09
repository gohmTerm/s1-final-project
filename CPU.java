import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class CPU{

    private int coins = 0;
    private boolean inGame = true;


    public CPU(int turn){
        ArrayList<String> hand = new ArrayList<>(Arrays.asList("card1", "card2"));
        inGame = true;




        
    }

    public static void main(String[] args) {
        CPU p1 = new CPU(1);
        CPU p2 = new CPU(2);

        
    }

    public int deal(){
        return -1;
    }

    public void income(){
        coins++;
    }

    public void aid(){
        coins = coins + 2;
    }

    public void coup(CPU target){
        this.coins = this.coins - 7;
        target.deal();
    }

    public void duke(){

    }
    
    public void ass(){

    }

    public void amb(){

    }

    public void cap(){

    }

    public void con(){

    }

    public void block(){

    }




}