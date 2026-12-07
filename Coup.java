public class Coup{

    CoupDisplay view;
    int S = 50;
    int HP = 50;   // how hungry the pet is.
    

 public Coup(){
        view = new CoupDisplay();
        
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
   
    

}