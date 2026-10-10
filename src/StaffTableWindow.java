import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class StaffTableWindow extends JFrame{
    private JTable table;
    private JTextField txtSearch;
    private DefaultTableModel tableModel;
    private final StaffRepository repository=new StaffRepository();
    private final String[] columnNames={
        "ID","First Name","Last Name","Birth Date",
        "Email","Address","Phone Number","Salary","Education Level"};

        //Builds the table window with search,update and back functionality
        public StaffTableWindow(){
            setTitle("View Employees");
            setSize(1000,550);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            AppIcon.apply(this);
           

            JPanel mainPanel=new JPanel(new BorderLayout(10,10));
            mainPanel.setBackground(new Color(235,240,249));
            mainPanel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);

        JLabel lblSearch = new JLabel("Search by ID:");
        txtSearch = new JTextField(15);
        JButton btnSearch = new JButton("Search");
        JButton btnShowAll = new JButton("Show All");
        AppIcon.setButtonIcon(btnSearch, "resources/images/search.png", 18);
        AppIcon.setButtonIcon(btnShowAll, "resources/images/refresh.png", 18);

        topPanel.add(lblSearch);
        topPanel.add(txtSearch);
        topPanel.add(btnSearch);
        topPanel.add(btnShowAll);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(26);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setOpaque(false);

        JButton btnUpdate = new JButton("Update Selected");
        JButton btnBack = new JButton("Back");
        AppIcon.setButtonIcon(btnUpdate, "resources/images/edit.png", 20);
        AppIcon.setButtonIcon(btnBack, "resources/images/back.png", 20);

        styleButton(btnUpdate);
        styleButton(btnBack);
        bottomPanel.add(btnUpdate);
        bottomPanel.add(btnBack);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        loadAllStaff();

        btnSearch.addActionListener(e -> searchById());
        btnShowAll.addActionListener(e -> {
            txtSearch.setText("");
            loadAllStaff();
        });
        btnUpdate.addActionListener(e -> openUpdateForSelectedRow());
        btnBack.addActionListener(e -> {
            new MainMenuWindow().setVisible(true);
            this.dispose();
        });

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowActivated(java.awt.event.WindowEvent e) {
                loadAllStaff();
            }
        });     
    }

    //Applies consistent styling to the bottom action buttons
    private void styleButton(JButton btn){
        btn.setBackground(new Color(52,116,235));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(160,35));

    }

    //Clears the table and reloads every staff member from the repository
    private void loadAllStaff(){
        tableModel.setRowCount(0);
        List<Staff> staffList=repository.getAllStaff();
        for(Staff staff: staffList){
            addRow(staff);
        }
    }

    //Adds one staff member as a new row in the table
    private void addRow(Staff staff){
        tableModel.addRow(new Object[]{
            staff.getId(),staff.getFirstName(),staff.getLastName(),
            staff.getBirthDate(),staff.getEmail(),staff.getAddress(),
            staff.getPhoneNumber(),staff.getSalary(),staff.getEducationLevel()
        });

        }

//Searches for a staff member by ID and shows only that result in the table
private void searchById(){
    String id=txtSearch.getText().trim();

    if(id.isEmpty()){
        loadAllStaff();
        return;
    }

    Staff staff=repository.findById(id);
    tableModel.setRowCount(0);
    
    if(staff!=null){
        addRow(staff);
    }else{
        JOptionPane.showMessageDialog(this,
        "No employee found with ID: "+id,
        "Not found",JOptionPane.WARNING_MESSAGE);

    }
}

//Opens the form window in Update mode for the row currently selected in the table
private void openUpdateForSelectedRow(){
    int selectedRow=table.getSelectedRow();

    if(selectedRow==-1){
        JOptionPane.showMessageDialog(this,
        "Select a row from the table update.",
        "No Selection",JOptionPane.WARNING_MESSAGE);
        return;
    }

    String id=tableModel.getValueAt(selectedRow,0).toString();
    Staff staff=repository.findById(id);

    if(staff==null){
        JOptionPane.showMessageDialog(this,"Employee not found.",
        "Error",JOptionPane.ERROR_MESSAGE);
        return;
    }
    StaffFormWindow formWindow=new StaffFormWindow(staff);
    formWindow.setVisible(true);
  }  
}
