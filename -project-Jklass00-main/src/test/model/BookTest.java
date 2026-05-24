package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BookTest {
    Book testBook;

    @BeforeEach
    void setUp() {
        testBook = new Book("title","author","genre",100);
    }

    @Test
    void testConstructor() {
        assertEquals("title",testBook.getTitle());
        assertEquals("author",testBook.getAuthor());
        assertEquals("genre",testBook.getGenre());
        assertEquals(100,testBook.getPageCount());
        assertTrue(testBook.getAvgRating() == 0);
    }

    @Test
    void testAddToAverageRatingOnce() {
        //the book should have no rating
        assertTrue(testBook.getAvgRating() == 0);

        //it should just work
        assertTrue(testBook.addToAverageRating(5));

        //And 5/1 = 5 so rating should be 5
        assertTrue(testBook.getAvgRating() == 5);
    }
    

    @Test
    void testAddToAverageRatingTwice() {
        //the book should have no rating
        assertTrue(testBook.getAvgRating() == 0);

        //it should just work
        assertTrue(testBook.addToAverageRating(5));
        assertTrue(testBook.addToAverageRating(1));

        //And 6/2 =3 so rating should be 3
        assertTrue(testBook.getAvgRating() == 3);
    }

    @Test
    void testAddToAverageRatingNegetive() {
        //the book should have no rating
        assertTrue(testBook.getAvgRating() == 0);

        //it should be false
        assertFalse(testBook.addToAverageRating(-1));

        //so the rating should stay 0
        assertTrue(testBook.getAvgRating() == 0);
    }

    @Test
    void testAddToAverageRatingTooBig() {
        //the book should have no rating
        assertTrue(testBook.getAvgRating() == 0);

        //it should be false
        assertFalse(testBook.addToAverageRating(100));

        //so it should stay at 0
        Double ratingItShouldBe = 0.0;
        assertEquals(ratingItShouldBe, testBook.getAvgRating());
    }

    @Test
    void testToJson() {
        testBook.addToAverageRating(2);
        JSONObject jsonTest = testBook.toJson();
        assertEquals(testBook.getTitle(),jsonTest.get("title").toString());
        assertEquals(testBook.getAuthor(),jsonTest.get("author").toString());
        assertEquals(testBook.getGenre(),jsonTest.get("genre").toString());
        assertEquals(testBook.getPageCount(),jsonTest.getInt("pageCount"));

        Double avgRatingFromJson  = jsonTest.getDouble("avgRating");
        assertEquals(testBook.getAvgRating(),avgRatingFromJson);

    }


    
    @Test
    void testOverridenToEquals() {
        User user = new User("not", "aBook",1,false);
        Book testBook2 = new Book("title","wrong","genre",100);
        Book testBook3 = new Book("wrong","author","genre",100);
        Book testBook4 = new Book("title","author","genre",100);

        assertFalse(testBook.equals(user));
        assertFalse(testBook.equals(null));
        assertFalse(testBook.equals(testBook2));
        assertFalse(testBook.equals(testBook3));

        assertTrue(testBook.equals(testBook));
        assertTrue(testBook.equals(testBook4));
    }

    @Test
    void testHashCode() {
        Book testBook2 = new Book("title","author","genre",100);
        assertEquals(testBook, testBook2);
        assertEquals(testBook.hashCode(),testBook2.hashCode());
        
    
    }

}
