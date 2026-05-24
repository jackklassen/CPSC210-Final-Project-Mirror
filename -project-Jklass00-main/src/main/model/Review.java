package model;

import org.json.JSONObject;

import persistence.Writeable;

//represents an individual review for a book, has a user who wrote it, 
//the book its in refrance to, the rating(1 to 5 inclusive) 
//and an optional writenReview (between 1 and 100 words.)
public class Review implements Writeable {

    private User user;
    private Book book; 
    private int rating;
    private String writenReview;

    //REQUIRES: int rating is positive and <= 5
    //Modifies: this, Book
    //EFFECT: creates a new review for a book with a rating. if rating excedes 5, 
    //it is set to 5. if it is below 0 it is set to 0
    public Review(User user, Book book, int rating) { //maybe down the pipe let users be null
        this.user = user;
        this.book = book;
        setRating(rating); //only need to handle this right once
        writenReview = "";
        
    }


    //REQUIRES: String reveiw < 100 words
    //MODIFIES: this
    //EFFECT: adds a written compnenet to the reveis. return true if review was added
    //retrurn false if review was not added
    public Boolean addWrittenReview(String review) {
        int wordcount = review.split("\\s").length;

        if (wordcount < 100 && !review.isBlank()) {
            writenReview = review;
            EventLog.getInstance().logEvent(new Event("Review by " + user.getUserID() + " for " 
                    + book.getTitle() + " had a longer review added to it."));
            return true;
        } else {
            return false;
        }
    }

    //REQUIRES: int rating is positive and <= 5
    //MODIFIES: this, Book
    //EFFECT: changes the rating of the book. if rating excedes 5, 
    //it is set to 5. if it is below 0 it is set to 0
    public void setRating(int rating) {
        if (rating > 5) {
            this.rating = 5;
        } else if (rating < 0) {
            this.rating = 0;
        } else {
            book.addToAverageRating(rating);
            this.rating = rating;
        } 
        EventLog.getInstance().logEvent(new Event("Review by " + user.getUserID() + " for " 
                    + book.getTitle() + " rating set to: " + this.rating));

    }

    //EFFECT: returns the book the review is about
    public Book getBook() {
        return book;
    }

    //EFFECT: returns the user who gave the rating.
    public User getUser() {
        return user;
    }

    //EFFECT: returns the rating
    public int getRating() {
        return rating;
    }

    //REQUIRES: writenReview is not ""
    //EFFECT: returns the written review if it exists. otherwise return null
    public String getWrittenReview() {
        if (!writenReview.isBlank()) {
            return writenReview;
        } 
        return null;   
    }


    //EFFECT: returns a review turned to a json file.
    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();

        jsonObject.put("rating", rating);
        jsonObject.put("writenReview", writenReview);
        jsonObject.put("User", user.toJson());
        jsonObject.put("Book", book.toJson());

        return jsonObject;
    }

}
