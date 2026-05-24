package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
//not Review which is one review, reviews which is all the reiviews

public class ReviewsTest { 
    Review testReview1;
    Reviews testReviewset; 
    User u1;
    User u2;
    Book b1; 
    Book b2;

    @BeforeEach
    public void setUp() {
        u1 = new User("name", "pass");
        u2 = new User("name", "pass");
        b1 = new Book("title", "author", "genre", 50);
        b2 = new Book("title2", "author", "genre", 50);
        testReview1 = new Review(u1, b1, 1);
        testReviewset = new Reviews();
        u1.resetID();
    }

    @Test
    public void testConstructor() {
        assertTrue(testReviewset.getReviewsByUser(u1).isEmpty());
        assertTrue(testReviewset.getReviewsForBook(b1).isEmpty());
    }

    @Test
    public void testWriteReviewOnce() {
        assertTrue(testReviewset.writeReview(testReview1));
        assertEquals(testReview1, testReviewset.getReviewsByUser(u1).get(0));
        assertEquals(testReview1, testReviewset.getReviewsForBook(b1).get(0));
    }

    @Test
    public void testWriteReviewForSameBook() {
        assertTrue(testReviewset.writeReview(testReview1));

        Review testReview2 = new Review(u2, b1, 1);
        assertTrue(testReviewset.writeReview(testReview2));

        assertFalse(testReviewset.writeReview(testReview1));
        assertTrue(testReviewset.getReviewsForBook(b1).size() == 2);
        assertTrue(testReviewset.getReviewsByUser(u1).size() == 1);
    }
    
    @Test
    public void testWriteReviewForTwoBooks() {
        Review testReview2 = new Review(u1,b2,4);

        assertTrue(testReviewset.writeReview(testReview1));
        assertTrue(testReviewset.writeReview(testReview2));
        
        assertEquals(testReview1,testReviewset.getReviewsByUser(u1).get(0));
        assertEquals(testReview2,testReviewset.getReviewsByUser(u1).get(1));
    }
        

    @Test
    public void testGetReviewsByUser() {
        testReviewset.writeReview(testReview1);
        assertEquals(testReview1, testReviewset.getReviewsByUser(u1).get(0));

        assertTrue(testReviewset.getReviewsByUser(u2).isEmpty());

    }

    @Test
    public void testGetReviewsForBook() {
        testReviewset.writeReview(testReview1);
        assertEquals(testReview1, testReviewset.getReviewsForBook(b1).get(0));
        assertTrue(testReviewset.getReviewsForBook(b2).isEmpty());
    }

    @Test
    public void testToJson() {
        
        testReviewset.writeReview(testReview1);
        

        JSONObject jsonObject = testReviewset.toJson();

        assertEquals("Reviews", jsonObject.get("type"));
        JSONArray testJsonArray = jsonObject.getJSONArray("reviewsList");
        JSONObject testJsonReview = (JSONObject) testJsonArray.get(0);

        JSONObject book = (JSONObject) testJsonReview.get("Book");
        JSONObject user = (JSONObject) testJsonReview.get("User");

        assertEquals(testReview1.getBook().getTitle(), book.get("title"));
        assertEquals(testReview1.getUser().getUserID(), user.get("userId"));
        assertEquals(testReview1.getRating(), testJsonReview.getInt("rating"));
        assertEquals("", testJsonReview.get("writenReview"));
    }

}
