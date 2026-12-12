public class Settings{
    private int Board_width=5;
    private int Board_height=5;
    private int Boms=2;
    private boolean cover=true;
    private boolean terminal=false;
    public void isTerminal(boolean is){
        terminal=is;
    }
    public void isCover(boolean is){
        cover=is;
    }
    public int getWidth(){
        return Board_width;
    }
    public int getHeight(){
        return Board_height;
    }
    public int getBoms(){
        return Boms;
    }
    public boolean isTestCover(){
        return cover;
    }
    public boolean isTestTerminal(){
        return terminal;
    }
}
