package ui;

import javax.swing.*;

import model.Book;

import java.awt.*;


//Represents the panael that displays each book
public class BookGUI extends JPanel {
    private JLabel nameLabel;
    private JLabel authorLabel;
    private JLabel genreLabel;
    private JLabel pageCountLabel;
    private JLabel avgRatingLabel;
    private JPanel imagePanel;
    private ImageIcon logo;

    private static final int WIDTH = 300;
    private static final int HEIGHT = 400;

    //MOFIFIES: this 
    //EFFECT: instatiates the BookGUI panel to display each book
    public BookGUI() { //this should probobly be passed a book/ or just have a methed that displays the next boo
		
		
        nameLabel = new JLabel("title: ");
        authorLabel = new JLabel("author: ");
        genreLabel = new JLabel("genre: ");
        pageCountLabel = new JLabel("page Count: ");
        avgRatingLabel = new JLabel("Average Rating: ");
        imagePanel = new JPanel();

        imagePanel.setPreferredSize(new Dimension(WIDTH,HEIGHT));

        add(imagePanel,BorderLayout.NORTH);
        loadImage();


        add(nameLabel, BorderLayout.CENTER);
        add(authorLabel, BorderLayout.EAST);
        add(genreLabel, BorderLayout.WEST);
        add(pageCountLabel, BorderLayout.SOUTH);
    }


    //MODIFIES: this
    //EFFECT: Displays the passed book
    public void changeBook(Book book) {
        nameLabel.setText("title: " + book.getTitle());
        authorLabel.setText("author: " + book.getAuthor());
        genreLabel.setText("genre: " + book.getGenre());
        pageCountLabel.setText("page count: " + book.getPageCount());
        avgRatingLabel.setText("Average Rating: " + book.getAvgRating());
        
        
    }

    //REQUIRES: image file to exist in the file system
    //EFFECT loads an image into use
    private void loadImage() {
        String sep = System.getProperty("file.separator");

        logo = new ImageIcon(System.getProperty("user.dir") + sep
				+ "image" + sep + "BookLogLogo.png");

        JLabel imageLabel = new JLabel(logo);
        imagePanel.add(imageLabel);
    }
}

