package com.mycompany.studentinfosystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    private JTextField studentIdField;
    private JButton loginButton;

    public LoginFrame() {
        setTitle("Student Login");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        studentIdField = new JTextField(15);
        loginButton = new JButton("Login");

        JPanel panel = new JPanel();
        panel.add(new JLabel("Enter Student ID:"));
        panel.add(studentIdField);
        panel.add(loginButton);

        add(panel);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String id = studentIdField.getText().trim();
                if (!id.isEmpty()) {
                    dispose();
                    new MainMenuFrame(id).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Please enter your Student ID");
                }
            }
        });
    }
}
