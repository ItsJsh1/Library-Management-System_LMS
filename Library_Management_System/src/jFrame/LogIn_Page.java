package jFrame;

import java.awt.HeadlessException;  // Importing HeadlessException class for handling GUI-related exceptions
import java.sql.Connection;         // Importing Connection class for database connections
import java.sql.DriverManager;      // Importing DriverManager class to manage JDBC drivers
import java.sql.PreparedStatement;  // Importing PreparedStatement class to execute SQL queries
import javax.swing.JOptionPane;     // Importing JOptionPane class for dialog boxes
import java.sql.ResultSet;          // Importing ResultSet class to handle results from SQL queries
import java.sql.SQLException;       // Importing SQLException class for handling SQL exceptions


//LOG IN PAGE
public class LogIn_Page extends javax.swing.JFrame {

    private final javax.swing.JCheckBox showPasswordCheckBox; // Declaration of checkbox for showing password
   
    public LogIn_Page() {
        initComponents(); // Initializing UI components
        
             // Setting up showPasswordCheckBox with text and action listener
            showPasswordCheckBox = new javax.swing.JCheckBox();
            showPasswordCheckBox.setText("Show Password");
            showPasswordCheckBox.addActionListener((java.awt.event.ActionEvent evt) -> {showPasswordCheckBoxActionPerformed(evt); });
    }
    
        private void showPasswordCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {
            javax.swing.JCheckBox cb = (javax.swing.JCheckBox) evt.getSource();
            if (cb.isSelected()) {
                txt_Password.setEchoChar((char) 0); // Show the password by setting echo char to 0 (display characters)
            } else {
                txt_Password.setEchoChar('*');  // Hide the password by setting echo char to '*'
            }
    }

