# Personal Library Manager

Name: Bashley Rovidel V. Codilla

Section: CSIT - G7

## Overview
This is the Java Swing desktop app I have built in IntelliJ IDEA to add book items in a personal library. I can add the titles, authors, date, and what kind of genre it is. I can also search and clear the books by title or author and I can also edit its rows and delete a row, and also to borrow and return the book details without the program crashing when someone enters invalid input for it.

## Features
- It displays items in a table with the ID, Title, Author, Year, Genre, and the Status if its available or not.
- It can add items using Title, Author, and Year text inputs and a Genre that can dropdown to a selection.
- It can edit if a row is selected or delete it after asking for a confirmation.
- Can search items by title or author and can also reset the table with the Clear button.
- It can let you borrow an available book using a borrower's name and return the book to mark it available again.
- It shows pop-up alerts for a blank title/author or the years outside 1450 to the current year, and it also shows the item details when double-clicking the row.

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
My reflection on this project is that it made me see that a
program can be much cleaner when the UI code is separated from the logic and its data.The trickiest part for me is that dealing with invalid inputs and the table selection cases so nothing crashes when running my program. One challenge is that Keeping the table in sync with the adding, editing, searching, or sorting took me a bit of time into doing trials and errors for the mapping view rows to model rows when sorting is turned on, and making sure blank fields, non-number years, or clicking edit/delete/borrow without selecting a row shows a warning instead of throwing an exception.

I also got more comfortable with the java Swing layouts and committing to github for changes in my code for smaller steps in IntelliJ instead of doing everything it all the end. It helped me connect OOP ideas to real code like `LibraryItem` as an abstract with `getDetails()`, the `Book` and `Magazine` for also extending it, private fields with validation inside setters, calling `getDetails()` and also polymorphism on double-click, `Borrowable` for borrowing and returning, and keeping the `Library` separate from the `MainFrame`. I was testing and running all to check if there's something wrong and I also double -checked everything if it works.