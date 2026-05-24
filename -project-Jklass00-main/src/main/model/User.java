package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

//represents an individual user with a userId, currentId (static so that every user gets a unique one), a user name, 
//a private password that can only be publicly checked against, a list of books the user has read and a boolean that
//determines if the user is an author. 
public class User implements Writeable {

    private int userId;
    private static int currentId = 0;
    private String userName;
    private String password;
    private List<Book> readBooks;
    protected Boolean authorStatus;
    

    //MODIFIES: this 
    //EFFECT: creates a new user with the String userName, String password, an empty list of read books and 
    //an ID, also increments the most recent ID for the next user to use.
    public User(String name, String password) {
        this.userName = name;
        this.password = password;
        userId = currentId;
        currentId++;
        readBooks = new ArrayList<Book>();
        authorStatus = false;
    }

    //MODIFIES: this 
    //EFFECT: An overloaded constructor to 
    //creates a new user with the String userName, String password, an empty list of read books and 
    //an ID, and author status, does nothing to the static currentId that is shared by all users.
    public User(String name, String password, int id, Boolean authorStatus) {
        this.userName = name;
        this.password = password;
        this.userId = id;
        readBooks = new ArrayList<Book>();
        this.authorStatus = authorStatus;
    }
    
    //EFFECTS: returns true if the correct password was sent to user, not case sensetive
    //returns false otherwise.
    public Boolean checkPassword(String passwordAttempt) {
        if (password.toLowerCase().equals(passwordAttempt.toLowerCase())) {
            EventLog.getInstance().logEvent(new Event("User: " + this.getUserID() 
                    + " attempt to log in was successful"));
            return true;
        } else {
            EventLog.getInstance().logEvent(new Event("User: " + this.getUserID() 
                    + " attempt to log in was unsuccessful"));
            return false;
        }
    }

    //EFFECT: returns the list of books the user has read,
    // list is empty if no books have been read
    public List<Book> getReadBooks() {
        return readBooks;
    }

    //REQUIRES: Book book not already in List<Book> readBooks.
    //MODIFIES: this 
    //EFFECT: returns true if Book book is not already present in the readBooks list and 
    //is added here and and false there is any issue.
    public Boolean readBook(Book book) {
        if (!readBooks.contains(book)) {
            readBooks.add(book);
            EventLog.getInstance().logEvent(new Event("The book " + book.getTitle() 
                    + " was read by " + this.getUserID()));
            return true;
        }
        return false;
    }


    //normal field getters and setters


    //EFFECT: returns user name.
    public String getUserName() {
        return userName;
    }

    //EFFECT: returns password.
    public String getPassword() {
        return password;
    }

    //Requires: String name not empty nor just whitepsace
    //Modifies: this.
    //EFFECT: sets user name to new String name returns true if name was changed, 
    //if String name was wrong form or same as original return false 
    public Boolean setUserName(String name) {
        if (!name.isBlank() && !this.userName.equals(name)) {
            userName = name;
            EventLog.getInstance().logEvent(new Event("User: " + this.userId 
                    + "changed user name to " + name));
            return true;
            
        }
        return false;
    }

    //EFFECT: returns userID.
    public int getUserID() {
        return userId;
    }

     //MODIFIES: this
     //EFFECT: resets the list of ID's for the sake of testing
    public void resetID() {
        currentId = 0;
        EventLog.getInstance().logEvent(new Event("User: " + this.userId + " reset list of ID's."));
    }

     //EFFECT: returns if the user is an author or not
    public Boolean isAuthor() {
        return authorStatus;
    }

    //newId is an int and isn't current id.
    //MODIFIES: user class.
    //EFFECT: sets the static current Id to whateer newId is so that new users can be given properId's
    public void setCurrentId(int newId) {
        User.currentId = newId;
        EventLog.getInstance().logEvent(new Event("User Id set to: " + newId));
    }


    //EFFECT: returns a json object of this users Id, username and password, list of books read and status as an author
    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("username", userName);
        jsonObject.put("password", password);
        jsonObject.put("userId", userId);
        jsonObject.put("authorStatus",authorStatus);
        jsonObject.put("readBooks",readBooksToJson());


        return jsonObject;
    }

    //EFFECT: returns a JsonArray of the the books the user has read.
    private JSONArray readBooksToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Book b : readBooks) { 
            jsonArray.put(b.toJson()); 
        }
        return jsonArray;
    }
        


}