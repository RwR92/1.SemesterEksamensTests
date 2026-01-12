package Opg2;

import java.time.LocalDateTime;

public class Film {
    String filmTitel;
    int udgivelsesÅr;
    Producer producer;

    public Film(String filmTitel,int udgivelsesÅr){
        this.filmTitel = filmTitel;
        this.udgivelsesÅr = udgivelsesÅr;
    }

    public Film(String filmTitel){
        this.filmTitel = filmTitel;
        udgivelsesÅr = LocalDateTime.now().getYear();
    }

    public void setProducer(Producer producer){
        this.producer = producer;
    }
}

/*
Tider:
06-01 : 03:37
12-01 : 03:47
 */