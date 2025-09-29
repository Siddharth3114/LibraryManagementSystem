package com.librarymanagement.ui;
import com.librarymanagement.service.UserService;
import javax.swing.*;
import java.awt.*;
public class AddUserForm extends JDialog{
    private UserService userService;
    public AddUserForm(JFrame parent){
        super(parent,"Add User",true);
        this.userService=new UserService();
        setSize(350,200);
        setLocationRelativeTo(parent);
        setupForm();
        setVisible(true);
    }
    private void setupForm(){
        JPanel panel=new JPanel(new GridLayout(3,2,10,10));
        JLabel nameLabel=new JLabel("Name:");
        JTextField nameField=new JTextField();
        JLabel roleLabel=new JLabel("Role:");
        JTextField roleField=new JTextField();
        JButton addBtn=new JButton("Add User");
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(roleLabel);
        panel.add(roleField);
        panel.add(new JLabel());
        panel.add(addBtn);
        add(panel);
        addBtn.addActionListener(e->{
            String name=nameField.getText().trim();
            String role=roleField.getText().trim();
            if(name.isEmpty()||role.isEmpty()){
                JOptionPane.showMessageDialog(this,"Both fields are required.");
            }
            userService.addUser(name,role);
            JOptionPane.showMessageDialog(this,"User added successfully!");
            dispose();
        });
    }
}
