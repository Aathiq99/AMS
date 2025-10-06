package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;

public class TimetablePage extends JFrame {

    private String teacherName;
    private String teacherSubject;

    private final String[][] timetableData = {
            {"9:00 - 10:00", "Maths"},
            {"10:00 - 11:00", "Physics"},
            {"11:00 - 12:00", "Chemistry"},
            {"1:00 - 2:00", "Biology"},
            {"2:00 - 3:00", "English"}
    };

    private HashMap<String, String> teacherSubjects = new HashMap<>();

    public TimetablePage(String teacherName) {
        this.teacherName = teacherName;

        teacherSubjects.put("raj", "Maths");
        teacherSubjects.put("anita", "Physics");
        teacherSubjects.put("kiran", "Biology");

        teacherSubject = teacherSubjects.getOrDefault(teacherName, "");

        setTitle("📘 Timetable - " + teacherName);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Gradient background panel
        JPanel backgroundPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(58, 123, 213), getWidth(), getHeight(), new Color(58, 213, 175));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(new BorderLayout());
        add(backgroundPanel);

        // Title
        JLabel title = new JLabel("📅 Your Teaching Schedule", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        backgroundPanel.add(title, BorderLayout.NORTH);

        // Timetable container
        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new BoxLayout(tablePanel, BoxLayout.Y_AXIS));
        tablePanel.setOpaque(false);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 100));

        for (String[] row : timetableData) {
            String time = row[0];
            String subject = row[1];

            JPanel card = new JPanel(new BorderLayout());
            card.setBackground(Color.WHITE);
            card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
            card.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createEmptyBorder(10, 10, 10, 10),
                    BorderFactory.createLineBorder(new Color(200, 200, 200), 1)
            ));
            card.setLayout(new GridLayout(1, 3));

            JLabel timeLabel = new JLabel("🕒 " + time);
            timeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            timeLabel.setHorizontalAlignment(SwingConstants.CENTER);

            JLabel subjectLabel = new JLabel("📘 " + subject);
            subjectLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            subjectLabel.setHorizontalAlignment(SwingConstants.CENTER);

            JButton takeAttendanceBtn = new JButton("Take Attendance");
            takeAttendanceBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
            takeAttendanceBtn.setBackground(subject.equalsIgnoreCase(teacherSubject) ? new Color(58, 123, 213) : Color.LIGHT_GRAY);
            takeAttendanceBtn.setForeground(Color.WHITE);
            takeAttendanceBtn.setEnabled(subject.equalsIgnoreCase(teacherSubject));
            takeAttendanceBtn.setFocusPainted(false);
            takeAttendanceBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));

            takeAttendanceBtn.addActionListener(e -> {
                dispose();
                new AttendancePage(teacherName, subject);
            });

            card.add(timeLabel);
            card.add(subjectLabel);
            card.add(takeAttendanceBtn);

            tablePanel.add(card);
            tablePanel.add(Box.createVerticalStrut(15));
        }

        JScrollPane scrollPane = new JScrollPane(tablePanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        backgroundPanel.add(scrollPane, BorderLayout.CENTER);

        // Back button
        JButton backBtn = new JButton("⬅ Back to Dashboard");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        backBtn.setBackground(new Color(255, 99, 71));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        backBtn.addActionListener(e -> {
            dispose();
            new DashboardPage(teacherName);
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        bottomPanel.add(backBtn);
        backgroundPanel.add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}