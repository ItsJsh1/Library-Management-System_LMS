package jFrame;

import java.sql.Connection;                     // Importing the Connection class for database connection
import java.sql.DriverManager;                  // Importing the DriverManager class for JDBC driver management
import java.sql.ResultSet;                      // Importing the ResultSet class for handling SQL query results
import java.sql.Statement;                      // Importing the Statement class for executing SQL queries
import javax.swing.table.DefaultTableModel;     // Importing the DefaultTableModel class for managing table data in Swing

// Declaring the Issued_Details class which extends JFrame
public class Issued_Details extends javax.swing.JFrame {
    //ENCAPSULATION
    private DefaultTableModel model;    // Declaring a private DefaultTableModel object to handle table data
    
    // Constructor for the Issued_Details class
    public Issued_Details() {
        initComponents();               // Initialize the components of the JFrame
        setIssueBookDisplayToTable();   // Call method to display issued book details in the table
    }
    
    // Getter method for the model object
    public DefaultTableModel getModel() {
        return model;
    }

    // Setter method for the model object
    public void setModel(DefaultTableModel model) {
        this.model = model;
    }
    
    // Method to pass the book details into the table
    public void setIssueBookDisplayToTable(){
    
        try {
            Class.forName("com.mysql.jdbc.Driver"); // Load the MySQL JDBC driver
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", "");  // Establish a connection to the database
            Statement st = con.createStatement();       // Create a Statement object to execute SQL queries
            ResultSet rs = st.executeQuery("select * from issue_book_details where status = '"+"pending"+"'");  // Execute a query to get pending issued book details
            
            // Iterate through the ResultSet
            while (rs.next()){
                String id = rs.getString("id");                         // Get the book id from the ResultSet
                String bookName = rs.getString("book_name");            // Get the book name from the ResultSet
                String studentName = rs.getString("student_name");      // Get the student name from the ResultSet
                String issueDate = rs.getString("issue_date");          // Get the issue date from the ResultSet
                String dueDate = rs.getString("due_date");              // Get the due date from the ResultSet
                String status = rs.getString("status");                 // Get the status from the ResultSet
                
                Object[] obj = {id, bookName, studentName, issueDate, dueDate, status};     // Create an object array with the fetched data
                setModel((DefaultTableModel) tbl_issueBookDisplay.getModel());              // Set the table model from the table component using the setter method
                getModel().addRow(obj);                                                     // Add the object array as a new row in the table using the getter method
            }
            
        } catch (Exception e) {
            e.printStackTrace();           
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_issueBookDisplay = new rojeru_san.complementos.RSTableMetro();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(198, 61, 47));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel9.setBackground(new java.awt.Color(251, 109, 72));
        jPanel9.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel9MouseClicked(evt);
            }
        });
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel5.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("BACK");
        jLabel5.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel5.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel5MouseClicked(evt);
            }
        });
        jPanel9.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 13, -1, -1));

        jPanel3.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 40));

        jLabel2.setFont(new java.awt.Font("Lucida Console", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("X");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 10, -1, -1));

        jLabel4.setBackground(new java.awt.Color(198, 61, 47));
        jLabel4.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("ISSUED BOOK DETAILS");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 50, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/PUP.png"))); // NOI18N
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 10, 50, -1));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Mini_Logo.png"))); // NOI18N
        jPanel3.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, -1, -1));

        jPanel7.setBackground(new java.awt.Color(241, 228, 195));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel6.setBackground(new java.awt.Color(198, 61, 47));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 250, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        jPanel7.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 250, -1));

        jPanel3.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 290, 40));

        jPanel8.setBackground(new java.awt.Color(241, 228, 195));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel10.setBackground(new java.awt.Color(198, 61, 47));

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 250, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );

        jPanel8.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        jPanel3.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 70, 290, 40));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 860, 110));

        jPanel1.setBackground(new java.awt.Color(241, 228, 195));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tbl_issueBookDisplay.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Book Name", "Student Name", "Issue Date", "Due Date", "Status"
            }
        ));
        tbl_issueBookDisplay.setColorBackgoundHead(new java.awt.Color(198, 61, 47));
        tbl_issueBookDisplay.setColorFilasBackgound2(new java.awt.Color(255, 255, 255));
        tbl_issueBookDisplay.setColorFilasForeground1(new java.awt.Color(0, 0, 0));
        tbl_issueBookDisplay.setColorFilasForeground2(new java.awt.Color(0, 0, 0));
        tbl_issueBookDisplay.setColorSelBackgound(new java.awt.Color(198, 61, 47));
        tbl_issueBookDisplay.setFont(new java.awt.Font("LT Binary Neue Round", 0, 12)); // NOI18N
        tbl_issueBookDisplay.setFuenteFilas(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        tbl_issueBookDisplay.setFuenteFilasSelect(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        tbl_issueBookDisplay.setFuenteHead(new java.awt.Font("LT Binary Neue Round", 1, 12)); // NOI18N
        tbl_issueBookDisplay.setRowHeight(40);
        jScrollPane1.setViewportView(tbl_issueBookDisplay);
        if (tbl_issueBookDisplay.getColumnModel().getColumnCount() > 0) {
            tbl_issueBookDisplay.getColumnModel().getColumn(0).setPreferredWidth(10);
            tbl_issueBookDisplay.getColumnModel().getColumn(1).setMinWidth(50);
            tbl_issueBookDisplay.getColumnModel().getColumn(1).setPreferredWidth(50);
            tbl_issueBookDisplay.getColumnModel().getColumn(3).setPreferredWidth(30);
            tbl_issueBookDisplay.getColumnModel().getColumn(4).setPreferredWidth(30);
            tbl_issueBookDisplay.getColumnModel().getColumn(5).setPreferredWidth(30);
        }

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 30, 570, 330));

        jPanel4.setBackground(new java.awt.Color(198, 61, 47));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 860, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 20, Short.MAX_VALUE)
        );

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 380, 860, 20));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_5.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 250, 370));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 860, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 860, 510));

        setSize(new java.awt.Dimension(860, 509));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        Home_Page home = new Home_Page();   // Create a new instance of Home_Page
        home.setVisible(true);              // Make the Home_Page visible
        dispose();                          // Dispose of the current frame
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jPanel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9MouseClicked
        Home_Page home = new Home_Page();   // Create a new instance of Home_Page
        home.setVisible(true);              // Make the Home_Page visible
        dispose();                          // Dispose of the current frame
    }//GEN-LAST:event_jPanel9MouseClicked

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        System.exit(0);     // Exit the application
    }//GEN-LAST:event_jLabel2MouseClicked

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
            java.util.logging.Logger.getLogger(Issued_Details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Issued_Details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Issued_Details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Issued_Details.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Issued_Details().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private rojeru_san.complementos.RSTableMetro tbl_issueBookDisplay;
    // End of variables declaration//GEN-END:variables
}
