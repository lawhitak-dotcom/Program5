
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

/**
 * The Library class. Handles storage and retrieval of books.
 *
 * @author Luke Whitaker
 * @email lawhitak@mtu.edu
 *
 * @date 12/13/2026
 */

public class Library {

    private List<Book> books;

    // empty constructor
    public Library() {
       this.books = new ArrayList<>();
    }

    // constructor with a paramater of a list of books
    public Library(List<Book> books) {
       this.books = new ArrayList<>(books);
    }

    // method to take books from a file and put them into an array + constructor
    public void loadBooks(String filename) throws FileNotFoundException {
         Scanner input = new Scanner(new File(filename));
         int amount = Integer.parseInt(input.nextLine());
         books.clear();

         // goes through each book and gets each variable
         for (int i = 0; i < amount; i++) {
             int id = Integer.parseInt(input.nextLine());
             String title = input.nextLine();
             String author = input.nextLine();
             String keywordLine = input.nextLine();
             String[] keywordArray = keywordLine.split(",");
             List<String> keywords = new ArrayList<>();
             for (int j = 0; j < keywordArray.length; j++) {
                 keywords.add(keywordArray[j].trim());
             }
             // inserts it into a constructor
             Book book = new Book(title, author, id, keywords);
             // adds the put to the list
             books.add(book);
         }
         input.close();
    }

    // method to return the array of all the books
    public List<Book> getAllBooks() {
      return new ArrayList<>(books);
    }

    // method to get rid of a book from the array
    public void removeBook(Book book) {
      books.remove(book);
    }

    // method to get a book by its ID
    public Book getBookById(int id) {
      for (Book book : books) {
         if (book.getID() == id) {
            return book;
         }
      }

      return null;
    }

    // method to get every keyword that every book has without duplicates
    public List<String> getAllKeywords() {
      Set<String> keywords = new HashSet<>();

      for (Book book : books) {
         for (String keyword : book.getKeywords()) {
            keywords.add(keyword);
         }
      }

      return new ArrayList<>(keywords);
    }

    // method to return all the books made by the inputted author
    public List<Book> getAllBooksByAuthor(String author) {
      List<Book> results = new ArrayList<>();

      for (Book book : books) {
         if (book.getAuthor().equalsIgnoreCase(author)) {
            results.add(book);
         }
      }

      return results;
    }

    // method to return all the books with the inputted keyword
    public List<Book> getAllBooksWithKeyword(String keyword) {
      List<Book> results = new ArrayList<>();

      for (Book book : books) {
         for (String bookKeyword : book.getKeywords()) {
            if (bookKeyword.equalsIgnoreCase(keyword)) {
               results.add(book);
               break;
            }
         }
      }

      return results;
    }

    // method to get all books with the inputted title
    public List<Book> getAllBooksWithTitleLike(String title) {
      List<Book> results = new ArrayList<>();

      for (Book book : books) {
         if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
            results.add(book);
         }
      }

      return results;
    }
}
