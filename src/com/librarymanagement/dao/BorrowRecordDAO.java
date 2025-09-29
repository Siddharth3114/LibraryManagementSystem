package com.librarymanagement.dao;
import com.librarymanagement.model.BorrowRecord;
import com.librarymanagement.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class BorrowRecordDAO {
    public boolean addBorrowRecord(BorrowRecord record){
        String sql="INSERT INTO borrow_records(user_id,book_id,borrow_date,status) VALUES (?,?,?,?)";
        try (Connection conn=DBConnection.getConnection();
        PreparedStatement stmt=conn.prepareStatement(sql)){
            stmt.setInt(1,record.getUserId());
            stmt.setInt(2,record.getBookId());
            stmt.setDate(3, Date.valueOf(record.getBorrowDate()));
            stmt.setString(4,record.getStatus());
            int rowsInserted=stmt.executeUpdate();
            return rowsInserted>0;
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }
    public boolean markAsReturned(int recordId, LocalDate returnDate){
        String sql="UPDATE borrow_records SET return_date=?,status='RETURNED' WHERE id=?";
        try (Connection conn=DBConnection.getConnection();
             PreparedStatement stmt=conn.prepareStatement(sql)){
            stmt.setDate(1, Date.valueOf(returnDate));
            stmt.setInt(2,recordId);
            int rowsUpdated=stmt.executeUpdate();
            return rowsUpdated>0;
        }catch (SQLException e){
            e.printStackTrace();
            return false;
        }
    }
    public List<BorrowRecord> getAllBorrowRecords(){
        List<BorrowRecord> records=new ArrayList<>();
        String sql="SELECT * FROM borrow_records";
        try (Connection conn=DBConnection.getConnection();
             PreparedStatement stmt=conn.prepareStatement(sql);
             ResultSet rs=stmt.executeQuery()){
            while (rs.next()){
                BorrowRecord record=new BorrowRecord();
                record.setId(rs.getInt("id"));
                record.setUserId(rs.getInt("user_id"));
                record.setBookId(rs.getInt("book_id"));
                record.setBorrowDate(rs.getDate("borrow_date").toLocalDate());
                Date returnDate=rs.getDate("return_date");
                record.setReturnDate(returnDate!=null ? returnDate.toLocalDate():null);
                record.setStatus(rs.getString("status"));
                records.add(record);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return records;
    }
    public List<BorrowRecord> getBorrowRecordsByUser(int userId){
        List<BorrowRecord> records=new ArrayList<>();
        String sql="SELECT * FROM borrow_records WHERE user_id= ?";
        try (Connection conn=DBConnection.getConnection();
             PreparedStatement stmt=conn.prepareStatement(sql)){
            stmt.setInt(1,userId);
            ResultSet rs=stmt.executeQuery();
            while (rs.next()){
                BorrowRecord record=new BorrowRecord(
                );
                records.add(record);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return records;
    }
}
