package model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ReviewTest {
    User testUser;
    Book testBook;
    Review testReview;

    @BeforeEach
    public void setUp() {
        testUser = new User("test", "password");
        testBook = new Book("title", "author", "fake", 200);

        testReview = new Review(testUser, testBook, 0);
        testUser.resetID();

    }

    @Test
    public void testConstructor() {
        assertEquals(testBook, testReview.getBook());
        assertEquals(testUser, testReview.getUser());
        assertEquals(0, testReview.getRating());
    }

    @Test
    public void testAddWrittenReviewCorrect() {
        String writenReview = "this book is very good I like it a lot.";

        assertTrue(testReview.addWrittenReview(writenReview));
        assertEquals(writenReview, testReview.getWrittenReview());
    }

    @Test
    public void testAddWrittenReviewEmpty() {
        String writenReview = "";

        assertFalse(testReview.addWrittenReview(writenReview));
        assertEquals(null, testReview.getWrittenReview());
    }

    @Test
    public void testAddWrittenReviewWhiteSpace() {
        String writenReview = "  ";

        assertFalse(testReview.addWrittenReview(writenReview));
        assertEquals(null, testReview.getWrittenReview());
    }

    @Test
    public void testAddWrittenReviewTooLong() {
        String writenReview = "";
        for (int i = 0; i < 110; i++) { 
            writenReview = writenReview + " word ";
        }

        assertFalse(testReview.addWrittenReview(writenReview));
        assertEquals(null, testReview.getWrittenReview());
    }

    @Test
    public void testSetRatingCorrect() {
        assertEquals(0, testReview.getRating());
        testReview.setRating(3);
        assertEquals(3, testReview.getRating());
    }

    @Test
    public void testSetRatingOutOfRange() {
        assertEquals(0, testReview.getRating());
        testReview.setRating(100);
        assertEquals(5, testReview.getRating());
        testReview.setRating(-100);
        assertEquals(0, testReview.getRating());
    }


    @Test
    public void testToJson() {
        JSONObject jsonObject = testReview.toJson();
        
        JSONObject book = (JSONObject) jsonObject.get("Book");
        JSONObject user = (JSONObject) jsonObject.get("User");

        assertEquals(testReview.getBook().getTitle(), book.get("title"));
        assertEquals(testReview.getUser().getUserID(), user.get("userId"));
        assertEquals(testReview.getRating(), jsonObject.getInt("rating"));
        assertEquals("", jsonObject.get("writenReview"));
    }
    
}
