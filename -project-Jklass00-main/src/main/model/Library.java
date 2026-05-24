package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

//a class that holds the library of books in an Arraylist.
public class Library implements Writeable {


    private static List<Book> libraryList;

    //MODIFIES: this
    //EFFECT: creates a new Library with an empty list of books
    public Library() {
        libraryList = new ArrayList<Book>();
    }

    //MODIFIES: This
    //adds a Book book to the list of Books in the Library, 
    //if the book is the same as one already added it returns false
    public Boolean addToLibrary(Book book) {
        for (Book b : libraryList) {
            if (book.equals(b)) {
                return false;
            }
        }
        EventLog.getInstance().logEvent(new Event("Book: " + book.getTitle() 
                + " by " + book.getAuthor() + " added to a library."));
        libraryList.add(book);
        return true;
    }

    //EFFECT: returns a list of books that have the title searched for
    public List<Book> searchByTitle(String title) {
        List<Book> booksByTitle = new ArrayList<Book>();
        for (Book b : libraryList) {

            if (b.getTitle().toLowerCase().equals(title.toLowerCase())) {
                booksByTitle.add(b);
            }
        }
        return booksByTitle;
    }

     //EFFECT: the exact book searched for based on Books overridden equals method.
    public Book getExactBook(Book book) {
        for (Book b : libraryList) {
            if (b.equals(book)) {
                return b;
            }
        }
        return null;
    }
    
    //EFFECT: returns a list of books that have the same genre as String genre
    public List<Book> searchByGenre(String genre) {
        List<Book> booksByGenre = new ArrayList<Book>();
        for (Book b : libraryList) {
            if (b.getGenre().toLowerCase().equals(genre.toLowerCase())) {
                booksByGenre.add(b);
            }
        }
        return booksByGenre;
    }

    //EFFECT: returns a list of books that have the author String author.
    public List<Book> searchByAuthor(String author) {
        List<Book> booksByAuthor = new ArrayList<Book>();
        for (Book b : libraryList) {
            if (b.getAuthor().toLowerCase().equals(author.toLowerCase())) {
                booksByAuthor.add(b);
            }
        }
        return booksByAuthor;
    }

    //EFFECT: returns a list of all the books stored in the library
    public List<Book> viewAllBooks() {
        return libraryList;
    }

    //EFFECT: refreshes the library for the purpose of testing the class
    public void resetLibrary() {
        libraryList = new ArrayList<Book>();
        EventLog.getInstance().logEvent(new Event("Library was reset."));
        
    }

    //EFFECT: Returns a jsonified version of this object with all the books also jsonified.
    @Override
    public JSONObject toJson() {
        
        JSONObject json = new JSONObject();
        json.put("type","library");
        json.put("libraryList", booksToJson());
        return json;
    }


    //EFFECT: returns the books formated into a json array.
    public JSONArray booksToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Book b : libraryList) {
            jsonArray.put(b.toJson());
        }
        return jsonArray;
    }
}
