package com.librarymanagement.ui;
import javax.swing.*;
import java.awt.*;
public class LibraryMainFrame extends JFrame{
    public LibraryMainFrame(){
        setTitle("Library Management System");
        setSize(500,450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setupUI();
        setVisible(true);
    }
    private void setupUI() {
        setLayout(new BorderLayout(10,10));
        JLabel titleLabel=new JLabel("Library Management System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif",Font.BOLD,22));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10,0,0,0));
        add(titleLabel,BorderLayout.NORTH);
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));
        JButton addBookBtn = new JButton("Add Book");
        JButton listBookBtn = new JButton("List Books");
        JButton addUserBtn = new JButton("Add User");
        JButton listUserBtn = new JButton("List Users");
        JButton borrowBookBtn = new JButton("Borrow Book");
        JButton returnBookBtn = new JButton("Return Book");
        JButton listRecordsBtn = new JButton("View Borrow Records");
        JButton exitBtn = new JButton("Exit");
        addBookBtn.addActionListener(e -> new AddBookForm(this));
        listBookBtn.addActionListener(e->new ListBooksForm(this));
        addUserBtn.addActionListener(e->new AddUserForm(this));
        listUserBtn.addActionListener(e->new ListUsersForm(this));
        borrowBookBtn.addActionListener(e->new BorrowBookForm(this));
        returnBookBtn.addActionListener(e->new ReturnBookForm((this)));
        listRecordsBtn.addActionListener(e -> new ListRecordsForm(this));
        exitBtn.addActionListener(e -> System.exit(0));
        panel.add(addBookBtn);
        panel.add(listBookBtn);
        panel.add(addUserBtn);
        panel.add(listUserBtn);
        panel.add(borrowBookBtn);
        panel.add(returnBookBtn);
        panel.add(listRecordsBtn);
        panel.add(exitBtn);
        add(panel,BorderLayout.CENTER);
    }
}
