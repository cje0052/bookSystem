

void main() {

    Book book = new Book(new UUID(123, 123), "Ethan Matthews", true, "The Great Cromonacle");
    User user1 = new User(new ArrayList<Book>(), new UUID(123, 123), "cje0052");

    user1.borrowBook(book);
    user1.listBorrowedBooks();
  //  System.out.println(user1.toString());

}
