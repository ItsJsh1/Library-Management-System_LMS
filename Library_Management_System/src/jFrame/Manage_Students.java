package jFrame;

import java.sql.Connection;                     // Importing the Connection class for database connections
import java.sql.DriverManager;                  // Importing the DriverManager class for managing JDBC drivers
import javax.swing.table.DefaultTableModel;     // Importing the DefaultTableModel class for table models
import java.sql.ResultSet;                      // Importing the ResultSet class for handling SQL query results
import java.sql.PreparedStatement;              // Importing the PreparedStatement class for SQL statements
import java.sql.SQLException;                   // Importing the SQLException class for handling SQL exceptions
import java.sql.Statement;                      // Importing the Statement class for SQL statements
import javax.swing.JOptionPane;                 // Importing the JOptionPane class for dialogs

// Main class for managing student information
public class Manage_Students extends javax.swing.JFrame {

    // Declare variables to hold student information
    String studentName, program, yearLevel;
    int studentId; 
    DefaultTableModel model;    // Table model for displaying student details
    
    // Constructor to initialize components and load student details
    public Manage_Students() {
        initComponents();
        setStudentDetailsToTable(); // Populate table with student details
    }
    
        // Method to load student details from the database into the table
        public void setStudentDetailsToTable(){

            try {
                // Load MySQL driver and establish database connection
                Class.forName("com.mysql.jdbc.Driver");
                // INSTANTIATION: Creating an instance of the Connection class
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", ""); // Establish database connection
                // INSTANTIATION: Creating an instance of Statement
                Statement st = con.createStatement();
                // INSTANTIATION: Creating an instance of ResultSet to execute and hold query results 
                ResultSet rs = st.executeQuery("select * from student_details"); // Execute query to fetch all student details           

                // Iterate through result set and add each student to the table
                while (rs.next()){
                    int StudentId = rs.getInt("student_Id");    // Fetch student ID
                    String StudentName = rs.getString("name");  // Fetch student name
                    String Program = rs.getString("program");   // Fetch student program
                    String YearLevel = rs.getString("year");    // Fetch student year level

                    Object[] obj = {StudentId, StudentName, Program, YearLevel};
                    model = (DefaultTableModel) tbl_studentDetails.getModel();
                    model.addRow(obj);
                }

            }catch (Exception e){
                JOptionPane.showMessageDialog(this, "Database connection failed. Please make sure XAMPP is running.", "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
        
    // Method to add a student to the student_details table
    public boolean addStudent(){
        boolean isAdded = false; // Flag to check if student was added successfully
        
        // Validate fields
        if (txt_studentId.getText().isEmpty() || txt_studentName.getText().isEmpty() ||
            combo_ProgramName.getSelectedItem() == null || combo_YearLevel.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "All fields must be filled");
            return false;
        }
        
        // Validate studentId is numeric
        try {
            studentId = Integer.parseInt(txt_studentId.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Student ID must be numeric");
            return false; // Return false if any field is empty
        }
        
        studentName = txt_studentName.getText(); // Get student name from text field
        // Validate studentName format (Last Name, First Name)
        if (!studentName.matches("^[a-zA-Z]+(,\\s[a-zA-Z]+(\\s[a-zA-Z]+)*)+$")) {
            JOptionPane.showMessageDialog(this, "Student Name must be in the format 'Last Name, First Name' or vice versa");
            return false; // Return false if student name format is incorrect
        }
        program = combo_ProgramName.getSelectedItem().toString(); // Get program from combo box
        yearLevel = combo_YearLevel.getSelectedItem().toString(); // Get year level from combo box
        
        // Check for duplicate student name
        if (isDuplicateStudentName(studentName)) {
            JOptionPane.showMessageDialog(this, "Student Name already exists");
            return false; // Return false if duplicate student name exists
        }
        
        // Check for duplicate student ID
        if (isDuplicateStudentId(studentId)) {
            JOptionPane.showMessageDialog(this, "Student ID already exists");
            return false; // Return false if duplicate student ID exists
        }
               
            try {
                Connection con = DBConnection.getConnection();
                String sql = "insert into student_details values(?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(sql);

                pst.setInt(1, studentId);       // Set student ID in query
                pst.setString(2, studentName);  // Set student name in query
                pst.setString(3, program);      // Set program in query
                pst.setString(4, yearLevel);    // Set year level in query

                int rowCount = pst.executeUpdate();  // Execute update
                if (rowCount > 0){
                    isAdded = true; // Set flag to true if row is inserted
                }else{
                    isAdded = false; // Set flag to false if row is not inserted
                }

            }catch (SQLException e){
               e.printStackTrace();
        }
        return isAdded;
    }
    
    // Method to check for duplicate student ID
    public boolean isDuplicateStudentId(int studentId) {
        boolean isDuplicate = false;
            try {
                Connection con = DBConnection.getConnection();
                String sql = "select * from student_details where student_Id = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, studentId);
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    isDuplicate = true;
                }
            }catch (SQLException e){
               e.printStackTrace();
        }
        return isDuplicate;
    }
    
    // Method to check for duplicate student name
    public boolean isDuplicateStudentName(String studentName) {
        boolean isDuplicate = false;                            // Flag to indicate if student ID is duplicate
            try { 
                Connection con = DBConnection.getConnection();
                String sql = "select * from student_details where name = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, studentName);
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    isDuplicate = true; // Set flag to true if duplicate student ID exists
                }
            }catch (Exception e){
                e.printStackTrace();           
            }
        return isDuplicate;  // Return flag
    }
    
     
    //Update student details
    public boolean updateStudent(){
        boolean isUpdated = false;  // Flag to indicate if student is updated
        
        // Validate fields
        if (txt_studentId.getText().isEmpty() || txt_studentName.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled");
            return false;
        }
        
        // Validate studentId is numeric
        try {
            studentId = Integer.parseInt(txt_studentId.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Student ID must be numeric");
            return false;
        }

        studentName = txt_studentName.getText();
        // Validate studentName format (Last Name, First Name)
        if (!studentName.matches("^[a-zA-Z]+,\\s[a-zA-Z]+$")) {
            JOptionPane.showMessageDialog(this, "Student Name must be in the format 'Last Name, First Name'");
            return false;
        }
        
        program = combo_ProgramName.getSelectedItem().toString();
        yearLevel = combo_YearLevel.getSelectedItem().toString();
              
            try{
                Connection con = DBConnection.getConnection();
                String sql = "update student_details set name = ?, program = ?, year = ? where student_id = ?";
                PreparedStatement pst = con.prepareStatement(sql);

                pst.setString(1, studentName);   // Set student name in query
                pst.setString(2, program);       // Set program in query
                pst.setString(3, yearLevel);     // Set year level in query
                pst.setInt(4, studentId);        // Set student ID in query


                int rowCount = pst.executeUpdate();
                if (rowCount > 0) {
                    isUpdated = true;
                }else{
                    isUpdated = false;
                }

            }catch (SQLException e){
                e.printStackTrace();
        }
        return isUpdated;
    }
    

// Method to delete student details
public boolean deleteStudent() {
    boolean isDeleted = false; // Flag to indicate if student is deleted

    // Validate fields
    if (txt_studentId.getText().isEmpty() || txt_studentName.getText().isEmpty() ||
        combo_ProgramName.getSelectedItem() == null || combo_YearLevel.getSelectedItem() == null) {
        JOptionPane.showMessageDialog(this, "All fields must be filled");
        return false;
    }

        // Validate studentId is numeric
        try {
            studentId = Integer.parseInt(txt_studentId.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Student ID must be numeric");
            return false;
        }

        studentName = txt_studentName.getText();                    // Get student name from text field
        program = combo_ProgramName.getSelectedItem().toString();   // Get program from combo box
        yearLevel = combo_YearLevel.getSelectedItem().toString();    // Get year level from combo box

            try {
                Connection con = DBConnection.getConnection();
                // Fetch student details based on studentId
                String fetchSql = "select name, program, year from student_details where student_Id = ?";
                PreparedStatement fetchPst = con.prepareStatement(fetchSql); // Prepare SQL statement
                fetchPst.setInt(1, studentId); // Set student ID in query
                ResultSet rs = fetchPst.executeQuery();

                if (rs.next()) {
                    String fetchedStudentName = rs.getString("name");   // Fetch student name
                    String fetchedProgram = rs.getString("program");    // Fetch student program
                    String fetchedYearLevel = rs.getString("year");     // Fetch student year level

                    // Check if fetched details match entered details
                    if (!studentName.equalsIgnoreCase(fetchedStudentName) ||
                        !program.equalsIgnoreCase(fetchedProgram) ||
                        !yearLevel.equalsIgnoreCase(fetchedYearLevel)) {
                        JOptionPane.showMessageDialog(this, "Inputted credentials do not match");
                        return false; // Return false if details do not match
                    }

                    // Delete student details
                    String deleteSql = "delete from student_details where student_Id = ?";
                    PreparedStatement deletePst = con.prepareStatement(deleteSql);
                    deletePst.setInt(1, studentId); // Set student ID in query

                    int rowCount = deletePst.executeUpdate();

                    if (rowCount > 0) {
                        isDeleted = true;
                        JOptionPane.showMessageDialog(this, "Student deleted successfully");
                    } else {
                        isDeleted = false;
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Student ID not found");
                }

            } catch (SQLException e) {
                e.printStackTrace();
        }
        return isDeleted;
}
     
    
    //method to clear duplicates in table
    public void clearTable(){
        DefaultTableModel model = (DefaultTableModel) tbl_studentDetails.getModel(); // Get table model
        model.setRowCount(0); // Set row count to 0, clearing the table
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        combo_YearLevel = new javax.swing.JComboBox<>();
        combo_ProgramName = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(198, 61, 47));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(251, 109, 72));
        jPanel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel2MouseClicked(evt);
            }
        });
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("BACK");
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel1MouseClicked(evt);
            }
        });
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 13, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 40));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Enter Student ID:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(13, 140, -1, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_ID.png"))); // NOI18N
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 165, -1, -1));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_Student.png"))); // NOI18N
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(12, 252, -1, -1));

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Enter Student Name:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(13, 230, -1, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_Course.png"))); // NOI18N
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 334, -1, -1));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("PROGRAM:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(13, 310, -1, -1));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_Quantity.png"))); // NOI18N
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 413, -1, -1));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Year Level:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(13, 390, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/PUP.png"))); // NOI18N
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 5, 50, -1));

        jLabel10.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Library Management System");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        combo_YearLevel.setFont(new java.awt.Font("LT Binary Neue Round", 0, 12)); // NOI18N
        combo_YearLevel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1-1", "2-1", "3-1", "4-1" }));
        jPanel1.add(combo_YearLevel, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 420, 250, 30));

        combo_ProgramName.setFont(new java.awt.Font("LT Binary Neue Round", 0, 12)); // NOI18N
        combo_ProgramName.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BSECE", "BSME", "BSA", "BSBA-HRM", "BSBA-MM", "BSAM", "BSIT", "BSED-ENG", "BSED-MATH", "BSOA", "DICT", "DOMT" }));
        combo_ProgramName.setToolTipText("");
        combo_ProgramName.setName(""); // NOI18N
        combo_ProgramName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_ProgramNameActionPerformed(evt);
            }
        });
        jPanel1.add(combo_ProgramName, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 340, 250, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 330, 550));

        jPanel3.setBackground(new java.awt.Color(241, 228, 195));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setBackground(new java.awt.Color(198, 61, 47));
        jLabel4.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(198, 61, 47));
        jLabel4.setText("MANAGE STUDENTS");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 50, -1, -1));

        jPanel4.setBackground(new java.awt.Color(251, 109, 72));
        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, 300, -1));

        jLabel19.setBackground(new java.awt.Color(204, 0, 0));
        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_Raise.png"))); // NOI18N
        jPanel3.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 47, -1, -1));

        jLabel16.setFont(new java.awt.Font("LT Binary Neue Round", 0, 12)); // NOI18N
        jLabel16.setText("Organizing Minds, Inspiring Knowledge Growth");
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(117, 100, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Mini_Logo.png"))); // NOI18N
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 495, -1, -1));

        jLabel2.setFont(new java.awt.Font("Lucida Console", 1, 24)); // NOI18N
        jLabel2.setText("X");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 10, -1, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Icon7.png"))); // NOI18N
        jLabel9.setText("jLabel9");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 475, 70, 70));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 0, 530, 550));

        setSize(new java.awt.Dimension(860, 550));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        Home_Page home = new Home_Page();   // Create new Home_Page object
        home.setVisible(true);              // Make Home_Page visible
        dispose();                          // Close current frame
    }//GEN-LAST:event_jLabel1MouseClicked

    private void txt_studentIdFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_studentIdFocusLost
        
    }//GEN-LAST:event_txt_studentIdFocusLost

    private void txt_studentNameFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_studentNameFocusLost
        
    }//GEN-LAST:event_txt_studentNameFocusLost

    private void rSMaterialButtonCircle3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle3ActionPerformed
         if (deleteStudent() == true){  // Check if student deletion is successful
            JOptionPane.showMessageDialog(this, "Student Info. Deleted!"); 
            clearTable();
            setStudentDetailsToTable(); // Reset table with updated student details
        }else{
            JOptionPane.showMessageDialog(this, "Deleting Failed!");
        }
    }//GEN-LAST:event_rSMaterialButtonCircle3ActionPerformed

    private void rSMaterialButtonCircle4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle4ActionPerformed
        if (addStudent() == true){ // Check if student addition is successful
            JOptionPane.showMessageDialog(this, "Student Info. Added!");
            clearTable();
            setStudentDetailsToTable(); // Reset table with updated student details
        }else{
            JOptionPane.showMessageDialog(this, "Adding Student Info. Failed!");
        }
            
    }//GEN-LAST:event_rSMaterialButtonCircle4ActionPerformed

    private void rSMaterialButtonCircle5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle5ActionPerformed
        if (updateStudent() == true){ // Check if student update is successful
            JOptionPane.showMessageDialog(this, "Student Info. Updated!");
            clearTable();
            setStudentDetailsToTable(); // Reset table with updated student details
        }else{
            JOptionPane.showMessageDialog(this, "Updating Failed!");
        }
    }//GEN-LAST:event_rSMaterialButtonCircle5ActionPerformed

    private void jPanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseClicked
        Home_Page home = new Home_Page(); // Create new Home_Page object
        home.setVisible(true); // Make Home_Page visible
        dispose(); // Close current frame
    }//GEN-LAST:event_jPanel2MouseClicked

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        System.exit(0); // Exit the application
    }//GEN-LAST:event_jLabel2MouseClicked

    private void combo_ProgramNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_ProgramNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_combo_ProgramNameActionPerformed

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
            java.util.logging.Logger.getLogger(Manage_Students.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Manage_Students.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Manage_Students.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Manage_Students.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Manage_Students().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> combo_ProgramName;
    private javax.swing.JComboBox<String> combo_YearLevel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    // End of variables declaration//GEN-END:variables
}
