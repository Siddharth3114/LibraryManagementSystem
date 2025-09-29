package com.librarymanagement.ui;
import com.librarymanagement.model.Book;
import com.librarymanagement.model.User;
import com.librarymanagement.service.BookService;
import com.librarymanagement.service.UserService;
import com.librarymanagement.service.BorrowRecordService;
import javax.swing.*;
import java.awt.*;
import java.util.List;
public class BorrowBookForm extends JDialog{
    private BookService bookService;
    private UserService userService;
    private BorrowRecordService borrowRecordService;
    public BorrowBookForm(JFrame parent){
        super(parent,"Borrow Book",true);
        bookService=new BookService();
        userService=new UserService();
        borrowRecordService=new BorrowRecordService();
        setSize(400,200);
        setLocationRelativeTo(parent);
        setupForm();
        setVisible(true);
    }
    private void setupForm(){
        JPanel panel=new JPanel(new GridLayout(3,2,10,10));
        JLabel userLabel=new JLabel("Select User: ");
        JComboBox<User> userJComboBox=new JComboBox<>();
        JLabel bookLabel=new JLabel("Select Book: ");
        JComboBox<Book> bookJComboBox=new JComboBox<>();
        JButton borrowBtn=new JButton("Borrow");
        List<User> users=userService.getAllUsers();
        for(User u:users) userJComboBox.addItem(u);
        List<Book> books=bookService.getAllBooks();
        for(Book b:books){
            if(b.getAvailableCopies()>0){
                bookJComboBox.addItem(b);
            }
        }
        panel.add(userLabel);
        panel.add(userJComboBox);
        panel.add(bookLabel);
        panel.add(bookJComboBox);
        panel.add(new JLabel());
        panel.add(borrowBtn);
        add(panel);
        borrowBtn.addActionListener(e->{
            User selectedUser=(User) userJComboBox.getSelectedItem();
            Book selectedBook=(Book) bookJComboBox.getSelectedItem();
            if(selectedUser==null||selectedBook==null){
                JOptionPane.showMessageDialog(this,"Please select both a user and a book.");
                return;
            }
            boolean success=borrowRecordService.borrowBook(selectedUser.getId(),selectedBook.getId());
            if(success){
                JOptionPane.showMessageDialog(this,"Book borrowed successfully!");
                dispose();
            }else{
                JOptionPane.showMessageDialog(this,"Failed to borrow book (no copies left).");
            }
        });
    }
}
