package Opg1;

import java.util.ArrayList;

public class Tekst {
    ArrayList<String> tekstLinjer;

    public Tekst() {
        tekstLinjer = new ArrayList<>();
    }

    public void tilføj(String tekst) {
        tekstLinjer.add(tekst.toLowerCase());
    }

    public int findAntalUnikke(){
        ArrayList<String>unikke = new ArrayList<>();
        for(String s : tekstLinjer){
            if(!(unikke.contains(s))){
                unikke.add(s);
            }
        }
        return unikke.size();
    }

    public static void main(String[] args) {
        Tekst t1 = new Tekst();
        t1.tilføj("Abe");
        t1.tilføj("Abe");
        t1.tilføj("Båd");
        t1.tilføj("Ko");
        System.out.println(t1.findAntalUnikke());
    }
}

/*
Tider.
06-01 : 04:38
12-01 : 04:23
 */