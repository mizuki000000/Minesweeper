import java.util.Random;

import javax.swing.text.View;
public class Board{
    int Px=0,Py=0,width,height,Boms;
    boolean open,flag;
    int [][] bombBoard;
    int [][] flagBoard;
    int [][] revealedBoard;
    public Board(int width,int height,int Boms){
        this(0,0,false,false,new int[width][height],new int[width][height],new int[width][height],width,height,Boms);
    }
    public Board(int Px, int Py, boolean open, boolean flag, int [][] bombBoard, int [][] flagBoard, int [][] revealedBoard, int width, int height,int Boms){
        this.Px=Px;
        this.Py=Py;
        this.open=open;
        this.flag=flag;
        this.bombBoard=bombBoard;
        this.flagBoard=flagBoard;
        this.revealedBoard=revealedBoard;
        this.width=width;
        this.height=height;
        this.Boms=Boms;
    }
    public int [][] setting() {
        System.out.println("setting");
        int x,y;
        Random random = new Random();
        for(int i=0;i<Boms;i++){
           do{
                x=random.nextInt(width);
                y=random.nextInt(height);
           }while(this.bombBoard[y][x]==1);
            this.bombBoard[y][x]=1;
        }
        return this.bombBoard;
    }
    public void scan() {
        System.out.println("scan");
    }
    public void open() {
        System.out.println("open");
        if(this.revealedBoard[Py][Px]==0){
            this.revealedBoard[Py][Px]=1;
        }
    } 
    public int getbombBoard(int i,int j) {
        return this.bombBoard[j][i];
    } 
    public int getflagBoard(int i,int j) {
        return this.flagBoard[j][i];
    } 
    public int revealedBoard(int i,int j) {
        return this.revealedBoard[j][i];
    } 
}
