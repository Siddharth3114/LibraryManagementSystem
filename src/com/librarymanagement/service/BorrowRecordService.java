package com.librarymanagement.service;
import com.librarymanagement.dao.BorrowRecordDAO;
import com.librarymanagement.model.BorrowRecord;
import java.time.LocalDate;
import java.util.List;
public class BorrowRecordService {
    private BorrowRecordDAO borrowRecordDAO;
    public BorrowRecordService(){
        this.borrowRecordDAO=new BorrowRecordDAO();
    }
    public boolean borrowBook(int userId, int bookId){
        BorrowRecord record=new BorrowRecord();
        record.setUserId(userId);
        record.setBookId(bookId);
        record.setBorrowDate(LocalDate.now());
        record.setStatus("BORROWED");
        return borrowRecordDAO.addBorrowRecord(record);
    }
    public boolean returnBook(int recordId){
        LocalDate returnDate=LocalDate.now();
        return borrowRecordDAO.markAsReturned(recordId,returnDate);
    }
    public List<BorrowRecord> getAllRecords(){
        return borrowRecordDAO.getAllBorrowRecords();
    }
    public List<BorrowRecord> getRecordsByUser(int userId){
        return borrowRecordDAO.getBorrowRecordsByUser(userId);
    }
}
