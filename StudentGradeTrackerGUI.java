import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentGradeTrackerGUI extends JFrame {

    JTextField idField, nameField, gradeField;

    JButton addButton, reportButton;

    JTable table;

    DefaultTableModel model;

    JLabel averageLabel, highestLabel, lowestLabel;

    public StudentGradeTrackerGUI() {

        setTitle("Student Grade Tracker");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        // ================= TOP PANEL =================

        JPanel topPanel = new JPanel();
        topPanel.setLayout(null);
        topPanel.setPreferredSize(new Dimension(900, 380));
        topPanel.setBackground(new Color(15, 20, 40));

        // Title
        JLabel title = new JLabel("STUDENT GRADE TRACKER");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(Color.WHITE);
        title.setBounds(250, 10, 400, 40);
        topPanel.add(title);

        // Student ID
        JLabel idLabel = new JLabel("Student ID:");
        idLabel.setForeground(Color.WHITE);
        idLabel.setFont(new Font("Arial", Font.BOLD, 16));
        idLabel.setBounds(180, 70, 120, 30);
        topPanel.add(idLabel);

        idField = new JTextField();
        idField.setBounds(330, 70, 220, 35);
        idField.setFont(new Font("Arial", Font.PLAIN, 15));
        topPanel.add(idField);

        // Student Name
        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        nameLabel.setBounds(180, 120, 140, 30);
        topPanel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(330, 120, 220, 35);
        nameField.setFont(new Font("Arial", Font.PLAIN, 15));
        topPanel.add(nameField);

        // Student Grade
        JLabel gradeLabel = new JLabel("Student Marks:");
        gradeLabel.setForeground(Color.WHITE);
        gradeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gradeLabel.setBounds(180, 170, 140, 30);
        topPanel.add(gradeLabel);

        gradeField = new JTextField();
        gradeField.setBounds(330, 170, 220, 35);
        gradeField.setFont(new Font("Arial", Font.PLAIN, 15));
        topPanel.add(gradeField);

        // Add Student Button
        addButton = new JButton("Add Student");
        addButton.setBounds(220, 250, 220, 45);
        addButton.setFont(new Font("Arial", Font.BOLD, 18));
        addButton.setBackground(new Color(0, 153, 255));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createLineBorder(new Color(0,255,120),2));
        topPanel.add(addButton);

        // Generate Report Button
        reportButton = new JButton("Generate Report");
        reportButton.setBounds(480, 250, 220, 45);
        reportButton.setFont(new Font("Arial", Font.BOLD, 18));
        reportButton.setBackground(new Color(0, 180, 80));
        reportButton.setForeground(Color.WHITE);
        reportButton.setFocusPainted(false);
        addButton.setBorder(BorderFactory.createLineBorder(new Color(0,255,120),2));
        topPanel.add(reportButton);

        // Hover Effect
        addButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                addButton.setBackground(new Color(0, 204, 255));
                addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            public void mouseExited(MouseEvent e) {
                addButton.setBackground(new Color(0, 153, 255));
            }
        });

        reportButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                reportButton.setBackground(new Color(0, 220, 100));
                reportButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            public void mouseExited(MouseEvent e) {
                reportButton.setBackground(new Color(0, 180, 80));
            }
        });

        // ================= TABLE =================

        String[] columns = {
                "Student ID",
                "Student Name",
                "Marks",
                "Grade",
                "Percentage"
        };

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);

        table.setRowHeight(30);

        table.setFont(new Font("Arial", Font.PLAIN, 15));

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 15));

        JScrollPane scrollPane = new JScrollPane(table);

        // ================= BOTTOM PANEL =================

        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(3, 1));

        averageLabel = new JLabel("Average Score: ");
        averageLabel.setFont(new Font("Arial", Font.BOLD, 16));

        highestLabel = new JLabel("Highest Score: ");
        highestLabel.setFont(new Font("Arial", Font.BOLD, 16));

        lowestLabel = new JLabel("Lowest Score: ");
        lowestLabel.setFont(new Font("Arial", Font.BOLD, 16));

        bottomPanel.add(averageLabel);
        bottomPanel.add(highestLabel);
        bottomPanel.add(lowestLabel);

        // ================= ADD BUTTON ACTION =================

        addButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String id = idField.getText();
                String name = nameField.getText();

                double marks =
                        Double.parseDouble(gradeField.getText());

                String grade;

                if (marks >= 90) {
                    grade = "A";
                } else if (marks >= 75) {
                    grade = "B";
                } else if (marks >= 50) {
                    grade = "C";
                } else {
                    grade = "Fail";
                }

                double percentage = marks;

                model.addRow(new Object[]{
                        id,
                        name,
                        marks,
                        grade,
                        percentage + "%"
                });

                idField.setText("");
                nameField.setText("");
                gradeField.setText("");

                JOptionPane.showMessageDialog(
                        null,
                        "Student Added Successfully!"
                );
            }
        });

        // ================= REPORT BUTTON ACTION =================

        reportButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                int rowCount = model.getRowCount();

                if (rowCount == 0) {
                    JOptionPane.showMessageDialog(
                            null,
                            "No Student Data Found!"
                    );
                    return;
                }

                double total = 0;
                double highest = Double.MIN_VALUE;
                double lowest = Double.MAX_VALUE;

                for (int i = 0; i < rowCount; i++) {

                    double marks = Double.parseDouble(
                            model.getValueAt(i, 2).toString());

                    total += marks;

                    if (marks > highest) {
                        highest = marks;
                    }

                    if (marks < lowest) {
                        lowest = marks;
                    }
                }

                double average = total / rowCount;

                averageLabel.setText(
                        "Average Score: " + average);

                highestLabel.setText(
                        "Highest Score: " + highest);

                lowestLabel.setText(
                        "Lowest Score: " + lowest);
            }
        });

        // ================= ADD TO FRAME =================

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setVisible(true);
    }

    public static void main(String[] args) {

        new StudentGradeTrackerGUI();
    }
}