package ui;

import javax.swing.*;

import model.Author;
import model.Book;
import model.EventLog;
import model.Library;
import model.Reviews;
import model.User;
import model.Users;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.util.ArrayList;
import java.util.List;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;
import java.io.FileNotFoundException;

//Draws the GUI for the main part of the aplication.
public class BookLogGUI extends JFrame implements WindowListener {
    
    private BookGUI bookGui;

    private User currentUser;
    private Library library;
    private Users users;
    private Reviews reviews;

    private JLabel statusLabel;
    private List<Book> bookList; //Either this is the library's view all or its the read book
    private int listIndex; //just we remember without constantly asking the list.


    //EFFECT: initialized the gui element with an empty default book list
    //with a listindex of 0 and the default set up for the gui.
    public BookLogGUI() {
        super("BookLog");
        init();
        bookList = new ArrayList<Book>();

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        
		
	
        statusLabel = new JLabel("BookLog Status: working.");
        add(statusLabel, BorderLayout.NORTH);

        JPanel pane = new JPanel(new FlowLayout());
        pane.setBackground(Color.BLUE);
        pane.setOpaque(true);
        add(pane, BorderLayout.SOUTH);

        setUpGui(pane);

       

        addWindowListener(this);
        createBookGui();
        pack();
        setVisible(true);
        
        
    }



    //MODIFIES: this
    //EFFECT: help method to set up all the GUI elements
    private void setUpGui(JPanel pane) {
        JButton viewReadBooksButton = new JButton("View Read Books");
        addViewReadBooksButton(viewReadBooksButton);

        JButton readBookButton = new JButton("Read this Book");
        addReadBookButton(readBookButton);

        JButton viewLibraryButton = new JButton("View Library");
        addViewLibrarybutton(viewLibraryButton);

        JButton advanceButton = new JButton("Advance");
        addAdvanceButton(advanceButton);

        JButton loadButton = new JButton("Load from JSON");
        addLoadButton(loadButton);

        JButton saveButton = new JButton("Save to JSON");
        addSaveButton(saveButton);


        JButton addBookButton = new JButton("Add Book");
        addAddBookButton(addBookButton);

       


        pane.add(viewReadBooksButton);
        pane.add(readBookButton);
        pane.add(viewLibraryButton);
        pane.add(advanceButton);
        pane.add(loadButton);
        pane.add(saveButton);
        if (currentUser.isAuthor()) {
            pane.add(addBookButton);
        }
    }


