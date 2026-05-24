package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Book;
import model.Library;
import model.Review;
import model.Reviews;
import model.User;
import model.Users;

//citation: working based on json serializtion demo: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
//reads the json representiation of books, reviews, and users from a file
public class JsonReader {
    private String source;
    //EFFECT: Creates a reader object to get data from json file.

    public JsonReader(String source) {
        this.source = source;
    }

    //EFFECT: reads json data from the file and returns it in a string, throws an IOException if theres an issue
    public String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    //EFFECT: returns a library filled with the books of the json doc, throws an IOException if theres an issue
    public Library readLibrary() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        
        return parseLibrary(jsonObject);
    }

    //EFFECT: Parses Library as a JSON object and returns it.
    public Library parseLibrary(JSONObject jsonObject) {
        Library readLibrary = new Library();
        addBooks(readLibrary, jsonObject);
        return readLibrary;
    }

    //MODIFIES: library.
    //EFFECT: Parses books from library Json and puts them into library
    public Library addBooks(Library lib, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("libraryList");
        for (Object json : jsonArray) {
            JSONObject nextBook = (JSONObject) json;
            addBook(lib, nextBook);
        }
        return lib;
    }


    //Modifies: lib
    //EFFECT: parses each book and puts it in the the libary
    public void addBook(Library lib, JSONObject jsonObject) {
        String title =  jsonObject.get("title").toString();
        String author = jsonObject.get("author").toString();
        String genre = jsonObject.get("genre").toString();
        int pageCount = jsonObject.getInt("pageCount");

        Book jsonDerivedBook = new Book(title, author, genre, pageCount);
        
        JSONArray jsonRatings = jsonObject.getJSONArray("totalRatings");
        for (Object ratingObject : jsonRatings) {
            Integer ratingInt = (Integer) ratingObject;
            jsonDerivedBook.addToAverageRating(ratingInt);
        }
       
        lib.addToLibrary(jsonDerivedBook);
    }  
        

    //EFFECT: Overloaded function, parses a book from a jsonobject and returns it.
    public Book addBook(JSONObject jsonObject) {
        String title =  jsonObject.get("title").toString();
        String author = jsonObject.get("author").toString();
        String genre = jsonObject.get("genre").toString();
        int pageCount = jsonObject.getInt("pageCount");

        Book jsonDerivedBook = new Book(title, author, genre, pageCount);
        
        JSONArray jsonRatings = jsonObject.getJSONArray("totalRatings");
        for (Object ratingObject : jsonRatings) {
            Integer ratingInt = (Integer) ratingObject;
            jsonDerivedBook.addToAverageRating(ratingInt);
        }
        return jsonDerivedBook;
    }  

    //EFFECT: returns the users set with all the users in the json doc.
    public Users readUsers() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        
        Users users = parseUsers(jsonObject);

        if (!users.getAllUsers().isEmpty()) { //just make sure no two users have the same Id after the json is read in.
            users.getAllUsers().get(0).setCurrentId(users.getMaxId() + 1);
        }
        return users;
    }

    //EFFECT: Parses Users as a JSON object and returns it.
    public Users parseUsers(JSONObject jsonObject) {
        Users readUsers = new Users();
        addUsers(readUsers, jsonObject);
        return readUsers;
    }

    //Modifies: readUsers
    //EFFECT: parses each user and puts it in the the Users
    public Users addUsers(Users readUsers,JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("usersList");

        for (Object json : jsonArray) {
            JSONObject nextBook = (JSONObject) json;
            addUser(readUsers, nextBook);
        }
        return readUsers;
        
    }

   //EFFECT: Overloaded function Parses books from users Json and returns it
    public User addUser(JSONObject jsonObject) {
        String username =  jsonObject.get("username").toString();
        String password = jsonObject.get("password").toString();
        int id = jsonObject.getInt("userId");
        Boolean authorStatus = jsonObject.getBoolean("authorStatus");

        User jsonDerivedUser = new User(username, password, id, authorStatus);

        JSONArray jsonReadBooks = jsonObject.getJSONArray("readBooks");
        for (Object readBook : jsonReadBooks) {
            JSONObject jsonReadBook = (JSONObject) readBook;
            
            Book nextBook = addBook(jsonReadBook);
            jsonDerivedUser.readBook(nextBook);

        }
        return jsonDerivedUser;
    }

     //MODIFIES: readUsers.
    //EFFECT: Parses books from users Json and puts them into Users
    
    public void addUser(Users readUsers,JSONObject jsonObject) {
        String username =  jsonObject.get("username").toString();
        String password = jsonObject.get("password").toString();
        int id = jsonObject.getInt("userId");
        Boolean authorStatus = jsonObject.getBoolean("authorStatus");

        User jsonDerivedUser = new User(username, password, id, authorStatus);

        JSONArray jsonReadBooks = jsonObject.getJSONArray("readBooks");
        for (Object readBook : jsonReadBooks) {
            JSONObject jsonReadBook = (JSONObject) readBook;
            
            Book nextBook = addBook(jsonReadBook);
            jsonDerivedUser.readBook(nextBook);

        }
        readUsers.addUser(jsonDerivedUser);
    }

    //EFFECT: returns a reviews set with all the reviewers
    public Reviews readReviews() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        
        Reviews reviews = parseReviews(jsonObject);

        return reviews;

    }

    //EFFECT: Parses reviews as a JSON object and returns it.
    public Reviews parseReviews(JSONObject jsonObject) {
        Reviews readReviews = new Reviews();
        addReviews(readReviews, jsonObject);

        return readReviews;
    }

     //MODIFIES: readreviews
     //EFFECT: addes each indvidual review into the reviews set
    public Reviews addReviews(Reviews readReviews, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("reviewsList");

        for (Object json : jsonArray) {
            JSONObject nextBook = (JSONObject) json;
            addReview(readReviews, nextBook);
        }

        return readReviews;
        
    }

    //MODIFIES: readReviews.
    //EFFECT: adds each indvidual review into the reviews set
    public void addReview(Reviews readReviews, JSONObject jsonObject) {

        int rating =  jsonObject.getInt("rating");
        String writenReviw = jsonObject.get("writenReview").toString();

        JSONObject jsonBook = (JSONObject) jsonObject.get("Book");
        JSONObject jsonUser = (JSONObject) jsonObject.get("User");

        Review jsonDerivedReview = new Review(addUser(jsonUser), addBook(jsonBook), rating);

        jsonDerivedReview.addWrittenReview(writenReviw);

        readReviews.writeReview(jsonDerivedReview);
            
    
    }
}
