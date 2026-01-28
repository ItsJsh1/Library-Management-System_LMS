package jFrame;

import java.sql.Connection;                     // Import SQL Connection class
import java.sql.DriverManager;                  // Import SQL DriverManager class
import java.sql.ResultSet;                      // Import SQL ResultSet class
import java.sql.PreparedStatement;              // Import SQL PreparedStatement class
import java.sql.Statement;                      // Import SQL Statement class
import javax.swing.table.DefaultTableModel;     // Import Swing DefaultTableModel class
import java.util.Date;                          // Import Date class
import javax.swing.JOptionPane;                 // Import JOptionPane class for dialog boxes


// Declare View_Records class extending JFrame
public class View_Records extends javax.swing.JFrame {

    DefaultTableModel model;     // Declare DefaultTableModel object
    
    // Constructor
    public View_Records() {
        initComponents();               // Initialize GUI components
        setIssueBookDisplayToTable();   // Populate table with issue book details
    }
    
    //Pass the book details into the table
    public void setIssueBookDisplayToTable() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", "");
            
            // Reset auto-increment value before populating the table
            Statement resetStmt = con.createStatement();
            resetStmt.executeUpdate("ALTER TABLE issue_book_details AUTO_INCREMENT = 1");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from issue_book_details");

            model = (DefaultTableModel) tbl_issueBookDisplay.getModel();
            model.setRowCount(0); // Clear the table before populating it

            while (rs.next()) {
                String id = rs.getString("id");
                String bookName = rs.getString("book_name");
                String studentName = rs.getString("student_name");
                String issueDate = rs.getString("issue_date");
                String dueDate = rs.getString("due_date");
                String status = rs.getString("status");

                Object[] obj = {id, bookName, studentName, issueDate, dueDate, status};
                model.addRow(obj);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    //method to clear duplicates in table
    public void clearTable(){
        DefaultTableModel model = (DefaultTableModel) tbl_issueBookDisplay.getModel();
        model.setRowCount(0);   // Set row count to 0 to clear table
    }
    
    //To fetch the record using date fields 
    public void search() {
        Date uFromDate = date_fromDate.getDatoFecha();  // Get from date
        Date uToDate = date_toDate.getDatoFecha();      // Get to date
    
            long fromTime = uFromDate.getTime();        // Convert from date to millisecond
            long toTime = uToDate.getTime();            // Convert to date to milliseconds

                java.sql.Date fromDate = new java.sql.Date(fromTime);       // Convert to SQL Date
                java.sql.Date toDate = new java.sql.Date(toTime);           // Convert to SQL Dat
    
                    try {
                        Connection con = DBConnection.getConnection();      // Get database connection
                        String sql = "select * from issue_book_details where issue_date BETWEEN ? and ?";       // SQL query with placeholders                  
                        PreparedStatement pst = con.prepareStatement(sql);      // Create PreparedStatement
                        pst.setDate(1, fromDate);       // Set from date parameter
                        pst.setDate(2, toDate);         // Set to date parameter

                             ResultSet rs = pst.executeQuery(); // Execute query and get ResultSet

                                boolean recordFound = false;    // Initialize recordFound flag
                                DefaultTableModel model = (DefaultTableModel) tbl_issueBookDisplay.getModel();
                                model.setRowCount(0); // Clear existing rows
                        // Iterate over ResultSet                
                        while (rs.next()) {
                            recordFound = true;
                            String id = rs.getString("id");                     // Get id from ResultSet
                            String bookName = rs.getString("book_name");        // Get book name from ResultSet
                            String studentName = rs.getString("student_name");  // Get student name from ResultSet
                            String issueDate = rs.getString("issue_date");      // Get issue date from ResultSet
                            String dueDate = rs.getString("due_date");          // Get due date from ResultSet
                            String status = rs.getString("status");             // Get status from ResultSet

                            Object[] obj = {id, bookName, studentName, issueDate, dueDate, status};
                            model.addRow(obj);  // Add row to table model
                        }
                        // If no records found    
                        if (!recordFound) {
                            JOptionPane.showMessageDialog(this, "No Records Found");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }          
  
    // Method to delete records within a specified date range
    public void deleteRecordsByDateRange(java.util.Date fromDate, java.util.Date toDate) {
        try {
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", "");
            String sql = "DELETE FROM issue_book_details WHERE issue_date BETWEEN ? AND ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setDate(1, new java.sql.Date(fromDate.getTime()));
            pst.setDate(2, new java.sql.Date(toDate.getTime()));

            int deleteCount = pst.executeUpdate();

            if (deleteCount > 0) {
                // Reset auto-increment value after deleting records
                Statement resetStmt = con.createStatement();
                resetStmt.executeUpdate("ALTER TABLE issue_book_details AUTO_INCREMENT = 1");

                JOptionPane.showMessageDialog(this, deleteCount + " record(s) deleted successfully.");
                clearTable();
                setIssueBookDisplayToTable();
            } else {
                JOptionPane.showMessageDialog(this, "No records found within the specified date range.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        button_Search = new necesario.RSMaterialButtonCircle();
        jLabel9 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        date_fromDate = new rojeru_san.componentes.RSDateChooser();
        date_toDate = new rojeru_san.componentes.RSDateChooser();
        jLabel14 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        button_Delete = new necesario.RSMaterialButtonCircle();
        button_All1 = new necesario.RSMaterialButtonCircle();
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_issueBookDisplay = new rojeru_san.complementos.RSTableMetro();
        jLabel2 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(198, 61, 47));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        jPanel1.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 40));

        jLabel10.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Library Management System");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 100, -1, -1));

        button_Search.setBackground(new java.awt.Color(0, 204, 102));
        button_Search.setText("SEARCH");
        button_Search.setFont(new java.awt.Font("LT Binary Neue Round", 1, 18)); // NOI18N
        button_Search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_SearchActionPerformed(evt);
            }
        });
        jPanel1.add(button_Search, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 360, 240, 60));

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Issue Date:");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 180, -1, -1));

