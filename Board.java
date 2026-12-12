import java.util.Random;

import javax.swing.text.View;
public class Board{
    Settings settings = new Settings();
    Game game = new Game();
    View view = new View();
    //基礎設定
    public final int width=settings.getWidth();
    public final int height=settings.getHeight();
    public final int Boms=settings.getBoms();

    public int Px=0,Py=0;
    public boolean open=false,flag=false;
     //ボード
    int [][] bombBoard =new int[width][height];
    int [][] flagBoard =new int[width][height];
    int [][] revealedBoard=new int[width][height];
    public int [][] setting() {
        System.out.println("setting");
        int x,y;
        Random random = new Random();
        for(int i=0;i<Boms;i++){
           do{
                x=random.nextInt(width);
                y=random.nextInt(height);
           }while(bombBoard[y][x]==1);
            bombBoard[y][x]=1;
        }
        return bombBoard;
    }
    public void scan() {
        System.out.println("scan");
    }
    public void open() {
        System.out.println("open");
        while(open==false){
            scan(); 
            if(revealedBoard[Py][Px]==0){
                revealedBoard[Py][Px]=1;
            }
            view.view(bombBoard,Px,Py); 
        }
    } 
    public int getbombBoard(int i,int j) {
        return bombBoard[j][i];
    } 
    public int getflagBoard(int i,int j) {
        return flagBoard[j][i];
    } 
    public int revealedBoard(int i,int j) {
        return revealedBoard[j][i];
    } 
}
