package ui;


import javax.swing.*;

import model.Author;
import model.Library;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

//Allows an author to add a book into the library
public class AddBookGui extends JFrame {

    private JTextField title;
    private JTextField genre;
    private JTextField pagecount;
    private JButton submitButton;

    private Library lib; //referance to the library in BookLogGui.
    private Author author;



    //EFFECT: set up this frame with a reafenace to the library and the author who is adding a book
    public AddBookGui(Library lib, Author author) {
        this.lib = lib;
        this.author = author;

        setDefaultCloseOperation(EXIT_ON_CLOSE);


        submitButton = new JButton("Submit");
	addSubmitButton(submitButton);
        JLabel label = new JLabel("Enter the title, genre, and page count of this book");

        title = new JTextField("title");
        genre = new JTextField("genre");
        pagecount = new JTextField("page Count");


        JPanel pane = new JPanel(new FlowLayout());
        pane.setBackground(Color.PINK);
        pane.setOpaque(true);
        add(pane, BorderLayout.CENTER);


        pane.add(label);
        pane.add(title);
        pane.add(genre);
        pane.add(pagecount);
        pane.add(submitButton);

        pack();
        setVisible(true);
    }



    //MODIFIES: this 
    //EFFECT: sets up the submit button.
    private void addSubmitButton(JButton submitButton) {

        submitButton.setActionCommand("submit");
        
	submitButton.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
            //Submit a book to be added
                addBook();
		}
		});
    }


    //MODIFIES: this
    //EFFECT: addds a book and then closes this frame.
    private void addBook() {
        try {
            int pagecountInt = Integer.parseInt(pagecount.getText());
            author.addToLibrary(lib, title.getText(), genre.getText(), pagecountInt);
        } catch (Exception e) {
            author.addToLibrary(lib, title.getText(), genre.getText(),0);
        }
        this.dispose();
    }

}
