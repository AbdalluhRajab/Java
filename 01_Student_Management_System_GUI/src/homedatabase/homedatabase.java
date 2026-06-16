/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package homedatabase;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.sql.*;
import javax.swing.text.*;

public class homedatabase extends JFrame {
    private JMenuBar menuBar;
    private JMenu fileMenu, operationsMenu;
    private JMenuItem importItem, exportItem, exitItem;
    private JMenuItem addStudentItem, deleteStudentItem, searchStudentItem, modifyGradeItem, displayAllItem ,changeGradeItem;

    private Connection connection;

   public homedatabase() {
    setTitle("Student Management System");
    setSize(900, 500);
    setLocationRelativeTo(null);
    setDefaultCloseOperation(EXIT_ON_CLOSE);

  
    JPanel mainPanel = new JPanel();
    mainPanel.setBackground(new Color(245, 245, 245)); 
    mainPanel.setLayout(new BorderLayout());
    setContentPane(mainPanel);

   
    menuBar = new JMenuBar();
    menuBar.setBackground(new Color(220, 220, 220)); 

    fileMenu = new JMenu("File");
    importItem = new JMenuItem("Import");
    exportItem = new JMenuItem("Export");
    exitItem = new JMenuItem("Exit");
    fileMenu.add(importItem);
    fileMenu.add(exportItem);
    fileMenu.add(exitItem);

    operationsMenu = new JMenu("Operations");
    addStudentItem = new JMenuItem("Add a new student");
    deleteStudentItem = new JMenuItem("Delete a student");
    searchStudentItem = new JMenuItem("Search for a student");
    modifyGradeItem = new JMenuItem("Modify a grade");
    changeGradeItem = new JMenuItem("Change a grade");
    displayAllItem = new JMenuItem("Display All Students");
    operationsMenu.add(addStudentItem);
    operationsMenu.add(deleteStudentItem);
    operationsMenu.add(searchStudentItem);
    operationsMenu.add(modifyGradeItem);
    operationsMenu.add(changeGradeItem);
    operationsMenu.add(displayAllItem);

    menuBar.add(fileMenu);
    menuBar.add(operationsMenu);
    setJMenuBar(menuBar);
    
    initializeDatabaseConnection();

    importItem.addActionListener(e -> importData());
    exportItem.addActionListener(e -> exportData());
    exitItem.addActionListener(e -> System.exit(0));
    addStudentItem.addActionListener(e -> addStudent());
    deleteStudentItem.addActionListener(e -> deleteStudent());
    searchStudentItem.addActionListener(e -> searchStudent());
    modifyGradeItem.addActionListener(e -> modifyGrade());
    changeGradeItem.addActionListener(e -> changeGrade());
    displayAllItem.addActionListener(e -> displayAllStudents());
}