 public boolean validateLogin() {
    String name = txt_Username.getText();
    String pwd = new String(txt_Password.getPassword());
    
    // Checking if username is empty
    if (name.equals("")) {
        JOptionPane.showMessageDialog(this, "Please Enter Username");
        return false;
    }
    
    // Checking if username exceeds 20 characters
    if (name.length() > 20) {
        JOptionPane.showMessageDialog(this, "Username cannot be more than 20 characters");
        return false;
    }
    
    // Checking if username matches "admin"
    if (!name.equals("admin")) {
        JOptionPane.showMessageDialog(this, "Invalid Username!");
        return false;
    }

    // Checking if password is empty
    if (pwd.equals("")) {
        JOptionPane.showMessageDialog(this, "Please Enter Password");
        return false;
    }
    
    // Checking if password exceeds 20 characters
    if (pwd.length() > 20) {
        JOptionPane.showMessageDialog(this, "Password cannot be more than 20 characters");
        return false;
    }
    
    // Checking if password matches "admin"
    if (!pwd.equals("admin")) {
        JOptionPane.showMessageDialog(this, "Invalid Password!");
        return false;
    }

    // Successful login validation
    return true;
}
        
// POLYMORPHISM in login method using EXCEPTION HANDLING
    public void login() {
        String name = txt_Username.getText();
        String pwd = new String(txt_Password.getPassword());

        try {
            Connection con = getConnection(); // Using POLYMORPHISM to handle SQLException
            PreparedStatement pst = con.prepareStatement("select * from admin where name = ? and password = ?");

            pst.setString(1, name);
            pst.setString(2, pwd);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Log-In Successful!");
                Home_Page home = new Home_Page();  //INSTANTIATION
                home.setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Incorrect Username or Password!");
            }
        } catch (SQLException e) {
            // Handle SQL exceptions
            JOptionPane.showMessageDialog(this, "Database connection failed. Please make sure XAMPP is running.", "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (HeadlessException | ClassNotFoundException e) {
            // Handle other exceptions
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }
    
    // ENCAPSULATING database connection logic with POLYMORPHISM
    private Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.jdbc.Driver");  // Loading JDBC driver class dynamically
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", ""); // Establishing database connection
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        JCheckBox = new javax.swing.JCheckBox();
        txt_Password = new javax.swing.JPasswordField();
        jLabel19 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(241, 228, 195));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/SignLog_MainLogo.png"))); // NOI18N
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(113, 23, 120, 100));

        jLabel3.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(153, 0, 0));
        jLabel3.setText("Library Management System");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(23, 135, -1, -1));

        jLabel18.setFont(new java.awt.Font("LT Binary Neue Round", 0, 14)); // NOI18N
        jLabel18.setText("Discover. Organize. Grow. Together.");
        jPanel1.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(35, 165, -1, -1));

        jLabel17.setBackground(new java.awt.Color(255, 255, 255));
        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/SignUp_Main.png"))); // NOI18N
        jPanel1.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 360, 420));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 350, 600));

        jPanel2.setBackground(new java.awt.Color(198, 61, 47));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Username");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 190, -1, -1));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Username.png"))); // NOI18N
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, -1, -1));

        jLabel12.setFont(new java.awt.Font("LT Binary Neue Round", 0, 36)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 255, 102));
        jLabel12.setText("LOG - IN ");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 80, -1, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/PUP.png"))); // NOI18N
        jLabel14.setText("jLabel1");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 50, 50));

        jLabel13.setFont(new java.awt.Font("LT Binary Neue Round", 0, 14)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Welcome back, Admin!");
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(102, 120, -1, -1));

        jLabel11.setFont(new java.awt.Font("Lucida Console", 1, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("X");
        jLabel11.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel11MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 20, -1, -1));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Password");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Password.png"))); // NOI18N
        jLabel8.setText("jLabel1");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 350, 49, 40));

        JCheckBox.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JCheckBoxMouseClicked(evt);
            }
        });
        JCheckBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JCheckBoxActionPerformed(evt);
            }
        });
        jPanel2.add(JCheckBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(313, 369, -1, -1));

        txt_Password.setBackground(new java.awt.Color(198, 61, 47));
        txt_Password.setFont(new java.awt.Font("LT Binary Neue Round", 0, 14)); // NOI18N
        txt_Password.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, new java.awt.Color(255, 255, 255)));
        jPanel2.add(txt_Password, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 360, 260, 30));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Programmer.png"))); // NOI18N
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 560, -1, -1));

        jLabel16.setFont(new java.awt.Font("LT Binary Neue Round", 0, 10)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("BSIT 2-1 Vidal, Joshua");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 570, -1, 20));

        jLabel28.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Social_Git.png"))); // NOI18N
        jPanel2.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 570, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 0, 350, 600));

        setSize(new java.awt.Dimension(699, 598));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void rSMaterialButtonCircle2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle2ActionPerformed
        if(validateLogin()){
            login(); // Performing login if validation passes
        }
    }//GEN-LAST:event_rSMaterialButtonCircle2ActionPerformed

    private void txt_UsernameFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_UsernameFocusLost
      
    }//GEN-LAST:event_txt_UsernameFocusLost

    private void jLabel11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel11MouseClicked
        System.exit(0);  // Exiting the application
    }//GEN-LAST:event_jLabel11MouseClicked

    private void JCheckBoxMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_JCheckBoxMouseClicked

    }//GEN-LAST:event_JCheckBoxMouseClicked

    private void JCheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JCheckBoxActionPerformed
        javax.swing.JCheckBox cb = (javax.swing.JCheckBox) evt.getSource();
        if (cb.isSelected()) {
            txt_Password.setEchoChar((char) 0); // Show the password
        } else {
            txt_Password.setEchoChar('*'); // Hide the password
        }
    }//GEN-LAST:event_JCheckBoxActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(LogIn_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LogIn_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LogIn_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LogIn_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new LogIn_Page().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JCheckBox JCheckBox;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPasswordField txt_Password;
    // End of variables declaration//GEN-END:variables
}
