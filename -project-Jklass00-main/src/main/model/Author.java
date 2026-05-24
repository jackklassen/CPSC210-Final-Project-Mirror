package model;

//represents the author having all the data user has.
public class Author extends User {
    
    //MODIFIES: this
    //EFFECT: create a new Author that extends the class user.
    public Author(String name, String password) {
        super(name, password);
        authorStatus = true;
    }

    //MODIFIES: this
    //EFFECT: Overloaded method that create a new Author that extends the class user.
    public Author(String name, String password,int id) {
        super(name, password,id,true);
    }
    
    //REQUIRES: Library liberary is intialized
    //Modifies: Library
    //EFFECTS: adds a book to Library library where title is String title, genre is String genre
    // the pagecount is int pageCount and the username of auther is the author name.
    //returns true if it works, false if it doesen't in accordance with Library addToLibaray method..
    public Boolean addToLibrary(Library library, String title, String genre, int pageCount) {
        Book bookToAdd = new Book(title, getUserName(), genre, pageCount);

        EventLog.getInstance().logEvent(new Event("Author: " + getUserName() + "ID: " 
                + getUserID() + " Added to Library book: " + title));

        return library.addToLibrary(bookToAdd);
    }

}
