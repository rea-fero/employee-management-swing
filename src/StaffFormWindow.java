import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;

public class StaffFormWindow extends JFrame {

    private JTextField txtId, txtFirstName, txtLastName, txtEmail,
            txtAddress, txtPhone, txtSalary;
    private JComboBox<String> cmbEducationLevel;
    private JSpinner spinnerBirthDate;

    private final StaffRepository repository = new StaffRepository();
    private final boolean editMode;
    private final Staff staffToEdit;

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");

    //Creates the form window in Add mode (empty fields) or Update mode (pre-filled fields) depending on the given staff
    public StaffFormWindow(Staff staffToEdit) {
        this.staffToEdit = staffToEdit;

        if (staffToEdit != null) {
            this.editMode = true;
        } else {
            this.editMode = false;
        }

        if (editMode) {
            setTitle("Update Employee");
        } else {
            setTitle("Add Employee");
        }

        setSize(480, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        AppIcon.apply(this);
        

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(235, 240, 249));

        JLabel lblTitle;
        if (editMode) {
            lblTitle = new JLabel("Update Employee", SwingConstants.CENTER);
        } else {
            lblTitle = new JLabel("Add New Employee", SwingConstants.CENTER);
        }
        lblTitle.setFont(new Font("SansSerif", Font.BOLD, 18));
        lblTitle.setBounds(0, 15, 480, 30);
        panel.add(lblTitle);

        int y = 60;
        int gap = 42;

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(30, y, 150, 25);
        panel.add(lblId);
        txtId = new JTextField();
        txtId.setBounds(200, y, 220, 25);
        panel.add(txtId);
        y = y + gap;

        JLabel lblFirstName = new JLabel("First Name:");
        lblFirstName.setBounds(30, y, 150, 25);
        panel.add(lblFirstName);
        txtFirstName = new JTextField();
        txtFirstName.setBounds(200, y, 220, 25);
        panel.add(txtFirstName);
        y = y + gap;

        JLabel lblLastName = new JLabel("Last Name:");
        lblLastName.setBounds(30, y, 150, 25);
        panel.add(lblLastName);
        txtLastName = new JTextField();
        txtLastName.setBounds(200, y, 220, 25);
        panel.add(txtLastName);
        y = y + gap;

        JLabel lblBirthDate = new JLabel("Birth Date:");
        lblBirthDate.setBounds(30, y, 150, 25);
        panel.add(lblBirthDate);
        SpinnerDateModel dateModel = new SpinnerDateModel();
        spinnerBirthDate = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(spinnerBirthDate, "dd/MM/yyyy");
        spinnerBirthDate.setEditor(dateEditor);
        spinnerBirthDate.setBounds(200, y, 220, 25);
        panel.add(spinnerBirthDate);
        y = y + gap;

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(30, y, 150, 25);
        panel.add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(200, y, 220, 25);
        panel.add(txtEmail);
        y = y + gap;

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(30, y, 150, 25);
        panel.add(lblAddress);
        txtAddress = new JTextField();
        txtAddress.setBounds(200, y, 220, 25);
        panel.add(txtAddress);
        y = y + gap;

        JLabel lblPhone = new JLabel("Phone Number:");
        lblPhone.setBounds(30, y, 150, 25);
        panel.add(lblPhone);
        txtPhone = new JTextField();
        txtPhone.setBounds(200, y, 220, 25);
        panel.add(txtPhone);
        y = y + gap;

        JLabel lblSalary = new JLabel("Salary:");
        lblSalary.setBounds(30, y, 150, 25);
        panel.add(lblSalary);
        txtSalary = new JTextField();
        txtSalary.setBounds(200, y, 220, 25);
        panel.add(txtSalary);
        y = y + gap;

        JLabel lblEducation = new JLabel("Education Level:");
        lblEducation.setBounds(30, y, 150, 25);
        panel.add(lblEducation);
        String[] educationOptions = {"High School", "Bachelor", "Master", "PhD"};
        cmbEducationLevel = new JComboBox<>(educationOptions);
        cmbEducationLevel.setBounds(200, y, 220, 25);
        panel.add(cmbEducationLevel);
        y = y + gap + 10;

        JButton btnSave = new JButton();
        if (editMode) {
            btnSave.setText("Update");
        } else {
            btnSave.setText("Save");
        }
        btnSave.setBounds(150, y, 150, 38);
        btnSave.setBackground(new Color(52, 116, 235));
        btnSave.setForeground(Color.WHITE);
        btnSave.setFocusPainted(false);
        AppIcon.setButtonIcon(btnSave, "resources/images/save.png", 20);
        panel.add(btnSave);

        add(panel);

        if (editMode) {
            fillFieldsFromStaff();
            txtId.setEditable(false);
        }

        btnSave.addActionListener(e -> saveOrUpdate());
    }

