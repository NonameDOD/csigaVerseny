package main;

import java.util.Random;

public class Csiga {
    private Random RND = new Random();
    private int tav;

    public Csiga() {
        this.tav = 0;
    }
    
    //0-3 egység 
    public void megy() {
       int megy = RND.nextInt(0,4);
       tav += megy;
    }
    
    public void megy(int lepMax) {
       int megy = RND.nextInt(1,lepMax+1);
       tav += megy;
    }

    public int getTav() {
        return tav;
    }
}
