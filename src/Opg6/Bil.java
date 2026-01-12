package Opg6;

public class Bil {
    Trailer trailer;
    double weight;

    public Bil (double weight){
        this.weight = weight;
    }

    public void setTrailer(Trailer t){
        if(t!= null && this.weight+t.weight>3500){
            throw new IllegalArgumentException("Trailer og bil er for tungt");
        }
        this.trailer = t;
    }


    public double getWeight(){
        if(trailer == null){
            return this.weight;
        }
        return this.weight+trailer.weight;
    }
}

/*
Tider:
07-01 : 13:50
12-01 : 09:17
 */