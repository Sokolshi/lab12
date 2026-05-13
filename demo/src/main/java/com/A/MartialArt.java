package com.А_даалгавар;

public class MartialArt{
    
    private static MartialArt single_instance = null;
    public String move;
    public int combo;
    public boolean arm;
    public String restrictedMove;
    private MartialArt(){
        this.move=null;
        this.combo=0;
        this.arm=true;
        this.restrictedMove=null;
    }
    public String getMove(){
        return move;
    }
    
    public int getCombo() {
        return combo;
    }
    public boolean isArm() {
        return arm;
    }
    public String getRestrictedMove() {
        return restrictedMove;
    }
    
    public void setMove(String move) {
        this.move = move;
    }
    public void setCombo(int combo) {
        if(combo<0){
            throw new IllegalArgumentException(restrictedMove + "too oruulsn bn. Combonii too surug baij bolohgui!");
        }
        this.combo = combo;
    }
    public void setArm(boolean arm) {
        this.arm = arm;
    }
    public void setRestrictedMove(String restrictedMove) {
        this.restrictedMove = restrictedMove;
    }

    public static synchronized MartialArt getInstance(){
        if(single_instance==null){
            single_instance=new MartialArt();
    //if блок зөвхөн instance үүсгэх үүрэгтэй 
        }// буцаах үүрэгтэй биш
        return single_instance;
    }


        
    public String toString(){
        return "Martial art: "+ "\nMoves: "+ move +"\nCombo: "+
        combo+"\nUsing Arm: "+ arm +"\nRestricted moves: "+restrictedMove ;
    }
        
        
}
