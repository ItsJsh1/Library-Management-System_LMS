package jFrame;

import java.sql.ResultSet;              // Importing the ResultSet class for handling SQL query results
import java.sql.PreparedStatement;      // Importing the PreparedStatement class for executing parameterized SQL queries
import java.sql.Connection;             // Importing the Connection class for managing the database connection
import javax.swing.JOptionPane;         // Importing the JOptionPane class for showing dialog boxes

public class Return_Book extends javax.swing.JFrame {

   
    public Return_Book() {
        initComponents(); // Initializing the components of the JFrame
    }
    
    //To fetch the issue book details from the database and display it to panel
    public void getIssueBookDetails() {
        // Validate input fields
        if (validateFields()) {    
            // Parsing book ID from the text field
            int bookId = Integer.parseInt(txt_bookId.getText());
            // Parsing student ID from the text field
            int studentId = Integer.parseInt(txt_studentId.getText());
            try {
                // Establishing a connection to the database
                Connection con = DBConnection.getConnection();
                String sql = "select * from issue_book_details where book_id = ? and student_id = ? and status = ?";
                
                PreparedStatement pst = con.prepareStatement(sql);  // Preparing the SQL query
                pst.setInt(1, bookId);                              // Setting the book ID parameter
                pst.setInt(2, studentId);                           // Setting the student ID parameter
                pst.setString(3, "pending");                        // Setting the status parameter
                
                ResultSet rs = pst.executeQuery();                              // Executing the query and getting the result set
                if (rs.next()) {                                                // If there is a matching record
                    lbl_issueId.setText(rs.getString("id"));                    // Displaying the issue ID
                    lbl_bookName.setText(rs.getString("book_name"));            // Displaying the book name
                    lbl_studentName.setText(rs.getString("student_name"));      // Displaying the student name
                    lbl_issueDate.setText(rs.getString("issue_date"));          // Displaying the issue date
                    lbl_dueDate.setText(rs.getString("due_date"));              // Displaying the due date
                    lbl_bookError.setText("");                                  // Clearing the error label
                } else {                                                        // If no matching record is found
                    lbl_bookError.setText("No Record Found");                   // Displaying an error message
                    clearLabels();                                              // Clearing the labels
                } 
            } catch (Exception e) {  
                e.printStackTrace(); 
            }
        }
    }
    
    // UPDATING BOOK COUNTS
    public void updateBookCount() {
        int bookId = Integer.parseInt(txt_bookId.getText());        // Parsing the book ID from the text field
        
        try {
            Connection con = DBConnection.getConnection();          // Establishing a connection to the database
            String sql = "update book_details set quantity = quantity + 1 where book_id = ?"; 
            PreparedStatement pst = con.prepareStatement(sql);      // Preparing the SQL query
            pst.setInt(1, bookId);                                  // Setting the book ID parameter
            
            int rowCount = pst.executeUpdate();
            
            if (rowCount > 0) {         // If the update was successful
                JOptionPane.showMessageDialog(this, "Book Count has been Updated!");
            } else {                    // If the update failed
                JOptionPane.showMessageDialog(this, "Can't update book count!");
            }
        } catch (Exception e) { 
            e.printStackTrace();
        }
    }
    
