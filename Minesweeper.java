public class Minesweeper{
     public void main(String[] args){
        Board board = new Board();
        Game game = new Game();

        boolean finish=false;
        //テスト用
        Settings settings = new Settings();
        boolean cover =settings.isTestCover();
        boolean terminal =settings.isTestTerminal();
        board.setting();
        while(finish==false){
            if(terminal==true){
                if(cover==true){
                    board.terminal_revealed_view();
                }else{
                    board.terminal_view();
                }
                board.terminal_scan();
            }else{
                board.view();
                board.scan();
            }
            board.open();
            finish=game.isFinish();
            System.out.println("roop");
        }
    }
}