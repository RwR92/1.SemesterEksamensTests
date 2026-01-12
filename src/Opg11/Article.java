package Opg11;

import java.util.ArrayList;

public class Article {
    String heading, body, author;

    public Article(String heading, String body, String author) {
        this.heading = heading;
        this.body = body;
        this.author = author;
    }

    public String getLongestWord() {
        String udenTegn = body.replaceAll("\\p{Punct}", "");
        String longestWord = "";
        String[] ord = udenTegn.split(" ");

        for (String s : ord) {
            if (s.length() > longestWord.length()) {
                longestWord = s;
            }
        }

        return longestWord;
    }

    public ArrayList<String> getWords() {
        ArrayList<String> ord = new ArrayList<>();
        String udenTegn = body.replaceAll("\\p{Punct}", "");
        udenTegn = udenTegn.toLowerCase();
        String[] bodyWords = udenTegn.split(" ");
        for (String s : bodyWords) {
            if (!ord.contains(s)) {
                ord.add(s);
            }
        }
        return ord;
    }

    public static void main(String[] args) {
        Article a = new Article("Overskrift", "Dette er en længere tekst med mange ord ord, som bruges til at teste klassen.", "Forfatter");

        System.out.println(a.getLongestWord());
        System.out.println(a.getWords());
    }
}

/*
Tider:
07-01 : 15,37
 */
