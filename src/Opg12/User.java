package Opg12;

import java.util.Random;

public class User {
    String fullName, userID;
    Random random = new Random();

    public User(String fullName){
        this.fullName = fullName;
        createUserID();
    }

    public boolean validUserID(){
        return userID.matches("[a-z]{4}[\\d]{4}");
    }

    public void createUserID(){
        String[]name = fullName.split(" ");
        String firstName = name[0];
        String lastName = name[name.length-1];
        firstName = firstName.toLowerCase();
        lastName = lastName.toLowerCase();
        this.userID = firstName.substring(0,2)+lastName.substring(0,2)+random.nextInt(10)+random.nextInt(10)+random.nextInt(10)+random.nextInt(10);
    }

    public static void main(String[] args) {
        User u1 = new User("Rune Wulff Rosenkranz");
        System.out.println(u1.validUserID());
        System.out.println(u1.userID);
    }
}

/*
Tider:
07-01 : 09:21
 */

