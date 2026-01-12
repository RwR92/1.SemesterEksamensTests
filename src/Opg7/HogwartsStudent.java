package Opg7;

public class HogwartsStudent implements Comparable<HogwartsStudent> {
    String firstName, lastName;
    House house;

    public HogwartsStudent(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public void setHouse(House house) {
        if(house == null){
            throw new IllegalArgumentException("Forkert hus: "+house);
        }
        this.house = house;
    }

    public int compareTo(HogwartsStudent other) {
        return this.lastName.compareTo(other.lastName);
    }
}

/*
Tider:
07-01 : 13,06
 */
