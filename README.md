# Personal Library Manager

Name: Bashley Rovidel V. Codilla

Section: CSIT - G7

## Overview
This is the Java Swing for a desktop app I have built in IntelliJ IDEA to help manage or organize some personal book collection. I can add the title of the book, can add the author os the book, can add the year of the book, and as well as the genre of the book. I can also search and clear the books by title or author and I can also edit its rows and delete a row, and it also lets the users borrow and return the books while checking for invalid inputs to avoid some errors.
## Features
- It displays books in a table with their ID, title, author, year, genre, and the availability of the book.
- It allows the users of the app to add books by entering the title, author, year, and also selecting a genre.
- It allows the users to edit selected books or delete them after a confirmation yes or no message.
- Can search items by title or author and can also reset the table with the Clear button on the app.
- It can borrow available books by entering the user's name and return the books when they're finished.
- It shows a warning messages for an empty inputs and also invalid years. It can also let the users to double-click a row to view the book's details.

## How to Run the App
1. Open the `LibraryManager` project in IntelliJ IDEA.
2. Open the files  `src/com/library/Main.java`.
3. Run `Main.java` by clicking the green triangle or click`Shift + F10`.

## Project Structure
- `com.library.model` – `LibraryItem`, `Book`, `Magazine`, `Borrowable`
- `com.library.service` – `Library`
- `com.library.ui` – `MainFrame`
- `com.library` – `Main`

## UML Diagram
![UML Diagram](docs/uml.png)

## Screenshot
![App Screenshot](docs/screenshot.png)

## Reflection
My reflection for this project is that it helped me understand how the different OOP concepts work together with a lot of files with parent classes in an actual application. At first though, I only knew these concepts from the codechum lessons or the review lessons, but applying them to my project Library Manager made them easier to understand these. I learned how the file LibraryItem can be the base for the Book and the Magazine, how private fields help protects the datas, and how methods like getDetails() can work differently depending on the object of it. I also understood how an interface like the Borrowable can be used to do actions that a book should like support it.

One of the challenging parts for me is that connecting the buttons and making sure every of the feature worked properly. There are times when I thought the code was already correct, but the app would not respond the way I expecting it to do and did some debugs for it. I had to check the methods of it, the event listeners, and also the table selections to find out what was missing for it. Handling some invalid inputs was also something that I had to make do of, especially when adding, editing, deleting, or borrowing some books. It took a lot of some testing for me and some adjustments before everything in the app  started working as I expected it to be working.

Overall, I learned that there are still more about Java Swing and how to organize a project into different classes and its packages for a file. I also became more comfortable using the IntelliJ IDEA and GitHub to manage my changes. I already experienced GITHUB when I was 1st year because our professor before taught us on how to use it, commit in terminals and also how to make a repository for a project. This project taught me that programming is not just about writing some code codes and making it run. It also takes patience, testing, and understanding to be learned on how each part of the code or a program connects to some other codes or files of it.