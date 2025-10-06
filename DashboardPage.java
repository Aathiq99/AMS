package ui;

import javax.swing.*;
import java.awt.*;

class DashboardPage extends JFrame {
    public DashboardPage(String teacherName) {
        setTitle("📊 Dashboard - Welcome " + teacherName);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Gradient background panel
        JPanel backgroundPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 191, 255), getWidth(), getHeight(), new Color(123, 104, 238));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        backgroundPanel.setLayout(new BoxLayout(backgroundPanel, BoxLayout.Y_AXIS));
        add(backgroundPanel);

        // Welcome label
        JLabel welcomeLabel = new JLabel("👋 Welcome, " + teacherName, SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(40, 0, 30, 0));
        backgroundPanel.add(welcomeLabel);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new GridLayout(1, 4, 30, 10)); // Adjusted for 4 buttons
        buttonPanel.setMaximumSize(new Dimension(800, 80));
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton timetableBtn = createStyledButton("📅 View Timetable");
        JButton studentsBtn = createStyledButton("🧑‍🎓 View Students");
        JButton subjectsBtn = createStyledButton("📘 View Subjects"); // ✅ Added declaration
        JButton logoutBtn = createStyledButton("🚪 Logout");

        buttonPanel.add(timetableBtn);
        buttonPanel.add(studentsBtn);
        buttonPanel.add(subjectsBtn);
        buttonPanel.add(logoutBtn);
        backgroundPanel.add(buttonPanel);

        // Button actions
        timetableBtn.addActionListener(e -> {
            dispose();
            new TimetablePage(teacherName);
        });

        studentsBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "👨‍🏫 Student list coming soon!");
        });

        subjectsBtn.addActionListener(e -> {
            dispose();
            new SubjectsPage(teacherName);
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        setVisible(true);
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(58, 123, 213));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createLineBorder(new Color(58, 123, 213), 2));
        btn.setPreferredSize(new Dimension(180, 50));

        // Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(58, 123, 213));
                btn.setForeground(Color.WHITE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(Color.WHITE);
                btn.setForeground(new Color(58, 123, 213));
            }
        });

        return btn;
    }
}