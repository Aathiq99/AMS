package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class AttendancePage extends JFrame {
    private String teacherName;
    private String selectedSubject;
    private ArrayList<String[]> studentList = new ArrayList<>();
    private JLabel titleLabel;
    private JComboBox<String> subjectDropdown;

    public AttendancePage(String teacherName) {
        this.teacherName = teacherName;

        // Dummy subjects per teacher
        List<String> subjects = switch (teacherName.toLowerCase()) {
            case "raj" -> List.of("Maths", "Computer Science");
            case "anita" -> List.of("Physics", "Environmental Science");
            case "kiran" -> List.of("Biology", "Health Education");
            default -> List.of("General Studies");
        };

        selectedSubject = subjects.get(0); // default

        // Dummy student list
        studentList.add(new String[]{"101", "Aditi Sharma"});
        studentList.add(new String[]{"102", "Rohan Verma"});
        studentList.add(new String[]{"103", "Meena Das"});
        studentList.add(new String[]{"104", "Vikram Sen"});
        studentList.add(new String[]{"105", "Simran Kaur"});

        setTitle("📋 Mark Attendance");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Gradient background
        JPanel backgroundPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(123, 104, 238), getWidth(), getHeight(), new Color(0, 191, 255));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(new BorderLayout());
        add(backgroundPanel);

        // Top panel with title, subject dropdown, and date
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        titleLabel = new JLabel("📘 Mark Attendance for " + selectedSubject, SwingConstants.LEFT);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        subjectDropdown = new JComboBox<>(subjects.toArray(new String[0]));
        subjectDropdown.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subjectDropdown.addActionListener(e -> {
            selectedSubject = subjectDropdown.getSelectedItem().toString();
            titleLabel.setText("📘 Mark Attendance for " + selectedSubject);
        });

        JPanel subjectPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        subjectPanel.setOpaque(false);
        subjectPanel.add(new JLabel("Subject:"));
        subjectPanel.add(subjectDropdown);

        JPanel datePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        datePanel.setOpaque(false);
        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        dateLabel.setForeground(Color.WHITE);

        JSpinner dateSpinner = new JSpinner(new SpinnerDateModel());
        dateSpinner.setEditor(new JSpinner.DateEditor(dateSpinner, "dd MMM yyyy"));
        dateSpinner.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        datePanel.add(dateLabel);
        datePanel.add(dateSpinner);

        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(subjectPanel, BorderLayout.WEST);
        topPanel.add(datePanel, BorderLayout.EAST);
        backgroundPanel.add(topPanel, BorderLayout.NORTH);

        // Table model
        DefaultTableModel model = new DefaultTableModel() {
            public Class<?> getColumnClass(int column) {
                return (column == 2) ? Boolean.class : String.class;
            }
        };
        model.addColumn("Roll No");
        model.addColumn("Name");
        model.addColumn("Present");

        for (String[] student : studentList) {
            model.addRow(new Object[]{student[0], student[1], Boolean.FALSE});
        }

        JTable table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        backgroundPanel.add(scrollPane, BorderLayout.CENTER);

        // Submit button
        JButton submitBtn = new JButton("✅ Submit Attendance");
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        submitBtn.setBackground(new Color(58, 123, 213));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFocusPainted(false);
        submitBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        submitBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        submitBtn.addActionListener(e -> {
            int rowCount = model.getRowCount();
            String selectedDate = ((JSpinner.DateEditor) dateSpinner.getEditor()).getFormat().format(dateSpinner.getValue());

            System.out.println("Attendance for " + selectedSubject + " on " + selectedDate + ":");
            for (int i = 0; i < rowCount; i++) {
                String roll = model.getValueAt(i, 0).toString();
                String name = model.getValueAt(i, 1).toString();
                boolean present = (Boolean) model.getValueAt(i, 2);
                System.out.println(roll + " - " + name + ": " + (present ? "Present" : "Absent"));
            }

            JOptionPane.showMessageDialog(this, "Attendance Submitted for " + selectedSubject + " on " + selectedDate + "!");
            dispose();
            new TimetablePage(teacherName);
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        bottomPanel.add(submitBtn);
        backgroundPanel.add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}