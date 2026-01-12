package Opg9;

import java.util.ArrayList;

public class Users {
    static int userID = 1;
    ArrayList<User> users;

    public Users(){
        users = new ArrayList<>();
    }

    public void createUser(String userName,Role role){
        User user = new User(userName,role,userID);
        users.add(user);
        userID++;
    }

    public ArrayList<User> getUserByRole(Role role){
        ArrayList<User>roleList=new ArrayList<>();

        for(User u : users){
            if(u.role == role){
                roleList.add(u);
            }
        }

        return roleList;
    }

    public static void main (String[]args){
        Users users = new Users();
        users.createUser("Alice", Role.Editor);
        users.createUser("Bob", Role.Editor);
        users.createUser("Charlie", Role.Reader);
        users.createUser("Diana", Role.Editor);

        System.out.println("Editors:");
        for(User user : users.getUserByRole(Role.Editor)){
            System.out.println("Username: "+user.userName +
                    " UserID: "+user.userID +
                    " Role: "+user.role);
        }
    }
}




