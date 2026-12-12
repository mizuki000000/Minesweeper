public class Game{
    public int hidden_Boms=0;
    boolean finish=false;
    boolean open=true;
    boolean flag=true;
    Settings settings = new Settings();
    public final int Boms=settings.getBoms();
    public void countBombs() {
        hidden_Boms++;
    }
   public boolean isFinish() {
        System.out.println("owari");
        if(hidden_Boms==Boms){
            finish=true;
        }
        finish=true;
        return finish;
    }
}