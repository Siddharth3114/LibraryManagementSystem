package com.librarymanagement.dao;
import com.librarymanagement.model.User;
import com.librarymanagement.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class UserDAO {
    public boolean addUser(User user){
        String sql="INSERT INTO users (name,role) VALUES (?,?)";
        try (Connection conn=DBConnection.getConnection();
        PreparedStatement stmt= conn.prepareStatement(sql)){
            stmt.setString(1,user.getName());
            stmt.setString(2,user.getRole());
            return stmt.executeUpdate()>0;
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    public User getUserById(int id){
        String sql="SELECT * FROM users WHERE id= ?";
        User user=null;
        try (Connection conn=DBConnection.getConnection();
             PreparedStatement stmt= conn.prepareStatement(sql)){
            stmt.setInt(1,id);
            ResultSet rs= stmt.executeQuery();
            if(rs.next()){
                user=new User(rs.getInt("id"),rs.getString("name"), rs.getString("role"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }
    public List<User> getAllUsers(){
        List<User> users=new ArrayList<>();
        String sql="SELECT * FROM users";
        try (Connection conn=DBConnection.getConnection();
             PreparedStatement stmt= conn.prepareStatement(sql);
             ResultSet rs= stmt.executeQuery()){
            while (rs.next()){
                User user=new User(rs.getInt("id"), rs.getString("name"), rs.getString("role"));
                users.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }
    public void updateUser(User user){
        String sql="UPDATE users SET name= ?, role= ? WHERE id= ?";
        try (Connection conn=DBConnection.getConnection();
             PreparedStatement stmt= conn.prepareStatement(sql)){
            stmt.setString(1,user.getName());
            stmt.setString(2,user.getRole());
            stmt.setInt(3,user.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void deleteUser(int id){
        String sql="DELETE FROM users WHERE id= ?";
        try (Connection conn=DBConnection.getConnection();
             PreparedStatement stmt= conn.prepareStatement(sql)){
            stmt.setInt(1,id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
