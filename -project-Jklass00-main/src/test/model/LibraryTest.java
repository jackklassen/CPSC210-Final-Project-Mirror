package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LibraryTest {
    Library testLibrary;
    Book book1;
    Book book2;
    Book book3;
    Book book4;

    @BeforeEach
    void setUp() {
        testLibrary = new Library();
        book1 = new Book("title","author1","fantasy",100);
        book2 = new Book("title","author2","romance",150);
        book3 = new Book("nottitle","notauthor","fantasy",100);
        book4 = new Book("title4","author2","romance",150);
        
    }

    @Test
    void testConstructor() {
        assertTrue(testLibrary.viewAllBooks().isEmpty());
    }

    @Test
    void testAddToLibrary() {
        assertTrue(testLibrary.addToLibrary(book1));
        assertFalse(testLibrary.addToLibrary(book1));
        testLibrary.resetLibrary();
    }

    @Test
    void testSearchByTitle() {
        assertTrue(testLibrary.addToLibrary(book1));
        assertTrue(testLibrary.addToLibrary(book2));
        assertTrue(testLibrary.addToLibrary(book3));

        assertEquals(book1,testLibrary.searchByTitle("title").get(0));
        assertEquals(book2,testLibrary.searchByTitle("title").get(1));
        assertFalse(testLibrary.searchByTitle("title").size() > 3);
        testLibrary.resetLibrary();
    }

    @Test
    void testSearchByGenre() {
        assertTrue(testLibrary.addToLibrary(book1));
        assertTrue(testLibrary.addToLibrary(book2));
        assertTrue(testLibrary.addToLibrary(book3));
        
        assertEquals(book1,testLibrary.searchByGenre("fantasy").get(0));
        assertEquals(book3,testLibrary.searchByGenre("fantasy").get(1));
        assertFalse(testLibrary.searchByGenre("fantasy").size() > 3);
        testLibrary.resetLibrary();
    }

    @Test
    void testSearchByAuthor() {
        assertTrue(testLibrary.addToLibrary(book1));
        assertTrue(testLibrary.addToLibrary(book2));
        assertTrue(testLibrary.addToLibrary(book3));
        assertTrue(testLibrary.addToLibrary(book4));
        
        assertEquals(book1,testLibrary.searchByAuthor("author1").get(0));
        assertEquals(book4,testLibrary.searchByAuthor("author2").get(1));
        assertFalse(testLibrary.searchByAuthor("author").size() > 3);
        testLibrary.resetLibrary();
    }

    @Test
    void testViewAllBooks() {
        assertTrue(testLibrary.addToLibrary(book1));
        assertTrue(testLibrary.addToLibrary(book2));
        assertTrue(testLibrary.addToLibrary(book3));

        assertTrue(testLibrary.viewAllBooks().size() == 3);
        testLibrary.resetLibrary();
    }

    @Test
    void testGetExactBook() {
        testLibrary.addToLibrary(book1);
        assertEquals(book1, testLibrary.getExactBook(book1));
        assertEquals(null, testLibrary.getExactBook(book2));

    }

    @Test 
    void testToJson() {
        testLibrary.addToLibrary(book1);
        JSONObject testJson = testLibrary.toJson();

        assertEquals("library", testJson.get("type"));
        JSONArray testJsonArray = testJson.getJSONArray("libraryList");
        JSONObject testJsonBook = (JSONObject) testJsonArray.get(0);
        assertEquals("title", testJsonBook.get("title"));
        
    }

}

    
