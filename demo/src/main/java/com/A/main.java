package com.А_даалгавар;

public class main {
    public static void main(String[] args){
        MartialArt art1= MartialArt.getInstance();
        art1.setMove("Jump kick on the shoulder");
        art1.setCombo(1);
        art1.setArm(false);
        art1.setRestrictedMove("Tohoi");
        System.out.println(art1);

        MartialArt art2=MartialArt.getInstance();
        art2.setMove("Right hand on the core");
        art2.setCombo(4);
        art2.setArm(true);
        art2.setRestrictedMove("Kick");
        System.out.println(art2);

    }
}
