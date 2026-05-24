package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

//represents each book of the app having a title, author, genre, page-count(int), 
//an private total ranking and an avergage ranking.
public class Book implements Writeable {

    private String title;
    private String author;
    private String genre;
    private int pageCount;
    private List<Integer> totalRatings; //record every rating
    private Double avgRating; //just a mean


    //MODIFIES: this
    //EFFECT: creates a new book with a title,author,genre, and page count, and an average rating of 0.
    public Book(String title, String author, String genre, int pageCount) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.pageCount = pageCount;
        avgRating = 0.0;
        totalRatings = new ArrayList<Integer>();
        
    }

    //REQUIRES: Rating is 0 to 5 
    //MODIFIFES: this
    //EFFECTS: adds a new rating to the average rating of the book
    //Returns true if rating was added correct and false otherwise.
    public Boolean addToAverageRating(int rating) {
        if (rating >= 0 && rating < 6) {
            totalRatings.add(rating);
            avgRating = 0.0;
            for (int r : totalRatings) {
                avgRating += r;
            }
            avgRating = avgRating / totalRatings.size();
            EventLog.getInstance().logEvent(new Event("Added to AvgRating of " + this.getTitle()));
            return true;
        }
        return false;
    }

    //EFFECT: returns the average rating of the book
    public Double getAvgRating() {
        return avgRating;
    }

    //returns title of the book
    public String getTitle() {
        return title;
    }

    //EFFECT returns author of the book
    public String getAuthor() {
        return author;
    }

    //EFFECT: returns genre of the book
    public String getGenre() {
        return genre;
    }
    
    //returns the page count of the book
    public int getPageCount() {
        return pageCount;
    }

    //EFFECT: creatates a Json Object that represents this book
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("title", title);
        json.put("author", author);
        json.put("genre",genre);
        json.put("pageCount", pageCount);
        json.put("totalRatings", getTotalRatingsJson()); 
        json.put("avgRating", avgRating);
        return json;
    }

    //EFFECT: returns an array of all ratings
    private JSONArray getTotalRatingsJson() {
        JSONArray jsonArray = new JSONArray();

        for (int rating : totalRatings) {
            jsonArray.put(rating);
        }
        return jsonArray;
    }


    //EFFECT: returns the hashCode of a book
    @Override
    public int hashCode() {
        int result = 0;
        result = title.hashCode();
        result = result + author.hashCode();

        return result;
    }


    //EFFECT: returns true if its compared with a book object that shares its author and title.
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Book book = (Book) o;

        if (!title.equals(book.title)) {
            return false;
        }

        return author.equals(book.getAuthor());
    }

}
