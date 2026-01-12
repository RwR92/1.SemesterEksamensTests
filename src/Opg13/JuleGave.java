package Opg13;

import java.util.Random;

public class JuleGave {
    Random random = new Random();
    boolean isSoft,isRectangular,doesRattle;

    public JuleGave(){
        isSoft = random.nextBoolean();
        isRectangular = random.nextBoolean();
        doesRattle = random.nextBoolean();
    }

    public boolean couldBeLego(){
        return !isSoft&&isRectangular&&doesRattle;
    }
}

/*
Tider:
08-01 : 03:28
12-01 : 03:02
 */
