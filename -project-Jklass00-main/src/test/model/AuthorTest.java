package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AuthorTest {
    Library library;
    Author author;

    @BeforeEach
    public void setUp() {
        library = new Library();
        author = new Author("author", "secret");
    }

    @Test
    public void testConstructor() {
        assertEquals("author",author.getUserName());
        assertTrue(author.checkPassword("secret"));
        assertTrue(author.isAuthor());
    }

    @Test
    public void testConstructorOverLoaded() {
        author = new Author("OverLoaded", "superSecret", 105);
        assertEquals("OverLoaded",author.getUserName());
        assertTrue(author.checkPassword("superSecret"));
        assertTrue(author.isAuthor());
        assertEquals(105, author.getUserID());
    }


    @Test
    public void testAddToLibrary() {
        assertTrue(author.addToLibrary(library, "interestingbook", "litearture", 104));

        assertEquals("interestingbook",library.searchByAuthor("author").get(0).getTitle());
    
    }
    
}
