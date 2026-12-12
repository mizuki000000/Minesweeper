//構成変更する
public class Game{  
    public Settings settings = new Settings();
    public Board board = new Board();
    public View view = new View();


    public int hidden_Boms=0;
    public boolean finish=false;
    public boolean open=true;
    public boolean flag=true;
  
    public final int Boms=settings.getBoms();
    public void start(String[] args){
        board.setting();
        while(finish==false){
            finish=true;
            view.view(board.bombBoard,board.Px,board.Py);
            board.open();
            finish=game.isFinish();
            System.out.println("roop");
    
        }
    }
    public void countBombs() {
        hidden_Boms++;
    }
   public boolean isFinish() {
        if(hidden_Boms==Boms){
            System.out.println("owari");
            finish=true;
        }
        return finish;
    }
}
