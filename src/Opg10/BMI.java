package Opg10;

public class BMI {
    double height,weight;
    double bmi;

    public BMI(double height, double weight){
        this.height = height;
        this.weight = weight;
        bmi = calculateBMI();
    }
    public double calculateBMI(){
        double sum;
        sum = weight/height;
        return sum;
    }
    public boolean isUnderWeight(){
        return calculateBMI()<18.5;
    }
    public boolean isOverWeight(){
        return calculateBMI()>25;
    }
    public boolean isNormalWeight(){
        return calculateBMI()>18.5 && calculateBMI()<25;
    }
}

/*
Tider:
07-01 : 05:11
 */
