import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;

public class AppLauncher{

    //Entry point of the application: applies the modern look and launches the login window
    public static void main(String[] args) {
        FlatLightLaf.setup();

        UIManager.put("Button.arc", 12);
        UIManager.put("Component.arc", 10);
        UIManager.put("TextComponent.arc", 10);

        SwingUtilities.invokeLater(() -> {
            LoginWindow loginWindow = new LoginWindow();
            loginWindow.setVisible(true);
        });
    }
}