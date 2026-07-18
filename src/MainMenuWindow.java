import javax.swing.*;
import java.awt.*;

public class MainMenuWindow extends JFrame{

    //Builds and displays the main menu window with the three navigation buttons
    public MainMenuWindow() {
        setTitle("Employee Management System - Main Menu");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(235, 240, 249));

        JLabel lblTitle = new JLabel("Employee Management System", SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitle.setBounds(0, 25, 450, 30);
        panel.add(lblTitle);

        JButton btnAdd = new JButton("Add Employee");
        btnAdd.setBounds(100, 90, 250, 45);
        styleButton(btnAdd);
        panel.add(btnAdd);

        JButton btnView = new JButton("View Employee");
        btnView.setBounds(100, 150, 250, 45);
        styleButton(btnView);
        panel.add(btnView);

         JButton btnRemove = new JButton("Remove Employee");
        btnRemove.setBounds(100, 210, 250, 45);
        styleButton(btnRemove);
        panel.add(btnRemove);

        add(panel);
    }

    //Applies consistent font and color styling to a menu button
    private void styleButton(JButton btn) {
        btn.setFont(new Font("SansSerif", Font.PLAIN, 15));
        btn.setBackground(new Color(52, 116, 235));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
    }
}