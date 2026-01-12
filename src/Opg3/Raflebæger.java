package Opg3;

import java.util.ArrayList;
import java.util.Random;

public class Raflebæger {
    int antalTerninger;
    ArrayList<Integer> antalØjne;
    Random random = new Random();

    public Raflebæger(int antalTerninger) {
        this.antalTerninger = antalTerninger;
        antalØjne = new ArrayList<>();
    }

    public int ryst() {
        antalØjne.clear();
        int sum = 0;
        for (int i = 1; i <= antalTerninger; i++) {
            int slag = random.nextInt(6) + 1;
            antalØjne.add(slag);
            sum += slag;
        }
        return sum;
    }

    public ArrayList<Integer> se() {
        return antalØjne;
    }

    public static void main(String[] args) {
        Raflebæger r1 = new Raflebæger(2);
        System.out.println(r1.ryst());
        System.out.println(r1.se());
    }
}

/*
Tider:
06-01 : 08:23
12-01 : 06:29
 */