import java.awt.*;
import java.io.File;
import javax.swing.*;

public class LoginWindow extends JFrame{
    private static final String ADMIN_USERNAME="admin";
    private static final String ADMIN_PASSWORD="admin123";
    private static final String LOGO_PATH="resources/images/icon_admin.png";


    private JTextField txtUsername;
    private JPasswordField txtPassword;

    //Builds and displays the login window with username,password fields and a login button
    public LoginWindow(){
        setTitle("Employee Management System-Login");
        setSize(400,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        AppIcon.apply(this);
        
        JPanel panel=new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(235,240,249));

        File logoFile=new File(LOGO_PATH);
        if(logoFile.exists()){
            Image logoImage=new ImageIcon(LOGO_PATH).getImage().getScaledInstance(80,80,Image.SCALE_SMOOTH);
            JLabel lblLogo=new JLabel(new ImageIcon(logoImage));
            lblLogo.setBounds(160,20,80,80);
            panel.add(lblLogo);
        }

        JLabel lblTitle=new JLabel("Admin Login",SwingConstants.CENTER);
        lblTitle.setFont(new Font("SansSerif",Font.BOLD,22));
        lblTitle.setBounds(0,110,400,35);
        panel.add(lblTitle);

        JLabel lblUsername=new JLabel("Username:");
        lblUsername.setBounds(50,170,100,25);
        panel.add(lblUsername);

        txtUsername=new JTextField();
        txtUsername.setBounds(150,170,180,25);
        panel.add(txtUsername);

        JLabel lblPassword=new JLabel("Password:");
        lblPassword.setBounds(50,210,100,25);
        panel.add(lblPassword);

        txtPassword=new JPasswordField();
        txtPassword.setBounds(150,210,180,25);
        panel.add(txtPassword);

        JButton btnLogin=new JButton("Login");
        btnLogin.setBounds(150,260,100,32);
        btnLogin.setBackground(new Color(52,116,235));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        panel.add(btnLogin);

        add(panel);

        btnLogin.addActionListener(e->attemptLogin());
        txtPassword.addActionListener(e->attemptLogin());    

    }

    //Checks the entered username and password against the admin credentials and opens the main menu if correct.
    private void attemptLogin(){
        String username=txtUsername.getText().trim();
        String password=new String(txtPassword.getPassword());

        if(username.equals(ADMIN_USERNAME) && password.equals(ADMIN_PASSWORD)){
            JOptionPane.showMessageDialog(this,"Welcome, "+username + "!",
            "Success",JOptionPane.INFORMATION_MESSAGE);
            new MainMenuWindow().setVisible(true);
            this.dispose();

        }else{
            JOptionPane.showMessageDialog(this,"Incorrect username or password!",
           "Error",JOptionPane.ERROR_MESSAGE);
           txtPassword.setText("");
        }
    }
}