public class Minesweeper{
    public final boolean test=true;
    public void main(String[] args){
        Test test = new Test();
        Game game = new Game();
        Settings settings = new Settings();
        if(test==true){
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
    }
}
