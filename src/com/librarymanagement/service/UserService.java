package com.librarymanagement.service;
import com.librarymanagement.dao.UserDAO;
import com.librarymanagement.model.User;
import java.util.List;
public class UserService {
    private UserDAO userDAO;
    public UserService(){
        this.userDAO=new UserDAO();
    }
    public void addUser(String name,String role){
        User user=new User(name,role);
        userDAO.addUser(user);
    }
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }
    public User getUserById(int id){
        return userDAO.getUserById(id);
    }
    public void updateUser(int id,String name,String role){
        User user=new User(id,name,role);
        userDAO.updateUser(user);
    }
    public void deleteUser(int id){
        userDAO.deleteUser(id);
    }
}
