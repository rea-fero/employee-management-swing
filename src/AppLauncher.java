import javax.swing.*;

public class AppLauncher{

    //Entry point of the application: launches the login window
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginWindow loginWindow = new LoginWindow();
            loginWindow.setVisible(true);
        });
    }
}