        jLabel11.setBackground(new java.awt.Color(255, 255, 255));
        jLabel11.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Due Date:");
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, -1, -1));

        date_fromDate.setBackground(new java.awt.Color(241, 228, 195));
        date_fromDate.setColorBackground(new java.awt.Color(198, 61, 47));
        date_fromDate.setColorForeground(new java.awt.Color(0, 0, 0));
        date_fromDate.setFuente(new java.awt.Font("LT Binary Neue Round", 1, 12)); // NOI18N
        date_fromDate.setPlaceholder("Select Issue Date");
        jPanel1.add(date_fromDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 210, 240, 30));

        date_toDate.setBackground(new java.awt.Color(241, 228, 195));
        date_toDate.setColorBackground(new java.awt.Color(198, 61, 47));
        date_toDate.setColorForeground(new java.awt.Color(0, 0, 0));
        date_toDate.setFuente(new java.awt.Font("LT Binary Neue Round", 1, 12)); // NOI18N
        date_toDate.setPlaceholder("Select Due Date");
        jPanel1.add(date_toDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 290, 240, 30));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Push_Due.png"))); // NOI18N
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 290, -1, -1));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Push_Issue.png"))); // NOI18N
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 205, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/PUP.png"))); // NOI18N
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 10, -1, -1));

        button_Delete.setBackground(new java.awt.Color(255, 51, 51));
        button_Delete.setText("DELETE");
        button_Delete.setFont(new java.awt.Font("LT Binary Neue Round", 1, 18)); // NOI18N
        button_Delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_DeleteActionPerformed(evt);
            }
        });
        jPanel1.add(button_Delete, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 480, 240, 60));

        button_All1.setBackground(new java.awt.Color(51, 153, 255));
        button_All1.setText("ALL");
        button_All1.setFont(new java.awt.Font("LT Binary Neue Round", 1, 18)); // NOI18N
        button_All1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                button_All1ActionPerformed(evt);
            }
        });
        jPanel1.add(button_All1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 420, 240, 60));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 330, 550));

        jPanel2.setBackground(new java.awt.Color(241, 228, 195));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setBackground(new java.awt.Color(198, 61, 47));
        jLabel4.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(198, 61, 47));
        jLabel4.setText("VIEW RECORDS");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 50, -1, -1));

        jLabel19.setBackground(new java.awt.Color(204, 0, 0));
        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Push_ViewRecords.png"))); // NOI18N
        jPanel2.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(186, 45, -1, -1));

        jPanel5.setBackground(new java.awt.Color(251, 109, 72));
        jPanel2.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 80, 280, 10));

        jLabel16.setFont(new java.awt.Font("LT Binary Neue Round", 0, 12)); // NOI18N
        jLabel16.setText("Enriching Minds, Empowering Futures");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 100, -1, -1));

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
        tbl_issueBookDisplay.setFont(new java.awt.Font("LT Binary Neue Round", 0, 10)); // NOI18N
        tbl_issueBookDisplay.setFuenteFilas(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        tbl_issueBookDisplay.setFuenteFilasSelect(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        tbl_issueBookDisplay.setFuenteHead(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        tbl_issueBookDisplay.setRowHeight(40);
        jScrollPane1.setViewportView(tbl_issueBookDisplay);
        if (tbl_issueBookDisplay.getColumnModel().getColumnCount() > 0) {
            tbl_issueBookDisplay.getColumnModel().getColumn(0).setPreferredWidth(5);
            tbl_issueBookDisplay.getColumnModel().getColumn(1).setPreferredWidth(35);
            tbl_issueBookDisplay.getColumnModel().getColumn(3).setPreferredWidth(45);
            tbl_issueBookDisplay.getColumnModel().getColumn(4).setPreferredWidth(45);
            tbl_issueBookDisplay.getColumnModel().getColumn(5).setPreferredWidth(40);
        }

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 510, 340));

        jLabel2.setFont(new java.awt.Font("Lucida Console", 1, 24)); // NOI18N
        jLabel2.setText("X");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(509, 7, -1, -1));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Mini_Logo.png"))); // NOI18N
        jPanel2.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 490, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Icon7.png"))); // NOI18N
        jLabel12.setText("jLabel9");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 480, 70, 70));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 0, 530, 550));

        setSize(new java.awt.Dimension(860, 550));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        Home_Page home = new Home_Page();   // Create Home_Page object
        home.setVisible(true);      // Make Home_Page visible
        dispose();       // Dispose current frame
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jPanel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9MouseClicked
        Home_Page home = new Home_Page();       // Create Home_Page object
        home.setVisible(true);      // Make Home_Page visible
        dispose();      // Dispose current fram
    }//GEN-LAST:event_jPanel9MouseClicked

    private void button_SearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_SearchActionPerformed
        if(date_fromDate.getDatoFecha() != null && date_toDate.getDatoFecha() != null){ // Check if dates are selected
            clearTable();
            search();   // Perform search
        }else {
            JOptionPane.showMessageDialog(this, "Please Select a Date!");
        }
        
        
    }//GEN-LAST:event_button_SearchActionPerformed

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        System.exit(0);     // Exit application
    }//GEN-LAST:event_jLabel2MouseClicked

    private void button_DeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_DeleteActionPerformed
        java.util.Date fromDate = date_fromDate.getDatoFecha(); // Get from date
        java.util.Date toDate = date_toDate.getDatoFecha(); // Get to date

        if (fromDate != null && toDate != null) {
            deleteRecordsByDateRange(fromDate, toDate); // Call deleteRecordsByDateRange method with selected dates
        } else {
            JOptionPane.showMessageDialog(this, "Please select both from and to dates.");
        }
    }//GEN-LAST:event_button_DeleteActionPerformed

    private void button_All1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button_All1ActionPerformed
        clearTable();
        setIssueBookDisplayToTable();   // Populate table with all issue book details
    }//GEN-LAST:event_button_All1ActionPerformed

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
            java.util.logging.Logger.getLogger(View_Records.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(View_Records.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(View_Records.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(View_Records.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new View_Records().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private necesario.RSMaterialButtonCircle button_All1;
    private necesario.RSMaterialButtonCircle button_Delete;
    private necesario.RSMaterialButtonCircle button_Search;
    private rojeru_san.componentes.RSDateChooser date_fromDate;
    private rojeru_san.componentes.RSDateChooser date_toDate;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private rojeru_san.complementos.RSTableMetro tbl_issueBookDisplay;
    // End of variables declaration//GEN-END:variables
}
