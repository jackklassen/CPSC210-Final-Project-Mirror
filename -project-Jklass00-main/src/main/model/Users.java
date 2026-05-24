package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

// holds all the users for the app in an arraylist.
public class Users implements Writeable {

    List<User> usersList;


    //MODIFIES: this
    //EFFECT: creates a Users object with an empty List<User> activeUsers
    public Users() {
        usersList = new ArrayList<User>();
    }
    
    //Modifies: this 
    //EFFECT: adds a new user to the list of activeUsers. 
    //and returns true if succsessful, false if not.
    public Boolean addUser(User user) {
        if (!usersList.contains(user)) {
            usersList.add(user);
            EventLog.getInstance().logEvent(new Event("User: " + user.getUserID() + " added to users."));
            return true;
        }
        return false;
    }

    //EFFECT: returns list of all users of the program.
    public List<User> getAllUsers() {
        return usersList;
    }

    //Requires: Book book to be a book that exists in the library and
    // for at least 1 user in the progrma to have read it.
    //EFFECT: returns the list of all users who have read the Book book
    public List<User> getUsersWhoReadBook(Book book) {
        List<User> usersWhoReadBook = new ArrayList<User>();
        for (User u : usersList) {
            for (Book b : u.getReadBooks()) {
                if (b.equals(book)) {
                    usersWhoReadBook.add(u);
                }
            }
        }
        return usersWhoReadBook;  
    }


    //EFFECT: returns the user who has this specific name,
    //if no user existes returns null, if two users share a name returns the first
    public User getUserByName(String name) {
        for (User u : usersList) {
            if (u.getUserName().equals(name)) {
                return u;
            }
        }
        
        return null;
    }

    //EFFECT: returns user who has this specific ID
    public User getUserByID(int id) {
        for (User u : usersList) {
            if (u.getUserID() == id) {
                return u;
            }
        }
        
        return null;
    }

    //EFFECT: returns the largest id in the set of users.
    public int getMaxId() {
        int max = 0;
        for (User u : usersList) {
            if (u.getUserID() > max) {
                max = u.getUserID();
            }
        }
        return max;
    }

    //EFFECT: returns all the users in a clump as a json format.
    @Override
    public JSONObject toJson() {
        
        JSONObject json = new JSONObject();
        json.put("type","Users");
        json.put("usersList", usersToJson());
        return json;
    }


    //EFFECT: returns the user formated into a json array.
    public JSONArray usersToJson() {
        JSONArray jsonArray = new JSONArray();

        for (User u : usersList) {
            jsonArray.put(u.toJson());
        }
        return jsonArray;
    }
   

}
