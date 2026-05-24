package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class RecomenderTest {
    
    Users testUsers;
    User testUser1;
    User testUser2;
    User testUser3;

    Book testBook1;
    Book testBook2;


    @BeforeEach
    public void setUp() {
        testUser1 = new User("name1", "pass1");
        testUser2 = new User("name2", "pass2");
        testUser3 = new User("name3", "pass3");

        testUsers = new Users();

        testUsers.addUser(testUser1);
        testUsers.addUser(testUser2);
        testUsers.addUser(testUser3);

        testBook1 = new Book("title", "author", "genre", 250);
        testBook2 = new Book("title2", "author2", "genre2", 300);
    }

    @Test
    public void testConstructor() {
        Recomender testRecomender = new Recomender(testUser1);
        assertEquals(testUser1, testRecomender.getUser());
    }

    @Test
    public void testRecomendBasedOnBookNoOutput() {
        testUsers = new Users();

        Recomender testRecomender = new Recomender(testUser1);
        assertTrue(testRecomender.recomendBasedOnBook(testBook1, testUsers).isEmpty());

    }

    @Test
    public void testRecomendBasedOnBook() {
        Users testUsers = new Users();
        User testUser1 = new User("name", "pass");
        User testUser2 = new User("name", "pass");

        Book testBook1 = new Book("title", "author", "genre", 250);
        Book testBook2 = new Book("title2", "author2", "genre2", 300);

        testUsers.addUser(testUser1);
        testUsers.addUser(testUser2);
        

        testUser1.readBook(testBook1);
        testUser2.readBook(testBook1);
        testUser2.readBook(testBook2);
        
        Recomender testRecomender = new Recomender(testUser1);
        assertEquals(testBook2,testRecomender.recomendBasedOnBook(testBook1,testUsers).get(0));
        assertEquals(1,testRecomender.recomendBasedOnBook(testBook1,testUsers).size()); 
    }


    @Test
    public void testRecomendBasedOnBookNotSameUser() {

        Users testUsers = new Users();
        User testUser1 = new User("name", "pass");
        User testUser2 = new User("name", "pass");

        Book testBook1 = new Book("title", "author", "genre", 250);
        Book testBook2 = new Book("title2", "author2", "genre2", 300);
       

        testUsers.addUser(testUser1);
        testUsers.addUser(testUser2);


        Book testBook3 = new Book("title3", "author3", "genre3", 250);
        testUser1.readBook(testBook1);
        testUser1.readBook(testBook3);

        testUser2.readBook(testBook1);
        testUser2.readBook(testBook2);
        
        Recomender testRecomender = new Recomender(testUser1);
        assertEquals(testBook2,testRecomender.recomendBasedOnBook(testBook1,testUsers).get(0));
        assertTrue(testRecomender.recomendBasedOnBook(testBook1,testUsers).contains(testBook2));
        assertEquals(1,testRecomender.recomendBasedOnBook(testBook1,testUsers).size());  //should still be 1
        //testbook3 should not have been counted as it was read by the same user that called the function.
    }


    @Test
    public void testRecomendBasedOnBookNotSameBook() {

        Users testUsers = new Users();
        User testUser1 = new User("name", "pass");
        User testUser2 = new User("name", "pass");

        Book testBook1 = new Book("title", "author", "genre", 250);
        Book testBook2 = new Book("title2", "author2", "genre2", 300);

        testUsers.addUser(testUser1);
        testUsers.addUser(testUser2);


        Book testBook3 = new Book("title3", "author3", "genre3", 250);
        testUser1.readBook(testBook1);
        testUser1.readBook(testBook3);

        testUser2.readBook(testBook1);
        testUser2.readBook(testBook2);
        
        Recomender testRecomender = new Recomender(testUser1);
        assertFalse(testRecomender.recomendBasedOnBook(testBook1,testUsers).contains(testBook1));
        assertEquals(1,testRecomender.recomendBasedOnBook(testBook1,testUsers).size());  //should still be 1
        //testbook3 should not have been counted as it was read by the same user that called the function.
    }
}