    // return the book
    public boolean returnBook() {
        boolean isReturned = false;                                         // Initializing the return status
        if (validateFields()) {                                             // Validate input fields
            int bookId = Integer.parseInt(txt_bookId.getText());            // Parsing the book ID from the text field
            int studentId = Integer.parseInt(txt_studentId.getText());      // Parsing the student ID from the text field
        
            try {
                Connection con = DBConnection.getConnection();              // Establishing a connection to the database
                String sql = "update issue_book_details set status = ? where student_id = ? and book_id = ? and status = ?";
                        
                PreparedStatement pst = con.prepareStatement(sql);          // Preparing the SQL query
                pst.setString(1, "returned");                               // Setting the status parameter to 'returned'
                pst.setInt(2, studentId);                                   // Setting the student ID parameter
                pst.setInt(3, bookId);                                      // Setting the book ID parameter
                pst.setString(4, "pending");                                // Setting the status parameter to 'pending'
                
                int rowCount = pst.executeUpdate();                         // Executing the update query
                if (rowCount > 0) {                                         // If the update was successful                         
                    isReturned = true;                                      // Setting the return status to true
                } else {                                                    // If the update failed
                    isReturned = false;                                     // Setting the return status to false
                    lbl_bookError.setText("No Record Found");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return isReturned;   // Returning the return status
    }
    
    // Validate fields
    private boolean validateFields() {
        if (txt_bookId.getText().isEmpty() || txt_studentId.getText().isEmpty()) {                    // Checking if any field is empty
            JOptionPane.showMessageDialog(this, "Fill all the given fields first!");
            return false;    // Returning false if fields are not valid
        }
        if (!txt_bookId.getText().matches("\\d+") || !txt_studentId.getText().matches("\\d+")) {      // Checking if fields contain only numeric characters
            JOptionPane.showMessageDialog(this, "Only numeric characters are allowed in Book ID and Student ID fields!");
            return false;   // Returning false if fields are not valid
        }
        return true;        // Returning true if fields are valid
    }
    
    // Clear labels
    private void clearLabels() {
        lbl_issueId.setText("");        // Clearing the issue ID label
        lbl_bookName.setText("");       // Clearing the book name label
        lbl_studentName.setText("");    // Clearing the student name label
        lbl_issueDate.setText("");      // Clearing the issue date label
        lbl_dueDate.setText("");        // Clearing the due date label
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txt_bookId = new app.bolivia.swing.JCTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        txt_studentId = new app.bolivia.swing.JCTextField();
        rSMaterialButtonCircle5 = new necesario.RSMaterialButtonCircle();
        rSMaterialButtonCircle6 = new necesario.RSMaterialButtonCircle();
        jLabel2 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lbl_issueDate = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        lbl_issueId = new javax.swing.JLabel();
        lbl_bookName = new javax.swing.JLabel();
        lbl_studentName = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        lbl_dueDate = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lbl_bookError = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(860, 550));
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(241, 228, 195));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setBackground(new java.awt.Color(198, 61, 47));
        jLabel4.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(198, 61, 47));
        jLabel4.setText("RETURN BOOKS");
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 70, -1, -1));

        jLabel19.setBackground(new java.awt.Color(204, 0, 0));
        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Is.png"))); // NOI18N
        jPanel4.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 65, -1, -1));

        jPanel5.setBackground(new java.awt.Color(251, 109, 72));
        jPanel4.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, 280, 10));

        jLabel16.setFont(new java.awt.Font("LT Binary Neue Round", 0, 12)); // NOI18N
        jLabel16.setText("Efficiency Through Information Excellence");
        jPanel4.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(117, 120, -1, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Book.png"))); // NOI18N
        jPanel4.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, -1, -1));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel3.setText("Book ID:");
        jPanel4.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, -1, -1));

        txt_bookId.setBackground(new java.awt.Color(241, 228, 195));
        txt_bookId.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, new java.awt.Color(198, 61, 47)));
        txt_bookId.setFont(new java.awt.Font("LT Binary Neue Round", 0, 12)); // NOI18N
        txt_bookId.setPlaceholder("Enter Book ID . . .");
        txt_bookId.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_bookIdFocusLost(evt);
            }
        });
        txt_bookId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_bookIdActionPerformed(evt);
            }
        });
        jPanel4.add(txt_bookId, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 220, 240, -1));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel7.setText("Student ID:");
        jPanel4.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Id.png"))); // NOI18N
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 350, -1, -1));

        txt_studentId.setBackground(new java.awt.Color(241, 228, 195));
        txt_studentId.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, new java.awt.Color(198, 61, 47)));
        txt_studentId.setFont(new java.awt.Font("LT Binary Neue Round", 0, 12)); // NOI18N
        txt_studentId.setPlaceholder("Enter Student ID . . .");
        txt_studentId.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_studentIdFocusLost(evt);
            }
        });
        jPanel4.add(txt_studentId, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 350, 240, -1));

        rSMaterialButtonCircle5.setBackground(new java.awt.Color(0, 204, 102));
        rSMaterialButtonCircle5.setText("FIND BOOK");
        rSMaterialButtonCircle5.setFont(new java.awt.Font("LT Binary Neue Round", 1, 18)); // NOI18N
        rSMaterialButtonCircle5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rSMaterialButtonCircle5ActionPerformed(evt);
            }
        });
        jPanel4.add(rSMaterialButtonCircle5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 430, 170, 60));

        rSMaterialButtonCircle6.setBackground(new java.awt.Color(51, 153, 255));
        rSMaterialButtonCircle6.setText("RETURN BOOK");
        rSMaterialButtonCircle6.setFont(new java.awt.Font("LT Binary Neue Round", 1, 18)); // NOI18N
        rSMaterialButtonCircle6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rSMaterialButtonCircle6ActionPerformed(evt);
            }
        });
        jPanel4.add(rSMaterialButtonCircle6, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 430, 170, 60));

        jLabel2.setFont(new java.awt.Font("Lucida Console", 1, 24)); // NOI18N
        jLabel2.setText("X");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(498, 8, -1, -1));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Mini_Logo.png"))); // NOI18N
        jPanel4.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 490, -1, -1));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Icon8.png"))); // NOI18N
        jLabel10.setText("jLabel10");
        jPanel4.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 160, 190, 260));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 0, 520, 550));

        jPanel6.setBackground(new java.awt.Color(198, 61, 47));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        jPanel6.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 40));

        jLabel20.setBackground(new java.awt.Color(204, 0, 0));
        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Return.png"))); // NOI18N
        jPanel6.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 75, -1, -1));

        jLabel15.setBackground(new java.awt.Color(198, 61, 47));
        jLabel15.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("ISSUED BOOK DETAILS");
        jPanel6.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, -1, -1));

        jLabel1.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Due Date: ");
        jPanel6.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 450, -1, -1));

        lbl_issueDate.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_issueDate.setForeground(new java.awt.Color(0, 255, 102));
        jPanel6.add(lbl_issueDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 365, 170, 30));

        jLabel22.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Book Name:");
        jPanel6.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, -1, -1));

        jLabel23.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Student Name:");
        jPanel6.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 290, -1, -1));

        lbl_issueId.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_issueId.setForeground(new java.awt.Color(0, 255, 102));
        jPanel6.add(lbl_issueId, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 145, 170, 30));

        lbl_bookName.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_bookName.setForeground(new java.awt.Color(0, 255, 102));
        jPanel6.add(lbl_bookName, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 215, 170, 30));

        lbl_studentName.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_studentName.setForeground(new java.awt.Color(0, 255, 102));
        jPanel6.add(lbl_studentName, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 285, 170, 30));

        jLabel30.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setText("Issued ID:");
        jPanel6.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, -1, -1));

        lbl_dueDate.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_dueDate.setForeground(new java.awt.Color(51, 255, 255));
        jPanel6.add(lbl_dueDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 445, 170, 30));

        jLabel6.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Issue Date:");
        jPanel6.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, -1, -1));

        lbl_bookError.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_bookError.setForeground(new java.awt.Color(51, 255, 255));
        jPanel6.add(lbl_bookError, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 500, 170, 30));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/PUP.png"))); // NOI18N
        jPanel6.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 10, -1, -1));
        jPanel6.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, 280, 5));

        getContentPane().add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 340, 550));

        setSize(new java.awt.Dimension(860, 550));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel5MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel5MouseClicked
        Home_Page home = new Home_Page();       
        home.setVisible(true);       // Making the Home_Page visible
        dispose();      // Closing the current frame
    }//GEN-LAST:event_jLabel5MouseClicked

    private void jPanel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9MouseClicked
        Home_Page home = new Home_Page();       // Creating a new Home_Page instance
        home.setVisible(true);       // Making the Home_Page visible
        dispose();      // Closing the current frame
    }//GEN-LAST:event_jPanel9MouseClicked

    private void txt_bookIdFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_bookIdFocusLost
       
    }//GEN-LAST:event_txt_bookIdFocusLost

    private void txt_studentIdFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_studentIdFocusLost
        
    }//GEN-LAST:event_txt_studentIdFocusLost

    private void txt_bookIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_bookIdActionPerformed
        
    }//GEN-LAST:event_txt_bookIdActionPerformed

    private void rSMaterialButtonCircle5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle5ActionPerformed
        getIssueBookDetails();  // Fetching issue book details when the button is clicked
    }//GEN-LAST:event_rSMaterialButtonCircle5ActionPerformed

    private void rSMaterialButtonCircle6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle6ActionPerformed
        if (returnBook() == true) {     // If the book return is successful
                JOptionPane.showMessageDialog(this, "Book Returned Successfully");
                updateBookCount();    // Updating the book count
            }else{                   // If the book return fails
                JOptionPane.showMessageDialog(this, "Book Returned Failed");
        }    
    }//GEN-LAST:event_rSMaterialButtonCircle6ActionPerformed

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        System.exit(0);     // Exiting the application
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
            java.util.logging.Logger.getLogger(Return_Book.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Return_Book.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Return_Book.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Return_Book.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Return_Book().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel lbl_bookError;
    private javax.swing.JLabel lbl_bookName;
    private javax.swing.JLabel lbl_dueDate;
    private javax.swing.JLabel lbl_issueDate;
    private javax.swing.JLabel lbl_issueId;
    private javax.swing.JLabel lbl_studentName;
    private necesario.RSMaterialButtonCircle rSMaterialButtonCircle5;
    private necesario.RSMaterialButtonCircle rSMaterialButtonCircle6;
    private app.bolivia.swing.JCTextField txt_bookId;
    private app.bolivia.swing.JCTextField txt_studentId;
    // End of variables declaration//GEN-END:variables
}
