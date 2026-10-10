import java.awt.*;
import javax.swing.*;
import java.io.File;

public class MainMenuWindow extends JFrame{

    //Builds and displays the main menu window with the three navigation buttons
    public MainMenuWindow() {
        setTitle("Employee Management System - Main Menu");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        AppIcon.apply(this);
       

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
        addIcon(btnAdd, "resources/images/add_user.png");
        panel.add(btnAdd);

        JButton btnView = new JButton("View Employee");
        btnView.setBounds(100, 150, 250, 45);
        styleButton(btnView);
        addIcon(btnView, "resources/images/list_view.png");
        panel.add(btnView);

        JButton btnRemove = new JButton("Remove Employee");
        btnRemove.setBounds(100, 210, 250, 45);
        styleButton(btnRemove);
        addIcon(btnRemove, "resources/images/remove_user.png");
        panel.add(btnRemove);

        add(panel);

        btnAdd.addActionListener(e -> {
            StaffFormWindow formWindow = new StaffFormWindow(null);
            formWindow.setVisible(true);
        });

        btnView.addActionListener(e -> {
            new StaffTableWindow().setVisible(true);
            this.dispose();
        });

        btnRemove.addActionListener(e -> removeStaffDialog());
    }

    //Adds a scaled icon to the given button if the image file exists
    private void addIcon(JButton btn, String path) {
    File file = new File(path);
    if (file.exists()) {
        Image image = new ImageIcon(path).getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
        btn.setIcon(new ImageIcon(image));
        btn.setIconTextGap(12);
    }
}

    //Asks for a staff ID, confirms, and removes that staff member if found
    private void removeStaffDialog() {
        String id = JOptionPane.showInputDialog(this,
                "Enter the ID of the employee to remove:",
                "Remove Employee", JOptionPane.QUESTION_MESSAGE);

        if (id == null) {
            return;
        }

        id = id.trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "You must enter a valid ID.",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        StaffRepository repository = new StaffRepository();
        Staff staff = repository.findById(id);

        if (staff == null) {
            JOptionPane.showMessageDialog(this, "No employee found with ID: " + id,
                    "Not Found", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to remove:\n" +
                        staff.getFirstName() + " " + staff.getLastName() + " (ID: " + staff.getId() + ")?",
                "Confirm Removal", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            boolean success = repository.removeStaff(id);
            if (success) {
                JOptionPane.showMessageDialog(this, "Employee removed successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Removal failed. Please try again.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    //Applies consistent font and color styling to a menu button
    private void styleButton(JButton btn) {
        btn.setFont(new Font("SansSerif", Font.PLAIN, 15));
        btn.setBackground(new Color(52, 116, 235));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
    }
}