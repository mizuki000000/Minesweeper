import java.util.Random;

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
    public void setting() {
        System.out.println("setting");
        int x,y;
        Random random = new Random();
        for(int i=0;i<Boms;i++){
           do{
                x=random.nextInt(width);
                y=random.nextInt(height);
           }while(this.bombBoard[y][x]==9);
            this.bombBoard[y][x]=9;
        }
    }
    private void searchclean(){
          
        for(int j=0;j<height;j++){
            for(int i=0;i<width;i++){
                if(bombBoard[j][i]<9){
                    bombBoard[j][i]=0;
                }
                
            }
        }
    }
    public void bombSearch(){
        searchclean();
        System.out.println("search");
        for(int j=0;j<height;j++){
            for(int i=0;i<width;i++){
                if(bombBoard[j][i]==9){
                    for(int x=-1;x<=1;x++){
                        if(0<=i+x && i+x<=width && bombBoard[j][i+x]<9){
                            bombBoard[j][i+x]++;
                        }
                    }
                    for(int y=-1;y<=1;y++){
                        if(0<=j+y && j+y<=height && bombBoard[j+y][i]<9){
                            bombBoard[j+y][i]++;
                        }
                    }   
                }
            }
        }
    }
    public void scan() {
        System.out.println("scan");
    }
    public void open() {
        System.out.println("open");
        if(revealedBoard[Py][Px]==0 &&flagBoard[Py][Px]==0){
            revealedBoard[Py][Px]=1;
        }
    } 
    public void flag(){
        if(flag==false){
            return;
        }
        System.out.println("flag");
        if(flagBoard[Py][Px]==0){
            flagBoard[Py][Px]=1;
        }else{
            flagBoard[Py][Px]=0;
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