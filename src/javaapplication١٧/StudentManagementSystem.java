/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication١٧;

/**
 *
 * @author alihayek
 */
import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    String firstName;
    String lastName;
    String id;
    String sex;
    double[] grades = new double[10];
    double gradeAverage;

    public Student(String firstName, String lastName, String id, String sex, double[] grades) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.sex = sex;
        this.grades = grades;
        calculateAverage();
    }

    public void calculateAverage() {
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        this.gradeAverage = sum / grades.length;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(id).append("\n");
        sb.append("Name: ").append(firstName).append(" ").append(lastName).append("\n");
        sb.append("Sex: ").append(sex).append("\n");
        sb.append("Grades: ");
        for (int i = 0; i < grades.length; i++) {
            sb.append("g").append(i + 1).append(": ").append(grades[i]).append(" ");
        }
        sb.append("\nAverage: ").append(gradeAverage).append("\n");
        return sb.toString();
    }
}

public class StudentManagementSystem extends JFrame {
    private List<Student> studentDatabase = new ArrayList<>();

    public StudentManagementSystem() {
        // Set up the frame
        setTitle("Student Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create the menu bar
        JMenuBar menuBar = new JMenuBar();

        // Create the File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem importItem = new JMenuItem("Import");
        JMenuItem exportItem = new JMenuItem("Export");
        JMenuItem exitItem = new JMenuItem("Exit");

        importItem.addActionListener(e -> importData());
        exportItem.addActionListener(e -> exportData());
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(importItem);
        fileMenu.add(exportItem);
        fileMenu.add(exitItem);

        // Create the Operations menu
        JMenu operationsMenu = new JMenu("Operations");
        JMenuItem addItem = new JMenuItem("Add a New Student");
        JMenuItem deleteItem = new JMenuItem("Delete a Student");
        JMenuItem searchItem = new JMenuItem("Search for a Student");
        JMenuItem modifyGradeItem = new JMenuItem("Modify a Given Grade");
        JMenuItem changeGradeItem = new JMenuItem("Change a Given Grade");
        JMenuItem displayAllItem = new JMenuItem("Display All Students");

        addItem.addActionListener(e -> addStudent());
        deleteItem.addActionListener(e -> deleteStudent());
        searchItem.addActionListener(e -> searchStudent());
        modifyGradeItem.addActionListener(e -> modifyGrade());
        changeGradeItem.addActionListener(e -> changeGrade());
        displayAllItem.addActionListener(e -> displayAllStudents());

        operationsMenu.add(addItem);
        operationsMenu.add(deleteItem);
        operationsMenu.add(searchItem);
        operationsMenu.add(modifyGradeItem);
        operationsMenu.add(changeGradeItem);
        operationsMenu.add(displayAllItem);

        // Add the menus to the menu bar
        menuBar.add(fileMenu);
        menuBar.add(operationsMenu);

        // Set the menu bar for the frame
        setJMenuBar(menuBar);
    }

    private void importData() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (Scanner scanner = new Scanner(file)) {
                studentDatabase.clear();
                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    String[] parts = line.split(",");
                    String firstName = parts[0];
                    String lastName = parts[1];
                    String id = parts[2];
                    String sex = parts[3];
                    double[] grades = new double[10];
                    for (int i = 0; i < 10; i++) {
                        grades[i] = Double.parseDouble(parts[4 + i]);
                    }
                    Student student = new Student(firstName, lastName, id, sex, grades);
                    studentDatabase.add(student);
                }
                JOptionPane.showMessageDialog(this, "Data imported successfully.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Failed to import data.");
            }
        }
    }

    private void exportData() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (PrintWriter writer = new PrintWriter(file)) {
                for (Student student : studentDatabase) {
                    writer.print(student.firstName + ",");
                    writer.print(student.lastName + ",");
                    writer.print(student.id + ",");
                    writer.print(student.sex + ",");
                    for (int i = 0; i < student.grades.length; i++) {
                        writer.print(student.grades[i] + (i < student.grades.length - 1 ? "," : ""));
                    }
                    writer.println();
                }
                JOptionPane.showMessageDialog(this, "Data exported successfully.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Failed to export data.");
            }
        }
    }

    private void addStudent() {
        String firstName = JOptionPane.showInputDialog("Enter First Name:");
        String lastName = JOptionPane.showInputDialog("Enter Last Name:");
        String id = JOptionPane.showInputDialog("Enter ID:");
        String sex = JOptionPane.showInputDialog("Enter Sex:");
        double[] grades = new double[10];
        for (int i = 0; i < 10; i++) {
            grades[i] = Double.parseDouble(JOptionPane.showInputDialog("Enter grade g" + (i + 1) + ":"));
        }
        Student student = new Student(firstName, lastName, id, sex, grades);
        studentDatabase.add(student);
        JOptionPane.showMessageDialog(this, "Student added successfully.");
    }

    private void deleteStudent() {
        String id = JOptionPane.showInputDialog("Enter the ID of the student to delete:");
        studentDatabase.removeIf(student -> student.id.equals(id));
        JOptionPane.showMessageDialog(this, "Student deleted successfully.");
    }

    private void searchStudent() {
        String id = JOptionPane.showInputDialog("Enter the ID of the student to search:");
        for (Student student : studentDatabase) {
            if (student.id.equals(id)) {
                JOptionPane.showMessageDialog(this, student.toString());
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Student not found.");
    }

    private void modifyGrade() {
        String id = JOptionPane.showInputDialog("Enter the ID of the student:");
        for (Student student : studentDatabase) {
            if (student.id.equals(id)) {
                int gradeIndex = Integer.parseInt(JOptionPane.showInputDialog("Enter the grade index to modify (1-10):")) - 1;
                double newGrade = Double.parseDouble(JOptionPane.showInputDialog("Enter the new grade:"));
                student.grades[gradeIndex] = newGrade;
                student.calculateAverage();
                JOptionPane.showMessageDialog(this, "Grade modified successfully.");
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Student not found.");
    }

    private void changeGrade() {
        modifyGrade();
    }

    private void displayAllStudents() {
        StringBuilder allStudents = new StringBuilder();
        for (Student student : studentDatabase) {
            allStudents.append(student.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(this, allStudents.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentManagementSystem app = new StudentManagementSystem();
            app.setVisible(true);
        });
    }
}
