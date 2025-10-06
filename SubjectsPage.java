package ui;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

public class SubjectsPage extends JFrame {
    private String teacherName;
    private HashMap<String, List<String>> teacherSubjects = new HashMap<>();

    public SubjectsPage(String teacherName) {
        this.teacherName = teacherName;

        // Dummy subject data
        teacherSubjects.put("raj", List.of("Maths", "Computer Science"));
        teacherSubjects.put("anita", List.of("Physics", "Environmental Science"));
        teacherSubjects.put("kiran", List.of("Biology", "Health Education"));

        List<String> subjects = teacherSubjects.getOrDefault(teacherName, new ArrayList<>());

        setTitle("📚 Subjects - " + teacherName);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Gradient background
        JPanel backgroundPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 140, 0), getWidth(), getHeight(), new Color(255, 69, 0));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(new BoxLayout(backgroundPanel, BoxLayout.Y_AXIS));
        add(backgroundPanel);

        // Title
        JLabel titleLabel = new JLabel("📘 Subjects Assigned", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(40, 0, 20, 0));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        backgroundPanel.add(titleLabel);

        // Subject list panel
        JPanel subjectPanel = new JPanel();
        subjectPanel.setOpaque(false);
        subjectPanel.setLayout(new BoxLayout(subjectPanel, BoxLayout.Y_AXIS));
        subjectPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));

        for (String subject : subjects) {
            JLabel subjectLabel = new JLabel("📖 " + subject);
            subjectLabel.setFont(new Font("Segoe UI", Font.PLAIN, 20));
            subjectLabel.setForeground(Color.WHITE);
            subjectLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
            subjectLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            subjectPanel.add(subjectLabel);
        }

        JScrollPane scrollPane = new JScrollPane(subjectPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        backgroundPanel.add(scrollPane);

        // Back button
        JButton backBtn = createStyledButton("⬅ Back to Dashboard");
        backBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        backBtn.setMaximumSize(new Dimension(250, 50));
        backBtn.addActionListener(e -> {
            dispose();
            new DashboardPage(teacherName);
        });

        backgroundPanel.add(Box.createVerticalStrut(30));
        backgroundPanel.add(backBtn);

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(255, 69, 0));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createLineBorder(new Color(255, 69, 0), 2));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(255, 69, 0));
                btn.setForeground(Color.WHITE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(Color.WHITE);
                btn.setForeground(new Color(255, 69, 0));
            }
        });

        return btn;
    }
}