package model;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.json.JSONArray;
import org.json.JSONObject;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class UsersTest {
    
    User testUser1;
    User testUser2;
    Book testBook1;
    Book testBook2;
    Users testUsers;

    @BeforeEach
    public void setUp() {
        testUser1 = new User("name1", "pass");
        testUser2 = new User("name2", "pass");

        testBook1 = new Book("title", "author", "fantasy", 100);
        testBook1 = new Book("title2", "author2", "romance", 100);

        testUsers = new Users();
    }


    @Test
    public void testConstructor() {
        testUser1 = new User("name1", "pass");
        testUser2 = new User("name2", "pass");

        testBook1 = new Book("title", "author", "fantasy", 100);
        testBook1 = new Book("title2", "author2", "romance", 100);

        testUsers = new Users();


        assertTrue(testUsers.getAllUsers().isEmpty());
    }

    @Test
    public void testAddUserCorrect() {
        testUser1 = new User("name1", "pass");
        testUsers = new Users();

        assertTrue(testUsers.addUser(testUser1));
    }

    @Test
    public void testAddUserWrong() {

        testUser1 = new User("name1", "pass");
        testUser2 = new User("name2", "pass");

        testBook1 = new Book("title", "author", "fantasy", 100);
        testBook1 = new Book("title2", "author2", "romance", 100);

        testUsers = new Users();

        assertTrue(testUsers.addUser(testUser1));
        assertFalse(testUsers.addUser(testUser1));
    }
  
    @Test
    public void testGetUsersWhoReadBook() {

        testUser1 = new User("name1", "pass");
        testUser2 = new User("name2", "pass");

        testBook1 = new Book("title", "author", "fantasy", 100);
        testBook1 = new Book("title2", "author2", "romance", 100);

        testUsers = new Users();

        assertTrue(testUsers.addUser(testUser2));
        assertTrue(testUsers.addUser(testUser1));

        
        
        testUser1.readBook(testBook1);
        assertEquals(testUser1, testUsers.getUsersWhoReadBook(testBook1).get(0));
        assertTrue(testUsers.getUsersWhoReadBook(testBook1).get(0).getReadBooks().contains(testBook1));
        assertFalse(testUsers.getUsersWhoReadBook(testBook1).contains(testUser2));
        
    }

    @Test
    public void testGetUserByName() {

        testUser1 = new User("name1", "pass");
        testUser2 = new User("name2", "pass");

        testBook1 = new Book("title", "author", "fantasy", 100);
        testBook1 = new Book("title2", "author2", "romance", 100);

        testUsers = new Users();


        assertTrue(testUsers.addUser(testUser1));
        assertTrue(testUsers.addUser(testUser2));
        assertEquals(testUser2,testUsers.getUserByName(testUser2.getUserName()));
       
    }

    @Test
    public void testGetUserByNameNoOne() {

        testUser1 = new User("name1", "pass");
        testUser2 = new User("name2", "pass");

        testBook1 = new Book("title", "author", "fantasy", 100);
        testBook1 = new Book("title2", "author2", "romance", 100);

        testUsers = new Users();


        assertTrue(testUsers.addUser(testUser1));
        
        assertEquals(null,testUsers.getUserByName(testUser2.getUserName()));
       
    }

    @Test
    public void testGetUserByID() {


        testUser1 = new User("name1", "pass");
        testUser2 = new User("name2", "pass");

        testBook1 = new Book("title", "author", "fantasy", 100);
        testBook1 = new Book("title2", "author2", "romance", 100);

        testUsers = new Users();


        assertTrue(testUsers.addUser(testUser1));
        assertTrue(testUsers.addUser(testUser2));
        assertEquals(testUser2,testUsers.getUserByID(testUser2.getUserID()));
        

    }

    @Test
    public void testGetUserByIDNoOne() {


        testUser1 = new User("name1", "pass");
        testUser2 = new User("name2", "pass");

        testBook1 = new Book("title", "author", "fantasy", 100);
        testBook1 = new Book("title2", "author2", "romance", 100);

        testUsers = new Users();


        assertTrue(testUsers.addUser(testUser1));
        assertEquals(null,testUsers.getUserByID(testUser2.getUserID()));
        

    }
    
    @Test
    public void testgetMaxId() {
        testUsers = new Users();
        testUser1 = new User("etst", "sdfas");
        testUser2 = new User("name", "uhh", 100, null);


        testUsers.addUser(testUser1);
        testUsers.addUser(testUser2);
        assertEquals(100, testUsers.getMaxId());

    }

    @Test 
    public void testToJson() {
        testUsers = new Users();
        User testUser1 = new User("name1", "pass");
        testUsers.addUser(testUser1);

        JSONObject testJson = testUsers.toJson();

        assertEquals("Users", testJson.get("type"));
        JSONArray testJsonArray = testJson.getJSONArray("usersList");
        JSONObject testJsonBook = (JSONObject) testJsonArray.get(0);
        assertEquals("name1", testJsonBook.get("username"));
        
    }
}
