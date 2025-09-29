package com.librarymanagement.ui;
import com.librarymanagement.model.User;
import com.librarymanagement.service.UserService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class ListUsersForm extends JDialog{
    private UserService userService;
    public ListUsersForm(JFrame parent){
        super(parent,"List of Users",true);
        this.userService=new UserService();
        setSize(500,300);
        setLocationRelativeTo(parent);
        setupTable();
        setVisible(true);
    }
    private void setupTable(){
        List<User> users=userService.getAllUsers();
        String[] columnNames={"ID","Name","Role"};
        DefaultTableModel model=new DefaultTableModel(columnNames,0);
        for(User user:users){
            Object[] row={
                    user.getId(),
                    user.getName(),
                    user.getRole()
            };
            model.addRow(row);
        }
        JTable table=new JTable(model);
        JScrollPane scrollPane=new JScrollPane(table);
        add(scrollPane,BorderLayout.CENTER);
    }
}
