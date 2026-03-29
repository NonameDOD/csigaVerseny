package main;

import java.util.Random;

public class CsigaVersenyJatek {

    private Random RND = new Random();
    private int kor;
    private int tippeltIndex;
    private Csiga[] csigaLista; //indexek: 0: piros, 1: kék, 2: zöld, 2+ "default" 
    private String[] csigaMegjelenit;

    public CsigaVersenyJatek(int kor, Csiga[] csigaLista, int tippeltIndex) {
        this.kor = kor;
        this.tippeltIndex = tippeltIndex;
        this.csigaLista = csigaLista;
        this.csigaMegjelenit = new String[csigaLista.length];
        //csigamegjelenit inicializálása
        for (int i = 0; i < csigaMegjelenit.length; i++) {
            if (i > 2) {
                csigaMegjelenit[i] = "default: ";
            } else if (i == 2) {
                csigaMegjelenit[i] = "Zöld: ";
            } else if (i == 1) {
                csigaMegjelenit[i] = "Kék: ";
            } else if (i == 0) {
                csigaMegjelenit[i] = "Piros: ";
            }
        }
    }

    public void start() {
        int maxLepes = 6;
        int esely = 2; // 1 egész = 10% esély, (10 = 100%) 
        /*  Gyorsítás logika: 
            1-10-ig generálunk egy számot, ha a szám <= esély akkor a csiga gyorsított lesz*/
        for (int i = 0; i < kor; i++) {
            boolean volt = false;
            for (int j = 0; j < csigaLista.length; j++) {
                int szam = RND.nextInt(1, 11);
                if (!volt) {
                    //ha gyorsított a csiga akkor túlterhelve léptetjük.
                    if (szam <= esely) {
                        leptet(j, maxLepes, "=");
                        volt = true;
                    } else {
                        leptet(j, maxLepes, "-");
                    }
                    //ha nem gyorsított a csiga akkor simán hívjuk a megy-et.
                } else {
                    leptet(j, maxLepes, "-");
                }
            }
        }
        kiiras();
        csigaTipp();
    }

    private void kiiras() {
        for (int i = 0; i < csigaMegjelenit.length; i++) {
            System.out.println(csigaMegjelenit[i]);
        }
    }

    private int nyertes() {
        int hossz = csigaLista.length;
        //csigalistából csigatávokat tároljuk el, hogy megkapjuk a legnagyobbat. 
        int[] csigaTav = new int[hossz];
        for (int i = 0; i < hossz; i++) {
            csigaTav[i] = csigaLista[i].getTav();
        }
        int maxIndex = 0;
        for (int i = 1; i < hossz; i++) {
            if (csigaTav[i] > csigaTav[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    private void csigaTipp() {
        if (tippeltIndex == nyertes()) {
            System.out.println("Jól tippeltél!");
        } else {
            System.out.println("Rosszul tippeltél!");
        }
    }

    private void leptet(int j, int maxLepes, String jel) {
        int kezTav = csigaLista[j].getTav();
        csigaLista[j].megy(maxLepes + 1);
        int vegTav = csigaLista[j].getTav();
        int megjelenitDB = vegTav - kezTav; // 
        if (megjelenitDB != 0) {
            for (int k = 0; k < megjelenitDB; k++) {
                csigaMegjelenit[j] += jel;
            }
        }
    }
}
