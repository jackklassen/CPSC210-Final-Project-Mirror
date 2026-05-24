package model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.json.JSONObject;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class UserTest {
   // User testUser;
   // String name;
  //  String pass;

    @BeforeEach
    public void setUp(){
      //something is broken here and I can't setup the testUser so I have to just repeat the test class in each test.
    }

    @Test
    public void testContstructor() {
        String name = "username";
        String  pass = "pass";
        User testUser = new User(name, pass);
        testUser.resetID();

        assertEquals(name,testUser.getUserName());
        assertTrue(testUser.checkPassword(pass));
        assertEquals(0, testUser.getUserID());
        assertFalse(testUser.isAuthor());
    }


    //this tests the overloaded constructor needed for json functionality.
    @Test
    public void testOverloadedContstructor() {
        String name = "username";
        String  pass = "pass";
        int id  = 3;
        User testUser = new User(name, pass,3,false);

        assertEquals(name,testUser.getUserName());
        assertTrue(testUser.checkPassword(pass));
        assertEquals(id, testUser.getUserID());
        assertFalse(testUser.isAuthor());
    }

    @Test
    public void testCheckWrongPassword() {

        String name = "username";
        String  pass = "pass";
        User testUser = new User(name, pass);
        testUser.resetID();

        assertTrue(testUser.checkPassword(pass));
        assertFalse(testUser.checkPassword("wrong"));
        
    }

    @Test
    public void testCheckPasswordAllCases() {

        String name = "username";
        String  pass = "pass";
        User testUser = new User(name, pass);
        testUser.resetID();


        assertTrue(testUser.checkPassword(pass.toUpperCase()));
    }

    @Test
    public void testReadBookNotInList() {
        String name = "username";
        String  pass = "pass";
        User testUser = new User(name, pass);
        testUser.resetID();


        Book book = new Book("title", "someone", "bookkind", 200);

        assertTrue(testUser.getReadBooks().isEmpty());
        assertTrue(testUser.readBook(book));

        assertEquals(book, testUser.getReadBooks().get(0));

    }

    @Test
    public void testReadBookInList() {
        String name = "username";
        String  pass = "pass";
        User testUser = new User(name, pass);
        testUser.resetID();

        Book book = new Book("title", "someone", "bookkind", 200);

        assertTrue(testUser.getReadBooks().isEmpty());

        assertTrue(testUser.readBook(book));
        assertFalse(testUser.readBook(book));

        assertEquals(book, testUser.getReadBooks().get(0));
        assertTrue(testUser.getReadBooks().size() < 2);
    }

    @Test
    public void testGetReadBooksEmpty() {

        String name = "username";
        String  pass = "pass";
        User testUser = new User(name, pass);
        testUser.resetID();

        assertTrue(testUser.getReadBooks().isEmpty());
    }

    @Test
    public void testGetReadBooksNormal() {

        String name = "username";
        String  pass = "pass";
        User testUser = new User(name, pass);
        testUser.resetID();

        Book book1 = new Book("alice in wonderland", "carol", "fantasy", 200);
        Book book2 = new Book("moby dick", "melvile", "literature", 300);

        assertTrue(testUser.getReadBooks().isEmpty());

        assertTrue(testUser.readBook(book1));
        assertTrue(testUser.readBook(book2));

        assertEquals(book1, testUser.getReadBooks().get(0));
        assertEquals(book2, testUser.getReadBooks().get(1));

    }

    @Test
    public void setUserName() {

        String name = "username";
        String  pass = "pass";
        User testUser = new User(name, pass);
        testUser.resetID();


        String newName = "newName";
        assertEquals(name, testUser.getUserName());
        assertFalse(testUser.setUserName(""));

        assertFalse(testUser.setUserName(name));

        assertTrue(testUser.setUserName(newName));
        assertEquals(newName, testUser.getUserName());
    }

    @Test
    public void testGetPassword() {
        String password = "test";
        User testUser = new User("name", password);
        assertEquals(password, testUser.getPassword());
    }


    @Test
    public void testToJson() {
        String name = "username";
        String  pass = "pass";
        int id  = 3;
        Book testBook = new Book("title", "author", "genre", 30);

        User testUser = new User(name, pass,3,false);
        testUser.readBook(testBook);

        JSONObject jsonUser = testUser.toJson();

        assertEquals(name,jsonUser.get("username"));
        assertTrue(testUser.checkPassword(jsonUser.getString("password")));
        assertEquals(id, jsonUser.getInt("userId"));
        assertFalse(jsonUser.getBoolean("authorStatus"));
        assertEquals(testBook, testUser.getReadBooks().get(0));



    }

    @Test
    public void testsetCurrentID() {
        
        String name = "username";
        String  pass = "pass";
        User testUser = new User(name, pass);
    

        testUser.setCurrentId(20);
        User secondUser = new User(name, pass);

        assertEquals(20, secondUser.getUserID());

        secondUser.resetID();
    }

}
