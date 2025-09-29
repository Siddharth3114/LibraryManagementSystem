package com.librarymanagement.ui;
import com.librarymanagement.model.BorrowRecord;
import com.librarymanagement.service.BorrowRecordService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class ListRecordsForm extends JDialog {
    private BorrowRecordService recordService;
    public ListRecordsForm(JFrame parent){
        super(parent,"Borrow Records",true);
        recordService=new BorrowRecordService();
        setSize(700,300);
        setLocationRelativeTo(parent);
        setupTable();
        setVisible(true);
    }
    private void setupTable(){
        List<BorrowRecord> records=recordService.getAllRecords();
        String[] columnNames={"Record ID","User ID","Book ID","Borrow Date","Return Date","Status"};
        DefaultTableModel model=new DefaultTableModel(columnNames,0);
        for(BorrowRecord record: records){
            Object[] row={
                    record.getId(),
                    record.getUserId(),
                    record.getBookId(),
                    record.getBorrowDate(),
                    record.getReturnDate()!= null ? record.getReturnDate().toString():"Not Returned",
                    record.getStatus()
            };
            model.addRow(row);
        }
        JTable table=new JTable(model);
        JScrollPane scrollPane=new JScrollPane(table);
        add(scrollPane,BorderLayout.CENTER);
    }
}
