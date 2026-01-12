package Opg4;

import java.util.ArrayList;

public class Keyword {
    String word, definition;
    ArrayList<Keyword> seeAlso = new ArrayList<>();

    public Keyword(String word, String definition) {
        this.word = word;
        this.definition = definition;
    }

    public boolean matches(String ord) {
        if (word.equals(ord)) {
            return true;
        } else return false;
    }

    public String toString() {
        return word;
    }
}

/*
Tider:
06-01 : 06:04
12-01 : 07:31
 */


