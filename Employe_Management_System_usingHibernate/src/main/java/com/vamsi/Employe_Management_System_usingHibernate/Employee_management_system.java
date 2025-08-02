package com.vamsi.Employe_Management_System_usingHibernate;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.awt.event.ActionListener;
import java.util.Scanner;
import java.awt.event.ActionEvent;

public class Employee_management_system extends JFrame {
    private static final long serialVersionUID = 1L;
    Scanner sc = new Scanner(System.in);
    static SessionFactory factory = null;

    static {
        factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Employee_management_system frame = new Employee_management_system();
            frame.setVisible(true);
        });
    }

    public Employee_management_system() {
        setTitle("Employee Management System");
        setSize(500, 400);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout(20, 20));

        // ===== Heading =====
        JLabel headingLabel = new JLabel("Employee Management System", JLabel.CENTER);
        headingLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headingLabel.setBorder(new EmptyBorder(20, 0, 10, 0));
        getContentPane().add(headingLabel, BorderLayout.NORTH);

        // ===== Buttons Panel =====
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(4, 1, 15, 15));
        buttonPanel.setBorder(new EmptyBorder(10, 100, 10, 100)); // Padding around buttons

        JButton btnAdd = new JButton("Add Employee");
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Session session = factory.openSession();
                Transaction transaction = session.beginTransaction();

                System.out.println("Enter the Name:-");
                String name = sc.next();

                System.out.println("Enter the age:-");
                int age = sc.nextInt();

                System.out.println("Enter the address:-");
                String address = sc.next();

                System.out.println("Enter the marks:-");
                int marks = sc.nextInt();

                Employee emp = new Employee(name, age, address, marks);
                session.persist(emp);  
                System.out.println("Employee added successfully...");
                transaction.commit();
                session.close();
            }
        });

        JButton btnView = new JButton("View Employee");
        btnView.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Session session = factory.openSession();
                Transaction transaction = session.beginTransaction();

                System.out.println("Enter the id to get details:-");
                int id = sc.nextInt();
                Employee emp = session.get(Employee.class, id);
                if (emp != null)
                    System.out.println(emp);
                else
                    System.out.println("Invalid");

                transaction.commit();
                session.close();
            }
        });

        JButton btnUpdate = new JButton("Update Employee");
        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Session session = factory.openSession();
                Transaction transaction = session.beginTransaction();

                System.out.println("Performing updation:-");
                Employee emp = getEmployee();  

                System.out.println("Press 1 to update name");
                System.out.println("Press 2 to update age");
                System.out.println("Press 3 to update address");
                System.out.println("Press 4 to update marks");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Enter the name to update");
                        String name = sc.next();
                        emp.setName(name);
                        emp = session.merge(emp);  // ✅ FIXED
                        System.out.println(emp);
                        break;
                    case 2:
                        System.out.println("Enter the age to update");
                        int age = sc.nextInt();
                        emp.setAge(age);
                        emp = session.merge(emp);  // ✅ FIXED
                        System.out.println(emp);
                        break;
                    case 3:
                        System.out.println("Enter the address to update");
                        String address = sc.next();
                        emp.setAddress(address);
                        emp = session.merge(emp);  // ✅ FIXED
                        System.out.println(emp);
                        break;
                    case 4:
                        System.out.println("Enter the marks to update");
                        int marks = sc.nextInt();
                        emp.setMarks(marks);
                        emp = session.merge(emp);  // ✅ FIXED
                        System.out.println(emp);
                        break;
                    default:
                        System.out.println("Wrong choice, choose correct one...");
                        break;
                }
                System.out.println("Employee updated successfully..");
                transaction.commit();
                session.close();
            }
        });

        JButton btnDelete = new JButton("Delete Employee");
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Session session = factory.openSession();
                Transaction transaction = session.beginTransaction();

                System.out.println("Performing deletion:-");
                Employee emp = getEmployee();  // ✅ FIXED to use defined method
                if (emp != null)
                    session.remove(emp);
                else
                    System.out.println("Invalid id entered");
                
                System.out.println("Employee deleted successfully....");
                transaction.commit();
                session.close();
            }
        });

        // Optional: set button fonts
        Font buttonFont = new Font("SansSerif", Font.PLAIN, 18);
        btnAdd.setFont(buttonFont);
        btnView.setFont(buttonFont);
        btnUpdate.setFont(buttonFont);
        btnDelete.setFont(buttonFont);

        // Add buttons to panel
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnView);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);

        // Add to main frame
        getContentPane().add(buttonPanel, BorderLayout.CENTER);
    }

    // ✅ Fixed and added helper method
    private Employee getEmployee() {
        Session session = factory.openSession();
        System.out.println("Enter the employee id:");
        int id = sc.nextInt();
        Employee emp = session.get(Employee.class, id);
        session.close();
        return emp;
    }
}
