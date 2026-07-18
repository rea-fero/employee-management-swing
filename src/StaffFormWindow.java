import javax.swing.*;
import java.awt.*;

public class StaffFormWindow extends JFrame{

    private JTextField txtId,txtFirstName,txtLastName,txtEmail,txtAddress,txtPhone,txtSalary;
    private JComboBox<String> cmbEducationLevel;

    private final StaffRepository repository = new StaffRepository();
    private final boolean editMode;
    private final Staff staffToEdit;

    //Creates the form window in Add mode (empty fields) or Update mode (pre-filled fields) depending on the given staff
    public StaffFormWindow(Staff staffToEdit){
        this.staffToEdit = staffToEdit;

        if(staffToEdit != null){
            this.editMode = true;
        }else{
            this.editMode = false;
        }

        if(editMode){
            setTitle("Update Employee");
        }else{
            setTitle("Add Employee");
        }

        setSize(480, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }
}