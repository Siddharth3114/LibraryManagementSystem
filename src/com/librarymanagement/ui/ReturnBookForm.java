package com.librarymanagement.ui;
import com.librarymanagement.model.BorrowRecord;
import com.librarymanagement.service.BorrowRecordService;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class ReturnBookForm extends JDialog{
    private BorrowRecordService borrowRecordService;
    public ReturnBookForm(JFrame parent){
        super(parent,"Return Book",true);
        borrowRecordService=new BorrowRecordService();
        setSize(500,200);
        setLocationRelativeTo(parent);
        setupForm();
        setVisible(true);
    }
    private void setupForm(){
        JPanel panel=new JPanel(new GridLayout(2,2,10,10));
        JLabel borrowLabel=new JLabel("Select Borrow Record:");
        JComboBox<BorrowRecord> borrowRecordJComboBox=new JComboBox<>();
        List<BorrowRecord> allRecords=borrowRecordService.getAllRecords();
        List<BorrowRecord> activeRecords=allRecords.stream()
                .filter(borrowRecord -> "borrowed".equalsIgnoreCase(borrowRecord.getStatus()))
                .collect(Collectors.toList());
        for(BorrowRecord br:activeRecords){
            borrowRecordJComboBox.addItem(br);
        }
        JButton returnBookBtn=new JButton("Return Book");
        panel.add(borrowLabel);
        panel.add(borrowRecordJComboBox);
        panel.add(new JLabel());
        panel.add(returnBookBtn);
        add(panel);
        returnBookBtn.addActionListener(e->{
            BorrowRecord selectedRecord=(BorrowRecord) borrowRecordJComboBox.getSelectedItem();
            if(selectedRecord==null){
                JOptionPane.showMessageDialog(this,"Please select a borrow record.");
                return;
            }
            boolean success=borrowRecordService.returnBook(selectedRecord.getId());
            if(success) {
                JOptionPane.showMessageDialog(this, "Book return successfully!");
                dispose();
            }else{
                JOptionPane.showMessageDialog(this,"Failed to return book.");
            }
        });
    }
}