    //MODIFIES: addBookButton
    //EFFECT: sets up addBookButton
    private void addAddBookButton(JButton addBookButton) {
        addBookButton.setActionCommand("addbook");
        addBookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Author author;
                author = new Author(currentUser.getUserName(), currentUser.getPassword(),currentUser.getUserID());
                AddBookGui abg = new AddBookGui(library,author); //just need to make it
            }
		});
    }
    
     //MODIFIES: saveButton
    //EFFECT: sets up saveButton
    private void addSaveButton(JButton saveButton) {
        saveButton.setActionCommand("save");
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
				//save to json
                saveStateToJson();
			
            }
		});
    }

    //MODIFIES: loadButton 
    //EFFECT: sets up the load button.
    private void addLoadButton(JButton loadButton) {
        loadButton.setActionCommand("load");
        loadButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadStateFromJson();
			
            }
		});
    }

    //MODIFIES: advanceButton 
    //EFFECT: sets up the advnace button.
    private void addAdvanceButton(JButton advanceButton) {
        advanceButton.setActionCommand("advance");
        advanceButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                changeBook();
            }


		});
    }

    //MODIFIES: viewLibraryButton 
    //EFFECT: sets up the viewLibrary button.
    private void addViewLibrarybutton(JButton viewLibraryButton) {
        viewLibraryButton.setActionCommand("viewLibrary");
        viewLibraryButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
				//load all books with advance button in book window
                viewLibrary();
                

	        }
		});
    }

    //MODIFIES: readBookButton 
    //EFFECT: sets up the read book button.
    private void addReadBookButton(JButton readBookButton) {
        readBookButton.setActionCommand("readBook");
        readBookButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //read the currently viewed book.
                readBook();

            }
		});
    }

    //MODIFIES: viewReadBooksButton 
    //EFFECT: sets up the view read books button.
    private void addViewReadBooksButton(JButton viewReadBooksButton) {
        viewReadBooksButton.setActionCommand("viewReadBooks");
        viewReadBooksButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                //load all read books with advance button in window.
                viewReadBooks();
            }
		});
    }

    //MODIFIES: this, Library, Users
    //EFFECT: creates the collection classes we need to work.
    private void init() {
        library = new Library();
        users = new Users();

        //currentUser = new User("User", "password",0,false);
        currentUser = new Author("Author", "writer",5);
    }

    //REQUIRES: bookList Not empty.
    //MODIFIES: BookGUI, this.
    //EFFECT: sends a book to BookGui to change it to the next book in the list.
    private void changeBook() {
        if (!bookList.isEmpty() && listIndex < bookList.size() - 1) {
            listIndex++;
            bookGui.changeBook(bookList.get(listIndex));

            validate();
            repaint();
        } else {
            statusLabel.setText("BookLog Status: End of List Reached");

        }
    }

    //MODIFIES: this
    //EFFECT: loads the library into the bookList and calls changeBook to update BookGui to show it
    public void viewLibrary() {
        bookList = library.viewAllBooks();
        listIndex = -1;

        statusLabel.setText("BookLog Status:  ViewingLibrary");
        changeBook();
    }

    //MODIFIES: this
    //EFFECT: loads the readbooks into the bookList and calls changeBook to update BookGui to show it
    public void viewReadBooks() {
        bookList = currentUser.getReadBooks();
        listIndex = -1;
        if (bookList.isEmpty()) {
            statusLabel.setText("BookLog Status: No books Read");
        } else {

            statusLabel.setText("BookLog Status:  Viewing Read Books");
            changeBook();
        }
        
        
    }

    //MODIFIES: currentUser
    //EFFECT: puts the book at the index into the read books of the user.
    public void readBook() {
        if (!bookList.isEmpty() && currentUser.readBook(bookList.get(listIndex))) {
            statusLabel.setText("BookLog Status:  Added Book to Read Books");
        } else {
            statusLabel.setText("BookLog Status:  Failed to Add Book.");
        }
        validate();
        repaint();
    }
    

    //MODIFIES: this
    //EFFECT: sets up the bookGui in the main gui.
    private void createBookGui() {
        bookGui = new BookGUI();
        add(bookGui, BorderLayout.CENTER);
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

            statusLabel.setText("BookLog Status: Saved Data to JSON");
        } catch (FileNotFoundException e) {
            statusLabel.setText("BookLog Status: failed to Save Data to JSON");
        }
    }



    //REQUIRES: data to exist in json format compatible to the format of the librarys 
    //and in the specific file name,type, and location
    //MODIFIES: library, users, reviews.
    //EFFECT: loads data from json files to fill the reviesw, library, and users, in the system.
    private void loadStateFromJson() {
        JsonReader libraryReader = new JsonReader("./data/Library.json");
        JsonReader usersReader = new JsonReader("./data/Users.json");
        JsonReader reviewsReader = new JsonReader("./data/Reviews.json");

        try {
            this.library = libraryReader.readLibrary();
            this.users = usersReader.readUsers();
            statusLabel.setText("BookLog Status: Loaded data from JSON");


            if (!users.getUserByID(currentUser.getUserID()).equals(null)) {
                this.currentUser = users.getUserByID(currentUser.getUserID());
                users.addUser(currentUser);
            }
        } catch (Exception e) {
            statusLabel.setText("BookLog Status: Failed to read data from JSON");
        } finally {
            users.addUser(currentUser);
        }
        try {
            this.reviews = reviewsReader.readReviews(); 
        } catch (Exception e) {
            statusLabel.setText("BookLog Status: Failed to read data from JSON");
        }
       
    }


    //EFFECT: do something when windowOpened, I don't need it I'm not using it
    @Override
    public void windowOpened(WindowEvent e) {
       
    }


     //EFFECT: display the print log when the window is closing
    @Override
    public void windowClosing(WindowEvent e) {
        ConsolePrinter printer = new ConsolePrinter(); 
        printer.printLog(EventLog.getInstance());
    }



    //EFFECT: do something when windowClosed, I don't need it I'm not using it
    @Override
    public void windowClosed(WindowEvent e) {
        
    }


    //EFFECT: do something when windowIconified, I don't need it I'm not using it
    @Override
    public void windowIconified(WindowEvent e) {
        
    }


    //EFFECT: do something when windowDeiconified, I don't need it I'm not using it
    @Override
    public void windowDeiconified(WindowEvent e) {
       
    }


    //EFFECT: do something when windowActivated, I don't need it I'm not using it
    @Override
    public void windowActivated(WindowEvent e) {
       
    }



    //EFFECT: do something when window deactivated, I don't need it I'm not using it
    @Override
    public void windowDeactivated(WindowEvent e) {
        
    }

}
