package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;

import org.json.JSONObject;
import org.junit.Test;
//citation: working based on json serializtion demo: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import persistence.JsonReader;

public class JsonReaderTest {
    
    @Test
    public void testReaderNoFile() {
        JsonReader reader = new JsonReader("./data/doesNotExist.json");
        try {
            reader.readLibrary();
            fail("IOException should have occured.");
        } catch (IOException e) {
            //all good then
        }
    }

    @Test
    public void testReaderEmptyLibrary() {
        JsonReader reader = new JsonReader("./data/testWriterEmptyLibrary.json");
        try {
            Library emptyLib = reader.readLibrary();
            assertEquals(0, emptyLib.viewAllBooks().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderNormalLibrary() {
        JsonReader reader = new JsonReader("./data/testWriterNormalLibrary.json");
        try {
            Library normalLib = reader.readLibrary();
            assertEquals(1, normalLib.viewAllBooks().size());
            assertEquals("Into to JSON", normalLib.viewAllBooks().get(0).getTitle());
            assertEquals("O'Reilly", normalLib.viewAllBooks().get(0).getAuthor());
            assertEquals(360, normalLib.viewAllBooks().get(0).getPageCount());
            assertEquals("Technical", normalLib.viewAllBooks().get(0).getGenre());
            assertEquals(3.0, normalLib.viewAllBooks().get(0).getAvgRating());


        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testAddBookOverloaded() {
        //could be any valid reader just need to allow access to addBook overloaded method.
        JsonReader reader = new JsonReader("./data/testWriterNormalLibrary.json"); 

        Book book = new Book("funny", "fella", "comedy",50);

        book.addToAverageRating(5);
        book.addToAverageRating(3);
        JSONObject jsonObject = book.toJson();

        Book book2 = reader.addBook(jsonObject);
        assertEquals(book, book2);
        assertEquals(book.getAvgRating(), book2.getAvgRating());
    
    }

    @Test
    public void testAddUserOverloaded() {
        //could be any valid reader just need to allow access to addBook overloaded method.
        JsonReader reader = new JsonReader("./data/testWriterNormalUsers.json");

        User user = new User("name", "password");
        Book book = new Book("funny", "fella", "comedy",50);
        user.resetID();
        user.readBook(book);

    
        JSONObject jsonObject = user.toJson();

        User user2 = reader.addUser(jsonObject);

        assertEquals(user.getUserID(), user2.getUserID());
        assertEquals(user.isAuthor(), user2.isAuthor());
        assertEquals(user.getReadBooks().get(0), user2.getReadBooks().get(0)); //might break
        assertEquals(user.getUserName(), user2.getUserName());
        assertTrue(user2.checkPassword("password"));
        
    
    }

    @Test
    public void testReaderEmptyUsers() {
        JsonReader reader = new JsonReader("./data/testWriterEmptyUsers.json");
        try {
            Users emptyUsers = reader.readUsers();
            assertEquals(0, emptyUsers.getAllUsers().size());
            
            User user = new User("name", "pass");
            assertEquals(0, user.getUserID());

    

            user.resetID();
        } catch (Exception e) {
            fail("Can not read file.");
        }
       
    }

    @Test
    public void testReaderNormalUsers() {
        JsonReader reader = new JsonReader("./data/testWriterNormalUsers.json");
        try {
            Users normalUsers = reader.readUsers();
            User normalUser = normalUsers.getAllUsers().get(0);


            assertEquals("name", normalUser.getUserName());
            assertEquals(0, normalUser.getUserID());
            assertEquals(false,  normalUser.isAuthor());
            assertTrue(normalUser.checkPassword("password"));
        
            assertEquals(1, normalUser.getReadBooks().size());
            assertEquals("Into to JSON", normalUser.getReadBooks().get(0).getTitle());
            
            


            normalUsers.getAllUsers().get(0).resetID();
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderNormalReviews() {
        JsonReader reader = new JsonReader("./data/testWriterNormalReviews.json");

        Book oneBook = new Book("Into to JSON", "O'Reilly", "Technical", 360);
        User user = new User("name", "password");
        
        try {
            Reviews normalReviews = reader.readReviews();
            assertEquals(1, normalReviews.getReviewsForBook(oneBook).size());
            assertEquals(oneBook.getTitle(), normalReviews.getReviewsForBook(oneBook).get(0).getBook().getTitle());
            assertEquals(user.getUserName(), normalReviews.getReviewsForBook(oneBook).get(0).getUser().getUserName());
            assertEquals(3, normalReviews.getReviewsForBook(oneBook).get(0).getRating());
        } catch (Exception e) {
            fail("File for reviews can not be reached");
        }

       
    }

}
