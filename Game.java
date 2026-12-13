
public class Game{  
    public Settings settings = new Settings();
    //基礎設定
    public final int width=settings.getWidth();
    public final int height=settings.getHeight();
    public final int Boms=settings.getBoms();

    public int hidden_Boms=0;
    public boolean finish=false;

    public Board board = new Board(width,height,Boms);
    public View view = new View();
    

    public void start(){
        board.setting();
        while(finish==false){
            view.view(board.bombBoard,board.Px,board.Py);
            while(board.open==false){
                board.scan(); 
                board.open();
                board.flag();
            }
            countBombs();
            finish=isFinish();
            System.out.println("roop");
    
        }
    }

    public  void countBombs() {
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