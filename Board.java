import java.util.Scanner;
import java.util.Random;
public class Board{
    Settings settings = new Settings();
    //基礎設定
    public final int width=settings.getWidth();
    public final int height=settings.getHeight();
    public final int Boms=settings.getBoms();
    int Px=0,Py=0;
    boolean open,flag;
     //ボード
    int [][] bombBoard =new int[width][height];
    int [][] flagBoard =new int[width][height];
    int [][] revealedBoard=new int[width][height];
    public int [][] setting() {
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
    } 
    public void view() {
        System.out.println("view");
    } 
    //test用
    public void terminal_scan() {
        Scanner in = new Scanner(System.in);
        System.out.print("入力してください");
        String sc = in.next();
        switch(sc){
            case "d": Px++;break;
            case "a": Px--;break;
            case "w": Py++;break;
            case "s": Py--;break;
            case "e": open=true;break;
            case "q": flag=true;break;
        }
        in.close();
    }
    public void terminal_revealed_view() {
        for(int i=0;i<height;i++){
            for(int j=0;j<width;j++){
                if(Px==j && Py==i){
                    System.out.print("[");
                }else{
                    System.out.print(" ");
                }
                System.out.print(bombBoard[j][i]);
                if(Px==j && Py==i){
                    System.out.print("]");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
       
    }
     public void terminal_view() {
         System.out.println("terminal_view");
    }
}