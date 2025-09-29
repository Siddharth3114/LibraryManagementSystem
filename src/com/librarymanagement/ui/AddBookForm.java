package com.librarymanagement.ui;
import com.librarymanagement.service.BookService;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyListener;

public class AddBookForm extends JDialog{
    private BookService bookService;
    public AddBookForm(JFrame parent){
        super(parent,"Add Book",true);
        bookService=new BookService();
        setSize(350,250);
        setLocationRelativeTo(parent);
        setupForm();
        setVisible(true);
    }
    private void setupForm(){
        JPanel panel=new JPanel(new GridLayout(4,2,10,10));
        JLabel titleLabel=new JLabel("Title:");
        JTextField titleField=new JTextField();
        JLabel authorLabel=new JLabel("Author:");
        JTextField authorField=new JTextField();
        JLabel totalLabel=new JLabel("Total Copies:");
        JTextField totalField=new JTextField();
        JButton addBtn=new JButton("Add");
        addBtn.addActionListener(e -> {
            String title=titleField.getText().trim();
            String author=authorField.getText().trim();
            try {
                int totalCopies=Integer.parseInt(totalField.getText().trim());
                bookService.addBook(title,author,totalCopies);
                JOptionPane.showMessageDialog(this,"Book added successfully!");
                dispose();
            } catch (NumberFormatException ex){
                JOptionPane.showMessageDialog(this,"Enter s valid number for copies.");
            }
        });
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,10,20));
        panel.add(titleLabel);
        panel.add(titleField);
        panel.add(authorLabel);
        panel.add(authorField);
        panel.add(totalLabel);
        panel.add(totalField);
        panel.add(new JLabel());
        panel.add(addBtn);
        add(panel);
    }
}
