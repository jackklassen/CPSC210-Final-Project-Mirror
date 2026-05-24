package model;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;

import org.junit.Test;

import persistence.JsonReader;
import persistence.JsonWriter;
//citation: working based on json serializtion demo: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

public class JsonWriterTest {
    
    @Test
    public void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/not\0gonna:work.json");
            writer.open();
            fail("IOException was expected and not recived.");
        } catch (Exception e) {
            // pass
        }
        
    }
        
    @Test
    public void testWriterEmptyLibrary() {
        try {
            Library emptyLibrary = new Library();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyLibrary.json");
            writer.open();
            writer.write(emptyLibrary);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyLibrary.json");
            emptyLibrary = reader.readLibrary();
            assertEquals(0, emptyLibrary.viewAllBooks().size());

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    public void testWriterNormalLibrary() {
        try {
            Library normalLibrary = new Library();
            Book oneBook = new Book("Into to JSON", "O'Reilly", "Technical", 360);
            oneBook.addToAverageRating(3);

            normalLibrary.addToLibrary(oneBook);


            JsonWriter writer = new JsonWriter("./data/testWriterNormalLibrary.json");
            writer.open();
            writer.write(normalLibrary);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterNormalLibrary.json");
            normalLibrary = reader.readLibrary();
            assertEquals(1, normalLibrary.viewAllBooks().size());
            assertEquals(oneBook.getTitle(), normalLibrary.viewAllBooks().get(0).getTitle());
            assertEquals(oneBook.getAuthor(), normalLibrary.viewAllBooks().get(0).getAuthor());
            
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    public void testWriterEmptyUsers() {
        try {
            Users emptyUsers = new Users();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyUsers.json");
            writer.open();
            writer.write(emptyUsers);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyUsers.json");
            emptyUsers = reader.readUsers();
            assertEquals(0, emptyUsers.getAllUsers().size());
            
            User user = new User("name", "pass");
            assertEquals(0, user.getUserID());
            user.resetID();

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    public void testWriterNormalUsers() {
        try {
            Users normalUsers = new Users();
            User user = new User("name", "password",0,false);
            Book oneBook = new Book("Into to JSON", "O'Reilly", "Technical", 360);
            user.readBook(oneBook);

            normalUsers.addUser(user);
            user.resetID();


            JsonWriter writer = new JsonWriter("./data/testWriterNormalUsers.json");
            writer.open();
            writer.write(normalUsers);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterNormalUsers.json");
            normalUsers = reader.readUsers();
            user.resetID();
            assertEquals(1, normalUsers.getAllUsers().size());
            assertEquals(user.getUserName(), normalUsers.getAllUsers().get(0).getUserName());
            assertEquals(user.getUserID(), normalUsers.getAllUsers().get(0).getUserID());
            assertEquals(user.isAuthor(),  normalUsers.getAllUsers().get(0).isAuthor());
            assertTrue(normalUsers.getAllUsers().get(0).checkPassword("password"));
            
            
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }




    @Test
    public void testWriterNormalReview() {
        try {
            
            Reviews normalReviews = new Reviews();
            Book oneBook = new Book("Into to JSON", "O'Reilly", "Technical", 360);
            User user = new User("name", "password");
            Review review = new Review(user, oneBook, 3);
            
            

            normalReviews.writeReview(review);
            JsonWriter writer = new JsonWriter("./data/testWriterNormalReviews.json");
            writer.open();
            writer.write(normalReviews);
            writer.close();

            user.resetID();
            JsonReader reader = new JsonReader("./data/testWriterNormalReviews.json");

            Reviews otherReview = reader.readReviews();

            assertEquals(1, otherReview.getReviewsForBook(oneBook).size());


            assertEquals(oneBook.getTitle(), otherReview.getReviewsForBook(oneBook).get(0).getBook().getTitle());
            assertEquals(user.getUserName(), otherReview.getReviewsForBook(oneBook).get(0).getUser().getUserName());
            assertEquals(3, otherReview.getReviewsForBook(oneBook).get(0).getRating());


            
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }


}
