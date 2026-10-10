import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JFrame;

public class AppIcon{

    private static final String ICON_PATH = "resources/images/icon_employee.png";

    //Sets the application icon on the given window if the image file exists
    public static void apply(JFrame frame){
        File file = new File(ICON_PATH);
        if (file.exists()){
            Image image = new ImageIcon(ICON_PATH).getImage();
            frame.setIconImage(image);
        }
    }
}