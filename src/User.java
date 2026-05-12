import java.util.List;
import java.util.UUID;

public class User {
    UUID id;
    String userName;
    List<Book> borrowedBooks;

    public User(List<Book> borrowedBooks, UUID id, String userName) {
        this.borrowedBooks = borrowedBooks;
        this.id = id;
        this.userName = userName;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void listBorrowedBooks() {
        for (int x = 0; x < this.borrowedBooks.size(); x++) {
            System.out.print(" { id: ");
            System.out.print(this.borrowedBooks.get(x).id);
            System.out.print(" , title : ");
            System.out.print(this.borrowedBooks.get(x).title);
            System.out.print(" , author : ");
            System.out.print(this.borrowedBooks.get(x).author);
            System.out.print(" , available : ");
            System.out.print(this.borrowedBooks.get(x).available);
            System.out.print(" } ");


        }
    }

    public void setBorrowedBooks(List<Book> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    Book borrowBook(Book book) {
        // TODO check if book isAvailable in library
        this.borrowedBooks.add(book);
        return book;
    }

    Book returnBook(Book book) {
        // TODO check if book is a part of this library
        this.borrowedBooks.remove(book);
        return book;
    }

    @Override
    public String toString() {
        return "User{" +
                "borrowedBooks=" + borrowedBooks +
                ", id=" + id +
                ", userName='" + userName + '\'' +
                '}';
    }
}
