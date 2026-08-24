# BookLog


## A Book Logging and Recommendation system


The aim of this project is to simulate a system to log and recommend books users have, are, and will read.
It will work like the website GoodReads and will allow 
for a specfic user to log their books and recieve recomendations based on books others have read and liked.

The users for this will be people who wish to log the books they read and get recomendations based on books they like. 
*Authors*, a subtype of *User* who will be able to add new *Books* with

- Genre 
- Title 
- page-count
- Average Rating.

This project is of interest to me because I enjoy reading and I would like to understand how a website like goodreads
might make its recomendation system. 


## User Stories:
- I want to be able to add a *Book* with a Title, Genre, and Page-count to liberary.
- I want to be able to list a book as read to a User.
- I want to be able to rate a book and have it update on the Average-Rating of the book
- I want to let a user write a review for a book that connects to their account.
- I want to let a user see the list of books they have read.
- I want to let the user search for a list of books by author, title, or genre.

- I want the user to be able to save the state of the library(and all its books), user (and its users), and reviews

- I want the user to be able to reload the state of the entire application if they wish.

- for the GUI, I want a user to be able to add Books to the "read Books" part of their user class.

- for the GUI, I want an author to be able to add Books to the library.

- For the GUI, I want the User to be able to see the books they read.

- for the GUI, I want the user to be able to load data from the JSON via a button and save it via a button.


# Instructions for End User

- If you are an author you can add a book into the libray with the "Add Book" button and the connected Jframe.

- You can add read books to the users list of read books by clicking the view library button and when you see a book you like clicking adde to read books. 

- you can view all books in read books by clicking view read books button.

- You can view my visual elemnt by loading the GUI and viewing the BookGUI panel with the image.

- You can save the state of my application by clicking the "Save data to JSON button"

- You can reload the state of my application by clicking the "Load Data from JSON Button."


## Phase 4 Task 2
Fri Mar 28 13:54:19 PDT 2025
Author: AuthorID: 5 Added to Library book: title
Fri Mar 28 13:54:19 PDT 2025
Book: title by Author added to a library.
Fri Mar 28 13:54:21 PDT 2025
Author: AuthorID: 5 Added to Library book: title
Fri Mar 28 13:54:26 PDT 2025
Author: AuthorID: 5 Added to Library book: second book
Fri Mar 28 13:54:26 PDT 2025
Book: second book by Author added to a library.
Fri Mar 28 13:54:30 PDT 2025
The book title was read by 5
Fri Mar 28 13:54:34 PDT 2025
The book second book was read by 5


## Phase 4: Task 3
First, as it stands, I am relying on nesting objects into other objects. This is fine for Library or User, but in cases like Review or User who hold either a single or multiple other objects, it can pose an issue. I would refactor the code so that Books were only in the Library, users were only in Users, and the other objects reference them by things like ID.


The relationship between the Author and User classes presents some issues where I would refactor them both by using an abstract User class. So, turn User into something like normalUser, which extends User, and Author would still extend User, but as an abstract. Otherwise I might want to either incorporate Recommender into another Class like Library or else combine it with a few aspects of another class like User to create a more useful class perhaps reforming Users into a class that performs effects on a collection of users, which I would separate, rather then being both the collection and the thing that affects the collection.
