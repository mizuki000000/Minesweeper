public class Minesweeper{
   
    public void main(String[] args){
        Test test = new Test();
        Game game = new Game();
        Settings settings = new Settings();

        final boolean testrun=true;
        if(testrun==true){
            settings.isTerminal(true);
            settings.isCover(false);
            test.start();
        }else{
            game.start();
        }

    }
}
/*
Main
setting
test
game
board,view
*/