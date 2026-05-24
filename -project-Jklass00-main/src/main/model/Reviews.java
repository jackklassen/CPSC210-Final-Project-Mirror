package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

//holds all the reviews in a list.
public class Reviews implements Writeable {
    List<Review> reviewsList;

    
    //MODIFIES: this
    //EFFECT: initializies the set of all Reviews and sets up the list as emptu
    public Reviews() {
        reviewsList = new ArrayList<Review>();
    }

    //REQUIRES: Review has user,book,and rating.
    //Modfies: This
    //Effects: puts a review the reviews list, 
    //if user alreay wrote a review review for the book don't insert the review and return false
    public Boolean writeReview(Review review) {
        for (Review r : reviewsList) {
            if (r.getUser().getUserID() == review.getUser().getUserID() && r.getBook().equals(review.getBook())) {
                return false;
            }
        }
        EventLog.getInstance().logEvent(new Event("A review by " + review.getUser().getUserID() 
                + " for " + review.getBook().getTitle() + " was added to the list of reviews."));

        reviewsList.add(review);
        return true;
    }

    //REQUIRES: book has at least 1 review
    //EFFECTS: returns a list of reviews of this specific book if non-exist return an empty list.
    public List<Review> getReviewsForBook(Book book) {
        List<Review> reviewsForBooks = new ArrayList<Review>();
        for (Review r : reviewsList) {
            if (r.getBook().equals(book)) {
                reviewsForBooks.add(r);
            }
        }
        EventLog.getInstance().logEvent(new Event("Reviews for: " + book.getTitle() 
                + " were requested"));
        return reviewsForBooks;
    }

    //REQUIRES: User has reviewed at least 1 book
    //EFFECTS: returns a list of reviews by User user. if non-exist return and empty list.
    public List<Review> getReviewsByUser(User user) {
        List<Review> reviewsByUser = new ArrayList<Review>();
        for (Review r : reviewsList) {
            if (r.getUser().getUserID() == user.getUserID()) { 
                reviewsByUser.add(r);
            }
        }
        EventLog.getInstance().logEvent(new Event("Reviews by: " + user.getUserName() 
                + " were requested"));
        return reviewsByUser;
    }

    //returns the reviews as a json file
    @Override
    public JSONObject toJson() {
        
        JSONObject json = new JSONObject();
        json.put("type","Reviews");
        json.put("reviewsList", reviewsToJson());
        return json;
    }


    //EFFECT: returns the books formated into a json array.
    public JSONArray reviewsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Review r : reviewsList) {
            jsonArray.put(r.toJson());
        }
        return jsonArray;
    }

}