    private void initializeDatabaseConnection() {
        try {
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            connection = DriverManager.getConnection("jdbc:odbc:Ma");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    private void importData() {
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showOpenDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] fields = line.split(",");
                    int total = 0;

                    for (int i = 4; i < 9; i++) {
                        total += Integer.parseInt(fields[i]);
                    }
                    double avg = total / 5.0;

                    PreparedStatement pstmt = connection.prepareStatement(
                            "INSERT INTO students (ID, FName, LName, Sex, g1, g2, g3, g4, g5, AVG) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
                    );
                    pstmt.setInt(1, Integer.parseInt(fields[0]));
                    pstmt.setString(2, fields[1]);
                    pstmt.setString(3, fields[2]);
                    pstmt.setString(4, fields[3]);

                    for (int i = 4; i < 9; i++) {
                        pstmt.setInt(i + 1, Integer.parseInt(fields[i]));
                    }

                    pstmt.setDouble(10, avg);
                    pstmt.executeUpdate();
                }
            } catch (IOException | SQLException | NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    private void exportData() {
        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showSaveDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                Statement stmt = connection.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM students");
                while (rs.next()) {
                    StringBuilder line = new StringBuilder();

                    line.append(rs.getInt("ID")).append(",")
                            .append(rs.getString("FName")).append(",")
                            .append(rs.getString("LName")).append(",")
                            .append(rs.getString("Sex"));

                    for (int i = 1; i <= 5; i++) {
                        line.append(",").append(rs.getInt("g" + i));
                    }

                    line.append(",").append(rs.getDouble("AVG"));

                    writer.write(line.toString());
                    writer.newLine();
                }
            } catch (IOException | SQLException e) {
                e.printStackTrace();
            }
        }
    }

    private void addStudent() {
    String id;

    while (true) {
       
        JTextField idField = new JTextField();
        ((AbstractDocument) idField.getDocument()).setDocumentFilter(new NumericDocumentFilter());

        int result = JOptionPane.showConfirmDialog(this, idField, "Enter ID (numbers only)", JOptionPane.OK_CANCEL_OPTION);
        if (result != JOptionPane.OK_OPTION) return;
        id = idField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID cannot be empty!", "Error", JOptionPane.ERROR_MESSAGE);
            continue;
        }

        try {
         
            PreparedStatement checkStmt = connection.prepareStatement("SELECT ID FROM students WHERE ID = ?");
            checkStmt.setInt(1, Integer.parseInt(id));
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Error: ID already exists! Please enter a different ID.", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                continue; 
            } else {
                break; 
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }
    }

    String fname = JOptionPane.showInputDialog(this, "Enter First Name:");
    if (fname == null) return;

    String lname = JOptionPane.showInputDialog(this, "Enter Last Name:");
    if (lname == null) return;

    String sex;
    while (true) {
        sex = JOptionPane.showInputDialog(this, "Enter Sex (M/F):");
        if (sex == null) return;
        sex = sex.trim().toUpperCase();
        if (sex.equals("M") || sex.equals("F")) break;
        JOptionPane.showMessageDialog(this, "Sex must be M or F only!", "Error", JOptionPane.ERROR_MESSAGE);
    }

    String[] grades = new String[5];
    int total = 0;
    for (int i = 0; i < 5; i++) {
        while (true) {
            grades[i] = JOptionPane.showInputDialog(this, "Enter grade g" + (i + 1) + " (0–100):");
            if (grades[i] == null) return;
            try {
                int gradeVal = Integer.parseInt(grades[i]);
                if (gradeVal < 0 || gradeVal > 100) {
                    JOptionPane.showMessageDialog(this, "Grade must be between 0 and 100!", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    total += gradeVal;
                    break;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Grade must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    double avg = total / 5.0;

    try {
        PreparedStatement pstmt = connection.prepareStatement(
                "INSERT INTO students (ID, FName, LName, Sex, g1, g2, g3, g4, g5, AVG) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"
        );
        pstmt.setInt(1, Integer.parseInt(id));
        pstmt.setString(2, fname);
        pstmt.setString(3, lname);
        pstmt.setString(4, sex);

        for (int i = 0; i < 5; i++) {
            pstmt.setInt(i + 5, Integer.parseInt(grades[i]));
        }

        pstmt.setDouble(10, avg);
        pstmt.executeUpdate();

        JOptionPane.showMessageDialog(this, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error adding student: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}

    private void deleteStudent() {
    String id = JOptionPane.showInputDialog(this, "Enter ID of student to delete:");
    if (id == null) return; 

    try {

        PreparedStatement checkStmt = connection.prepareStatement("SELECT ID FROM students WHERE ID = ?");
        checkStmt.setInt(1, Integer.parseInt(id));
        ResultSet rs = checkStmt.executeQuery();

        if (!rs.next()) {
            JOptionPane.showMessageDialog(this, "Student not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

     
        PreparedStatement pstmt = connection.prepareStatement("DELETE FROM students WHERE ID = ?");
        pstmt.setInt(1, Integer.parseInt(id));
        pstmt.executeUpdate();

        JOptionPane.showMessageDialog(this, "Student deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "ID must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

    private void searchStudent() {
        String id = JOptionPane.showInputDialog(this, "Enter ID of student to search:");
        try {
            PreparedStatement pstmt = connection.prepareStatement("SELECT * FROM students WHERE ID = ?");
            pstmt.setInt(1, Integer.parseInt(id));
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                String studentInfo = "ID: " + rs.getInt("ID") +
                        "\nFirst Name: " + rs.getString("FName") +
                        "\nLast Name: " + rs.getString("LName") +
                        "\nSex: " + rs.getString("Sex");
                for (int i = 1; i <= 5; i++) {
                    studentInfo += "\nGrade g" + i + ": " + rs.getInt("g" + i);
                }
                JOptionPane.showMessageDialog(this, studentInfo, "Student Information", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Student not found.", "Search Result", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void modifyGrade() {
    while (true) {
        String id = JOptionPane.showInputDialog(this, "Enter ID of student:");
        if (id == null) return; 

        try {
            PreparedStatement pstmt = connection.prepareStatement("SELECT * FROM students WHERE ID = ?");
            pstmt.setInt(1, Integer.parseInt(id));
            ResultSet rs = pstmt.executeQuery();

            if (!rs.next()) {
                JOptionPane.showMessageDialog(this, "Student not found. Please enter a valid ID.", "Error", JOptionPane.ERROR_MESSAGE);
                continue; 
            }

            int gradeNum;
            while (true) {
                String gradeNumber = JOptionPane.showInputDialog(this, "Enter grade number to modify (1-5):");
                if (gradeNumber == null) return;
                try {
                    gradeNum = Integer.parseInt(gradeNumber);
                    if (gradeNum >= 1 && gradeNum <= 5) break;
                    else JOptionPane.showMessageDialog(this, "Grade number must be between 1 and 5!", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Grade number must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

            int originalGrade = rs.getInt("g" + gradeNum);

            int delta;
            while (true) {
                String deltaStr = JOptionPane.showInputDialog(this, "Enter points to add/subtract (-10 to 10):");
                if (deltaStr == null) return;
                try {
                    delta = Integer.parseInt(deltaStr);
                    if (delta < -10 || delta > 10) {
                        JOptionPane.showMessageDialog(this, "You can only change the grade by ±10 points!", "Error", JOptionPane.ERROR_MESSAGE);
                    } else if (originalGrade + delta < 0 || originalGrade + delta > 100) {
                        JOptionPane.showMessageDialog(this, "Resulting grade must be between 0 and 100!", "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        break;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Input must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

            int newGrade = originalGrade + delta;

            
            pstmt = connection.prepareStatement("UPDATE students SET g" + gradeNum + " = ? WHERE ID = ?");
            pstmt.setInt(1, newGrade);
            pstmt.setInt(2, Integer.parseInt(id));
            pstmt.executeUpdate();

           
            pstmt = connection.prepareStatement("SELECT g1, g2, g3, g4, g5 FROM students WHERE ID = ?");
            pstmt.setInt(1, Integer.parseInt(id));
            rs = pstmt.executeQuery();
            if (rs.next()) {
                int total = 0;
                for (int i = 1; i <= 5; i++) total += rs.getInt("g" + i);
                double avg = total / 5.0;

                pstmt = connection.prepareStatement("UPDATE students SET AVG = ? WHERE ID = ?");
                pstmt.setDouble(1, avg);
                pstmt.setInt(2, Integer.parseInt(id));
                pstmt.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Grade updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            break; 

        } catch (SQLException e) {
            e.printStackTrace();
            break;
        }
    }
}

    private void changeGrade() {
       int id;
    while (true) {
        String idStr = JOptionPane.showInputDialog(this, "Enter ID of student:");
        if (idStr == null) return; 
        try {
            id = Integer.parseInt(idStr);
            PreparedStatement checkStmt = connection.prepareStatement("SELECT * FROM students WHERE ID = ?");
            checkStmt.setInt(1, id);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                break; 
            } else {
                JOptionPane.showMessageDialog(this, "Student not found. Enter an existing ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException | SQLException e) {
            JOptionPane.showMessageDialog(this, "Invalid input. Enter numeric ID.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    int gradeNumber;
    while (true) {
        String gradeStr = JOptionPane.showInputDialog(this, "Enter grade number to modify (1-5):");
        if (gradeStr == null) return;
        try {
            gradeNumber = Integer.parseInt(gradeStr);
            if (gradeNumber >= 1 && gradeNumber <= 5) break;
            else JOptionPane.showMessageDialog(this, "Enter a number from 1 to 5.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    while (true) {
    String newGradeStr = JOptionPane.showInputDialog(this, "Enter new grade (0-100):");
    if (newGradeStr == null) return;
    try {
        int newGrade = Integer.parseInt(newGradeStr);

        if (newGrade < 0 || newGrade > 100) {
            JOptionPane.showMessageDialog(this, "Grade must be between 0 and 100.", "Error", JOptionPane.ERROR_MESSAGE);
            continue; 
        }

        PreparedStatement pstmt = connection.prepareStatement("UPDATE students SET g" + gradeNumber + " = ? WHERE ID = ?");
        pstmt.setInt(1, newGrade);
        pstmt.setInt(2, id);
        pstmt.executeUpdate();

       
        pstmt = connection.prepareStatement("SELECT g1, g2, g3, g4, g5 FROM students WHERE ID = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        if (rs.next()) {
            int total = 0;
            for (int i = 1; i <= 5; i++) total += rs.getInt("g" + i);
            double avg = total / 5.0;
            pstmt = connection.prepareStatement("UPDATE students SET AVG = ? WHERE ID = ?");
            pstmt.setDouble(1, avg);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        }

        JOptionPane.showMessageDialog(this, "Grade updated successfully.");
        break;
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Enter a valid numeric grade.", "Error", JOptionPane.ERROR_MESSAGE);
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
  }

    private void updateAverage(int id) throws SQLException {
    PreparedStatement pstmt = connection.prepareStatement("SELECT g1, g2, g3, g4, g5 FROM students WHERE ID = ?");
    pstmt.setInt(1, id);
    ResultSet rs = pstmt.executeQuery();
    if (rs.next()) {
        int total = 0;
        for (int i = 1; i <= 5; i++) {
            total += rs.getInt("g" + i);
        }
        double avg = total / 5.0;

        pstmt = connection.prepareStatement("UPDATE students SET AVG = ? WHERE ID = ?");
        pstmt.setDouble(1, avg);
        pstmt.setInt(2, id);
        pstmt.executeUpdate();
    }
}

    private void displayAllStudents() {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            JTable table = new JTable(buildTableModel(rs));
            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setPreferredSize(new Dimension(800, 400));
            JOptionPane.showMessageDialog(this, scrollPane, "All Students", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private javax.swing.table.DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();
        for (int i = 1; i <= columnCount; i++) {
            model.addColumn(metaData.getColumnName(i));
        }
        while (rs.next()) {
            Object[] row = new Object[columnCount];
            for (int i = 1; i <= columnCount; i++) {
                row[i - 1] = rs.getObject(i);
            }
            model.addRow(row);
        }
        return model;
    }
   
    class NumericDocumentFilter extends DocumentFilter {
    @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) 
            throws BadLocationException {
        if (string != null && string.matches("\\d+")) {
            super.insertString(fb, offset, string, attr);
        }
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) 
            throws BadLocationException {
        if (text != null && text.matches("\\d+")) {
            super.replace(fb, offset, length, text, attrs);
        }
    }
}

    public static void main(String[] args) {
        new homedatabase().setVisible(true);
    }
}