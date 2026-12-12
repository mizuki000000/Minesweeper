import java.util.Scanner;
public class Test{
    public Board board = new Board();
    public Game game = new Game();
    public Settings settings = new Settings();
    public final int width = settings.getWidth();
    public final int height = settings.getHeight();
    public final boolean cover =settings.isTestCover();
    public final boolean terminal =settings.isTestTerminal();
    public int dx,dy;
    public boolean flag,open;
    public void view(int [][]board,int Px,int Py){
        if(terminal==true){
            if(cover==true){
                terminal_revealed_view();
            }else{
                terminal_view();
            }                
            terminal_scan();
        }
    }
    private void terminal_scan() {
        Scanner in = new Scanner(System.in);
        System.out.print("入力してください");
        String sc = in.next();
        switch(sc){
            case "d": dx++;getdx();
            case "a": dx--;getdx();
            case "w": dy++;getdy();
            case "s": dy--;getdy();
            case "e": open=true;getopen();
            case "q": flag=true;getflag();
            case "end":break;
            default:  break;
        }
        System.out.print("scan_end");
        if(sc=="end"){
        System.out.print("scan_end");
        in.close();
        }
    }
    public int getdx(){
        return board.Px+dx;
    }
    public int getdy(){
        return board.Px+dy;
    }
    public boolean getopen(){
        return board.open;
    }
     public boolean getflag(){
        return board.flag;
    }
    private void terminal_revealed_view() {
        for(int i=0;i<height;i++){
            for(int j=0;j<width;j++){
                if(board.Px==j && board.Py==i){
                    System.out.print("[");
                }else{
                    System.out.print(" ");
                }
                System.out.print(board.getbombBoard(i,j));
                if(board.Px==j && board.Py==i){
                    System.out.print("]");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    private void terminal_view() {
         System.out.println("terminal_view");
    }
}