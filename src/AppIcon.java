import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;

public class AppIcon {

    private static final String ICON_PATH = "resources/images/icon_employee.png";

    //Sets the application icon on the given window if the image file exists
    public static void apply(JFrame frame) {
        File file = new File(ICON_PATH);
        if (file.exists()) {
            Image image = new ImageIcon(ICON_PATH).getImage();
            frame.setIconImage(image);
        }
    }

    //Adds a scaled icon from the given image path to a button if the image file exists
    public static void setButtonIcon(JButton button, String path, int size) {
        File file = new File(path);
        if (file.exists()) {
            Image image = new ImageIcon(path).getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(image));
            button.setIconTextGap(10);
        }
    }
}