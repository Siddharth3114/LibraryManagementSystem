package com.librarymanagement.service;
import com.librarymanagement.dao.BookDAO;
import com.librarymanagement.model.Book;
import java.util.List;
public class BookService {
    private BookDAO bookDAO;
    public BookService(){
        this.bookDAO=new BookDAO();
    }
    public void addBook(String title, String author, int totalCopies){
        Book book=new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setTotalCopies(totalCopies);
        book.setAvailableCopies(totalCopies);
        bookDAO.addBook(book);
    }
    public List<Book> getAllBooks(){
        return bookDAO.getAllBooks();
    }
    public Book getBookById(int id){
        return bookDAO.getBookById(id);
    }
    public Book updateBook(Book book){
        bookDAO.updateBook(book);
        return book;
    }
    public Book deleteBook(int id){
        return bookDAO.deleteBook(id);
    }
}
