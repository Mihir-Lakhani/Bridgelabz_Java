/*
Problem: Model a library and its books; implement the library class.
Input: Values passed to a constructor or method.
Work: Go through the values one step at a time.
Result: Other classes can read or use the result.
*/

package Java_ObjectMoldelingAndClassDiagram.ObjectModeling.AssistedProblems.LibraryAndBooks;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

class Library {
    private String name;

    ArrayList<Book> books = new ArrayList<>();

    Library(String name){
        this.name = name;
    }

    void addBook(Book book){
        books.add(book);
    }

    // Return name.
    public String getName() {
        return name;
    }

    void displayAllBooks(){
        // Visit each book in books.
        for (Book book : books){
            System.out.println(book.getTitle()+" ("+book.getAuthor()+")");
        }
    }
}