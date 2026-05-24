package ui;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.Scanner;

import model.Author;
import model.Book;
import model.Library;
import model.Recomender;
import model.Review;
import model.Reviews;
import model.User;
import model.Users;
import persistence.JsonReader;
import persistence.JsonWriter;

//represents the terminal user interface of the app, holds a current user, a libaray of books, a set of all users,
//a set of reviews, and a scanner so that user input can be read.
public class UserTerminal {
    private User currentUser;
    private Library library;
    private Users users;
    private Reviews reviews;
    private Scanner input;

    //EFFECT: on initilaziztion calls the terminal that runs the main UI elements to run
    public UserTerminal() {
       
        runTerminal();
    }

    //EFFECT: runs the terminalwith the main UI elements
    public void runTerminal() {
        Boolean stillRuning = true;
        String command = null;

        init();

        while (stillRuning) {
            displayMainMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                stillRuning = false;
            } else {
                processCommandMain(command);
            }
        }
    }

    // EFFECTS: displays menu of options to user
    private void displayMainMenu() {
        System.out.println("\nhello, " + currentUser.getUserName());
        System.out.println("\nSelect from:");
        System.out.println("\tv -> view list of books read");
        System.out.println("\ts -> search for book");
        System.out.println("\tn -> change your user name");

        if (currentUser.isAuthor()) {
            System.out.println("\ta -> add a new book");
        }
        System.out.println("\tf -> save the state of application.");
        System.out.println("\tl -> load the state of application.");
        System.out.println("\tq -> quit");
    }

    //MODIFIES: this
    //EFFECT: a screen and input handler that lets the user pick if they want to be a user or an author.
    private void userOrAuthor() {
        System.out.println("\nType a if you want to be an author, u if you want to be a user.");
        
        String choice = input.next();
        choice = choice.toLowerCase();

        if (choice.equals("a")) {
            currentUser = new Author("Author", "writer",5);
        } else {
            currentUser = new User("User", "password",0,false);
        }
        users.addUser(currentUser);
    }

    //EFFECT: intitalizes the program with fields
    public void init() {

       
        library = new Library();
        users = new Users();
        reviews = new Reviews();
        input = new Scanner(System.in);

        userOrAuthor();

        logInScreen();
    }

    //EFFECT: lets a user log in as either a user type or author type with a specific password for either
    public void logInScreen() {
        Boolean loggedIn = false;

        while (loggedIn == false) {
            System.out.println("Log In to user: " + currentUser.getUserID());
            System.out.println("User Name: " + currentUser.getUserName());
            System.out.println("Hint: the password is password for user or writer for author.");

            input = new Scanner(System.in);
            String passWordAttempt = input.next();
            if (currentUser.checkPassword(passWordAttempt)) {
                loggedIn = true;
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    private void processCommandMain(String command) {
        if (command.equals("v")) {
            viewReadBooks();
        } else if (command.equals("s")) {
            searchLibrary();
        } else if (command.equals("n")) {
            changeUserName();
        } else if (command.equals("a") && currentUser.isAuthor()) {
            addNewBook();
        } else if (command.equals("f")) {
            saveStateToJson();
        } else if (command.equals("l")) {
            loadStateFromJson();
        } else if (command.equals("w")) {
            System.out.println(users.getAllUsers().toString());
        } else {
            System.out.println("Selection not valid...");
        }
    }

    //MODIFIES: data/Library.json, data/Users.json. data/Reviews.json
    //EFFECT: saves the state of review, library, and users to three json files
    private void saveStateToJson() {
        JsonWriter libraryWriter = new JsonWriter("./data/Library.json");
        JsonWriter usersWriter = new JsonWriter("./data/Users.json");
        JsonWriter reviewsWriter = new JsonWriter("./data/Reviews.json");
        try {
            libraryWriter.open();
            libraryWriter.write(library);
            libraryWriter.close();

            usersWriter.open();
            usersWriter.write(users);
            usersWriter.close();

            reviewsWriter.open();
            reviewsWriter.write(reviews);
            reviewsWriter.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }



    //REQUIRES: data to exist in json format compatible to the format of the librarys 
    //and in the specific file name,type, and location
    //EFFECT: loads data from json files to fill the reviesw, library, and users, in the system.
    private void loadStateFromJson() {
        JsonReader libraryReader = new JsonReader("./data/Library.json");
        JsonReader usersReader = new JsonReader("./data/Users.json");
        JsonReader reviewsReader = new JsonReader("./data/Reviews.json");

        try {
            this.library = libraryReader.readLibrary();
            this.users = usersReader.readUsers();

            if (!users.getUserByID(currentUser.getUserID()).equals(null)) {
                this.currentUser = users.getUserByID(currentUser.getUserID());
                users.addUser(currentUser);
            }
        } catch (Exception e) {
            System.out.println("issue retreiveing user data.");
        } finally {
            users.addUser(currentUser);
        }
        try {
            this.reviews = reviewsReader.readReviews(); 
        } catch (Exception e) {
            System.out.println("issue retreving review data.");
        }
       
    }

    //MODIFIES: library
    //EFFECT: adds a new book to the library,
    private Boolean addNewBook() {
        int pageCount = 0;
        //a normal user should never reach this so I'm not worried about casting author to current user.
        

        Author castAuthor =  new Author(currentUser.getUserName(), currentUser.getPassword(),currentUser.getUserID());

        System.out.println("Enter a title");
        input.nextLine();
        String title = input.nextLine();
        System.out.println("Enter a genre");
        String genre = input.nextLine();
        System.out.println("Enter a page Count");
        if (input.hasNextInt()) {
            pageCount = input.nextInt();
        } else {
            System.out.println("Page Count must be an int");
            System.out.println("Book failed be added.");
            return false;
        }
        
        if (castAuthor.addToLibrary(library, title, genre, pageCount)) {
            System.out.println("Book added to Library");
            return true;
        } else {
            System.out.println("Book failed be added.");
            return false;
        }
        
    }

    //EFFECT: handles letting the user change their user name.
    private void changeUserName() {
        System.out.println("\ntype your new user name:\n");
        input.nextLine();
        String userNameAttempt = input.nextLine();
        if (currentUser.setUserName(userNameAttempt)) {
            System.out.println("\nyour user name is now " + currentUser.getUserName());
        } else {
            System.out.println("you failed to change your user name.");
        }
    }

    //EFFECT: displays the library screen
    private void searchLibrary() {
        displayLibraryMenu();

        String searchMethod = input.next();
        searchMethod = searchMethod.toLowerCase();
        input.nextLine();

        switch (searchMethod) {
            case "t":
                System.out.println("please enter an title.");
                displayBooksList(library.searchByTitle(input.nextLine()));
                break;
            case "a":
                System.out.println("please enter an author.");
                displayBooksList(library.searchByAuthor(input.nextLine()));
                break;
            case "g":
                System.out.println("please enter an genre.");
                displayBooksList(library.searchByGenre(input.nextLine()));
                break;
            case "v":
                displayBooksList(library.viewAllBooks());
                break;
            default:
                break;
        }
       
    }

    //EFFECT: displays the menu for the library screen
    private void displayLibraryMenu() {
        System.out.println("\nhello, " + currentUser.getUserName());
        System.out.println("Welcome to the Library:");
        System.out.println("\nSelect from:");
        System.out.println("\tt -> search for books by title");
        System.out.println("\ta -> search for books by author");
        System.out.println("\tg -> search for books by genre");
        System.out.println("\tv -> view all books in the library.");
        System.out.println("\tq -> quit");
    }

    //EFFECT: display the books that the user has read so long as there are any
    private void viewReadBooks() {
        if (!currentUser.getReadBooks().isEmpty()) {
            displayBooksList(currentUser.getReadBooks());
        } else {
            System.out.println("You have not read any books yet, try visiting the library.");
        }
    }

    //EFFECT: display the book
    private void viewBook(Book book) {
        System.out.println("\n");
        System.out.println("title: " + book.getTitle());
        System.out.println("author: " + book.getAuthor());
        System.out.println("genre: " + book.getGenre());
        System.out.println("page count: " + book.getPageCount());
        System.out.println("Average Rating: " + book.getAvgRating());
    }

      //EFFECT: display a Review.
    private void viewReview(Review review) {
        System.out.println("\n");
        System.out.println("Book: " + review.getBook().getTitle());
        System.out.println("User: " + review.getUser().getUserName());
        System.out.println("Rating: " + review.getRating());
        if (review.getWrittenReview() != null) {
            System.out.println("Review: " + review.getWrittenReview());
        }
    }

    //EFFECT: displays reviews of a list so long as they actually exist
    private void displayReviewsList(List<Review> reviews) {
        Boolean stillRuning = true;
        String command = null;
        int index = 0;
        if (!reviews.isEmpty()) {
            while (stillRuning) {
                viewReview(reviews.get(index));
                System.out.println("type q to quit or n for next review.");

                command = input.next();
                command = command.toLowerCase();

                if (command.equals("q")) {
                    stillRuning = false;
                } else if (command.equals("n") && reviews.size() > index + 1) {
                    index++;
                }
            }
        }
    }

        
    //EFFECT: displays in the terminal the options for the DisplayBooksList method
    private void displayBooksListMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\tn -> next book");
        System.out.println("\tr -> mark book as read");
        System.out.println("\tw -> write a review for the book");
        System.out.println("\tc -> get recomendations based on this book.");
        System.out.println("\tv -> view reviews for this book.");
        System.out.println("\tq -> quit");
    }

    //EFFECT: displays the books in a list so long as they actually exist
    private void displayBooksList(List<Book> books) {
        Boolean stillRuning = true;
        String command = null;
        int index = 0;
        if (!books.isEmpty()) {
            while (stillRuning) {
                viewBook(books.get(index));
                
                displayBooksListMenu();
                command = input.next();
                command = command.toLowerCase();
                if (command.equals("q")) {
                    stillRuning = false;
                } else {
                    index = handleBookDisplayInput(command,books,index);
                }

            }
    
        } else {
            System.out.println("\nno books exist in this catagory.");
        }
        
    }

    //MODIFIES: this
    //EFFFECT: takes in command command data and the books and index and sents the user to the correct method
    private int handleBookDisplayInput(String command, List<Book> books, int index) {
        switch (command) {
            case "n":
                if (books.size() > index + 1) {
                    index++;
                }
                break;
            case "r":
                addBookToRead(books.get(index));
                break;
            case "w":
                writeReviewScreen(books.get(index));
                break;
            case "c":
                handleRecommender(books.get(index));
                break;
            case "v":
                displayReviewsList(reviews.getReviewsForBook(books.get(index)));
                break;
            case "e":
                displayReviewsList(reviews.getReviewsForBook(books.get(index)));
                break;
        }
        return index;
    }

    //EFFECT: takes a book and handles createing the recommender object and calling its method
    private void handleRecommender(Book book) {
        Recomender recomender = new Recomender(currentUser);
        if (!recomender.recomendBasedOnBook(book, users).isEmpty()) {
            displayBooksList(recomender.recomendBasedOnBook(book, users));
        } else {
            System.out.println("\nYou are the first to read this book.");
            System.out.println("No, recomendations can be given.\n");

        }
    }

    //EFFECT: try to add a book to current users read books, tell the user if it failed
    private void addBookToRead(Book book) {
        if (currentUser.readBook(book)) {
            System.out.println(book.getTitle() + " added to read books!");
        } else {
            System.out.println("\nFailed to add book.");
            System.out.println("Maybe you already read it?\n");
        }

    }
    
    //EFFECT: lets the user move through a process to add a reivew to the book
    private void writeReviewScreen(Book book) {
        Boolean stillRunning = true;
        Review review;
        int ratingAttempt = 0;

        System.out.println("What is your rating of the book, between 0 and 5 incusive?");
        while (stillRunning) {
            if (input.hasNextInt()) {
                ratingAttempt = input.nextInt();
                stillRunning = false;
            } else {
                System.out.println("Make sure you typed an intager.");
            }
        }
        review = new Review(currentUser, book, ratingAttempt);
        addWrittenReviewScreen(review);
        updateAvgRatingInLib(book, review);
        reviews.writeReview(review);
    }

    //EFFECT: updates the rating of the book in the libaray if it exists.
    private void updateAvgRatingInLib(Book book, Review review) {
        Book bookInLibRef = null;
        bookInLibRef = library.getExactBook(book);
        if (!bookInLibRef.equals(null)) {
            bookInLibRef.addToAverageRating(review.getRating());
        }
    }

    //EFFECT: takes a review and lets the user specify if they want to add a writen compnenet and how lets them do that.
    private void addWrittenReviewScreen(Review review) {
        System.out.println("Would you like to write a review?");
        System.out.println("y -> yes");
        System.out.println("n -> no");
        if (input.next().toLowerCase().equals("y")) {
            System.out.println("Write a reivew that is less then 100 words.");
            input.nextLine();
            String writtenReview = input.nextLine();
            review.addWrittenReview(writtenReview);
        }
    }
}