    //Fills all form fields with the data of the staff member being edited
    private void fillFieldsFromStaff() {
        txtId.setText(staffToEdit.getId());
        txtFirstName.setText(staffToEdit.getFirstName());
        txtLastName.setText(staffToEdit.getLastName());
        txtEmail.setText(staffToEdit.getEmail());
        txtAddress.setText(staffToEdit.getAddress());
        txtPhone.setText(staffToEdit.getPhoneNumber());
        txtSalary.setText(String.valueOf(staffToEdit.getSalary()));
        cmbEducationLevel.setSelectedItem(staffToEdit.getEducationLevel());

        try {
            Date parsedDate = DATE_FORMAT.parse(staffToEdit.getBirthDate());
            spinnerBirthDate.setValue(parsedDate);
        } catch (Exception ex) {
            spinnerBirthDate.setValue(new Date());
        }
    }

    //Validates the form input, then either adds a new staff member or updates an existing one
    private void saveOrUpdate() {
        String id = txtId.getText().trim();
        String firstName = txtFirstName.getText().trim();
        String lastName = txtLastName.getText().trim();
        String email = txtEmail.getText().trim();
        String address = txtAddress.getText().trim();
        String phone = txtPhone.getText().trim();
        String salaryText = txtSalary.getText().trim();
        String education = (String) cmbEducationLevel.getSelectedItem();

        Date dateValue = (Date) spinnerBirthDate.getValue();
        String birthDate = DATE_FORMAT.format(dateValue);

        if (id.isEmpty() || firstName.isEmpty() || lastName.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "ID, First Name and Last Name are required!",
                    "Missing Fields", JOptionPane.ERROR_MESSAGE);
            return;
        }
 
    if (!email.isEmpty()){
       if (!isValidEmail(email)){
        JOptionPane.showMessageDialog(this,
                "Please enter a valid email address (e.g. name@example.com).",
                "Invalid Email", JOptionPane.ERROR_MESSAGE);
        txtEmail.requestFocus();
        return;
    }
}

if (!phone.isEmpty()){
    if (!isValidPhone(phone)){
        JOptionPane.showMessageDialog(this,
                "Please enter a valid phone number (8 to 15 digits, e.g. 0691234567 or +355691234567).",
                "Invalid Phone Number", JOptionPane.ERROR_MESSAGE);
        txtPhone.requestFocus();
        return;
    }
}
        

        double salary;
        if (salaryText.isEmpty()) {
            salary = 0.0;
        } else {
            try {
                salary = Double.parseDouble(salaryText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Salary must be a valid number.",
                        "Invalid Value", JOptionPane.ERROR_MESSAGE);
                return;
            }
        }

        Staff staff = new Staff(id, firstName, lastName, birthDate, email,
                address, phone, salary, education);

        if (editMode) {
            boolean success = repository.updateStaff(staff);
            if (success) {
                JOptionPane.showMessageDialog(this, "Employee updated successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Update failed.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            boolean success = repository.addStaff(staff);
            if (success) {
                JOptionPane.showMessageDialog(this, "Employee registered successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this,
                        "An employee with this ID already exists!",
                        "Duplicate ID", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    //Clears all form fields after a successful Add, ready for the next entry
    private void clearFields() {
        txtId.setText("");
        txtFirstName.setText("");
        txtLastName.setText("");
        txtEmail.setText("");
        txtAddress.setText("");
        txtPhone.setText("");
        txtSalary.setText("");
        cmbEducationLevel.setSelectedIndex(0);
        spinnerBirthDate.setValue(new Date());
        txtId.requestFocus();
    }

    //Checks whether the given text looks like a valid email address
    private boolean isValidEmail(String email) {
    return email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
}

    //Checks whether the given text is a valid phone number (8 to 15 digits, optional leading +, spaces allowed)
    private boolean isValidPhone(String phone) {
    String cleaned = phone.replace(" ", "");
    return cleaned.matches("^\\+?[0-9]{8,15}$");
  }
}

