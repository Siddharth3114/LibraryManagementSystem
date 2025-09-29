package com.librarymanagement.ui;
import com.librarymanagement.model.Book;
import com.librarymanagement.service.BookService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class ListBooksForm extends JDialog{
    private BookService bookService;
    public ListBooksForm(JFrame parent){
        super(parent,"List of Books",true);
        this.bookService=new BookService();
        setSize(600,400);
        setLocationRelativeTo(parent);
        setupTable();
        setVisible(true);
    }
    public void setupTable(){
        List<Book> books=bookService.getAllBooks();
        String[] columnnames={"ID","Title","Author","Total Copies","Available Copies"};
        DefaultTableModel model=new DefaultTableModel(columnnames,0);
        for(Book book:books){
            Object[] row={
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getTotalCopies(),
                    book.getAvailableCopies()
            };
            model.addRow(row);
        }
        JTable table=new JTable(model);
        JScrollPane scrollPane=new JScrollPane(table);
        add(scrollPane,BorderLayout.CENTER);
    }
}
