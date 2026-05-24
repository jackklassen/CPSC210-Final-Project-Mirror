package model;

import java.util.ArrayList;
import java.util.List;

//represents a sysetem to recoment a book based on the specific user that called it.
public class Recomender {
    
    private User userSeekingRecomendation;

    //MODIFIES: this.
    //EFFECTS: initializes the recomender system with the user that called it.
    public Recomender(User user) {
        this.userSeekingRecomendation = user;
    }

    //EFFECT: returns the User that created the class.
    public User getUser() {
        return userSeekingRecomendation;
        
    }

    //EFFECT: when called with a book this produces a list of five books that users who read this book read.
    //so long as those users are not the user who called the recommender.
    public List<Book> recomendBasedOnBook(Book book, Users users) {
        List<Book> recomendedBooks = new ArrayList<>();

        for (User u : users.getUsersWhoReadBook(book)) {
            if (!u.equals(userSeekingRecomendation)) {
                for (Book b : u.getReadBooks()) {
                    if (!recomendedBooks.contains(b) && !b.equals(book)) { 
                        recomendedBooks.add(b);
                    }
                }
            }
        }
        return recomendedBooks;
    }

}
