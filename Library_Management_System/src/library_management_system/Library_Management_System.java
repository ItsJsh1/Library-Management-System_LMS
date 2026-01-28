package library_management_system;

import jFrame.LogIn_Page;

public class Library_Management_System {
    public static void main(String[] args) {
        // Start with the SignUp_Page JFrame
        java.awt.EventQueue.invokeLater(() -> {
            new LogIn_Page().setVisible(true);
        });
    }
}
