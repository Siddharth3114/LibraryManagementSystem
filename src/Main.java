import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import com.librarymanagement.ui.LibraryMainFrame;
import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LibraryMainFrame().setVisible(true));
    }
}

