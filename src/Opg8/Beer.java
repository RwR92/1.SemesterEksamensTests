package Opg8;

import java.util.ArrayList;

public class Beer {
    String name;
    double alcoholPercentage, price;

    public Beer(String name,double alcoholPercentage,double price){
        this.name = name;
        setAlcoholPercentage(alcoholPercentage);
        setPrice(price);
    }

    public void setAlcoholPercentage(double alcoholPercentage){
        if(alcoholPercentage>100 || alcoholPercentage<0){
            throw new IllegalArgumentException("Ugyldig alkohol procent: "+alcoholPercentage);
        }
        this.alcoholPercentage=alcoholPercentage;
    }
    public void setPrice(double price){
        if(price<0){
            throw new IllegalArgumentException("Prisen kan ikke være negativ: "+price);
        }
        this.price = price;
    }

    public static void main (String[]arg){
        ArrayList<Beer> beerList = new ArrayList<>();
        double sum =0;
        for(Beer b : beerList){
            sum += b.price;
        }
        sum = sum/beerList.size();
        System.out.println("Gennemsnittet af listen af øl er :"+sum);
    }
}

/*
Tider:
07-01 : 12,02
 */
