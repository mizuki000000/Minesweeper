import java.util.Scanner;
public class Test{
    Game game = new Game();
    public final int width = game.settings.getWidth();
    public final int height = game.settings.getHeight();
    public final int Boms = game.settings.getBoms();
    public final boolean cover =game.settings.isTestCover();
    public void start(){
        game.board.setting();
        game.board.bombSearch();
        while(game.finish==false){
            game.finish=true;
            game.board.bombSearch();
            view();
            while(game.board.open==false){
                terminal_scan(); 
                game.board.open();
                game.board.bombSearch();
                view();
            }
            game.countBombs();
            game.finish=game.isFinish();
            System.out.println("testroop");
    
        }
    }
    public void view(){
        if(cover==true){
            terminal_revealed_view();
        }else{
            terminal_view();
        }                
    }
    public void terminal_scan() {

        Scanner in = new Scanner(System.in);
        System.out.print("入力してください");
        String sc = in.next();
        switch(sc){
            case "d": if(game.board.Px<width){++game.board.Px;}break;
            case "a": if(game.board.Px>0){--game.board.Px;}break;
            case "w": if(game.board.Py>0){--game.board.Py;}break;
            case "s": if(game.board.Py<height){++game.board.Py;}break;
            case "e": game.board.open=true;break;
            case "q": if(game.board.flag==false){game.board.flag=true;}else{game.board.flag=false;}break;
            case "end":break;
            default:  break;
        }
        System.out.println("scan_end");
        System.out.println(game.board.Px);
        System.out.println(game.board.Py);
        System.out.println(game.board.open);
        System.out.println(game.board.flag);
        if(sc=="end"){
        System.out.print("scan_end");
        in.close();
        }
    }

    public void terminal_revealed_view() {
        for(int i=0;i<height;i++){
            for(int j=0;j<width;j++){
                if(game.board.Px==j && game.board.Py==i){
                    System.out.print("[");
                }else{
                    System.out.print(" ");
                }
                System.out.print(game.board.getbombBoard(i,j));
                if(game.board.Px==j && game.board.Py==i){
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