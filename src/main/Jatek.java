package main;

import java.util.Scanner;

public class Jatek {
    //itt döntjük el hány csigánk van, hol a cél, és hány kör fut le.
    public void start() {
        int db = 3;
        Scanner sc = new Scanner(System.in);
        System.out.print("Melyik csigára tippelsz? (0: Piros, 1: kék, 2: zöld)");
        int tippeltIndex = sc.nextInt();
        sc.close();
        Csiga[] csigak = new Csiga[db];
        for (int i = 0; i < db; i++) {
            Csiga cs = new Csiga();
            csigak[i] = cs;
        }
        CsigaVersenyJatek jatek = new CsigaVersenyJatek(10,csigak,tippeltIndex);
        jatek.start();
    }
}
