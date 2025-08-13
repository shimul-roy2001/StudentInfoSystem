package com.mycompany.studentinfosystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenuFrame extends JFrame {
    private String loggedInId;
    private StudentManager manager;

    public MainMenuFrame(String studentId) {
        this.loggedInId = studentId;
        this.manager = new StudentManager();

        setTitle("Main Menu - Logged in as: " + studentId);
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton addBtn = new JButton("Add Student");
        JButton viewBtn = new JButton("View Students");
        JButton searchBtn = new JButton("Search Student");

        addBtn.addActionListener(e -> addStudent());
        viewBtn.addActionListener(e -> viewStudents());
        searchBtn.addActionListener(e -> searchStudent());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 10, 10));
        panel.add(addBtn);
        panel.add(viewBtn);
        panel.add(searchBtn);

        add(panel);
    }

    private void addStudent() {
        String name = JOptionPane.showInputDialog(this, "Enter Student Name:");
        String id = JOptionPane.showInputDialog(this, "Enter Student ID:");
        if (name != null && id != null && !name.isEmpty() && !id.isEmpty()) {
            manager.addStudent(new Student(name, id));
            JOptionPane.showMessageDialog(this, "Student Added!");
        }
    }

    private void viewStudents() {
        java.util.List<Student> students = manager.getAllStudents();
        StringBuilder sb = new StringBuilder("Student List:\n");
        for (Student s : students) {
            sb.append(s.getName()).append(" - ").append(s.getId()).append("\n");
        }
        JOptionPane.showMessageDialog(this, sb.toString());
    }

    private void searchStudent() {
        String id = JOptionPane.showInputDialog(this, "Enter Student ID to search:");
        Student s = manager.findStudent(id);
        if (s != null) {
            JOptionPane.showMessageDialog(this, "Found: " + s.getName() + " (" + s.getId() + ")");
        } else {
            JOptionPane.showMessageDialog(this, "No student found with ID " + id);
        }
    }
}
