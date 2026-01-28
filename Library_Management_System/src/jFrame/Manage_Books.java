package jFrame;

import java.sql.Connection;                     // Importing the Connection class for database connections
import java.sql.DriverManager;                  // Importing the DriverManager class for managing JDBC drivers
import javax.swing.table.DefaultTableModel;     // Importing the DefaultTableModel class for table models
import java.sql.ResultSet;                      // Importing the ResultSet class for handling SQL query results
import java.sql.PreparedStatement;              // Importing the PreparedStatement class for SQL statements
import java.sql.SQLException;                   // Importing the SQLException class for handling SQL exceptions
import java.sql.Statement;                      // Importing the Statement class for SQL statements
import javax.swing.JOptionPane;                 // Importing the JOptionPane class for dialogs
 
//MANAGE BOOKS
public class Manage_Books extends javax.swing.JFrame {

    String book_Name, author;   // Declare book name and author as strings
    int book_Id, quantity;      // Declare book ID and quantity as integers
    DefaultTableModel model;    // Declare model for the table
    
    // Constructor
    public Manage_Books() {
        initComponents();           // Initialize the components of the form
        setBookDetailsToTable();    // Load book details into the table when the form is created
    }
    
        //Passing book details into the ---> table
        public void setBookDetailsToTable(){

            try {
                // Load the MySQL JDBC driver
                Class.forName("com.mysql.jdbc.Driver");
                // Establish a connection to the database
                // INSTANTIATION: Creating an instance of the Connection class
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", "");
                // Create a statement to execute SQL queries
                // INSTANTIATION: Creating an instance of the Statement class
                Statement st = con.createStatement();
                // Execute a query to retrieve all book details
                // INSTANTIATION: Creating an instance of the ResultSet class
                ResultSet rs = st.executeQuery("select * from book_details");

                // Iterate through the result set and add rows to the table
                while (rs.next()){
                    String bookId = rs.getString("book_id");
                    String bookName = rs.getString("book_name");
                    String author = rs.getString("author");
                    int quantity = rs.getInt("quantity");

                    // Create an array with the book details
                    // INSTANTIATION: Accessing the DefaultTableModel instance and adding a row
                    Object[] obj = {bookId, bookName, author, quantity};
                    // Get the model of the table and add a new row with the book details
                    model = (DefaultTableModel) tbl_bookDetails.getModel();
                    model.addRow(obj);
                }
                
            }catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Database connection failed. Please make sure XAMPP is running.", "Database Error", JOptionPane.ERROR_MESSAGE);
            }
    }
    
    //Adding books to ---> book_Detais table
    public boolean addBook(){
        boolean isAdded = false; // Initialize the boolean flag for successful addition
        
            // Check if any field is empty
            if (txt_bookId.getText().isEmpty() || txt_bookName.getText().isEmpty() || txt_authorName.getText().isEmpty() || txt_quantity.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields must be filled out", "Input Error", JOptionPane.ERROR_MESSAGE);
                return isAdded;
            }
            // Check if book ID is numeric
            if (!isNumeric(txt_bookId.getText())) {
               JOptionPane.showMessageDialog(this, "Only numeric inputs are allowed in the Book ID field", "Input Error", JOptionPane.ERROR_MESSAGE);
               return isAdded;
           }
           // Parse the book details from the input fields
           book_Id = Integer.parseInt(txt_bookId.getText());
           book_Name = txt_bookName.getText();
           author = txt_authorName.getText();
           quantity = Integer.parseInt(txt_quantity.getText());
            
           // Check if quantity exceeds 100
            if (quantity > 100) {
               JOptionPane.showMessageDialog(this, "Quantity cannot exceed 100", "Input Error", JOptionPane.ERROR_MESSAGE);
               return isAdded;
            }
             // Check for duplicate book ID or book name
            if (isDuplicate(book_Id, book_Name)) {
               return isAdded;
            }   
        
                try {
                    // Get the database connection
                    Connection con = DBConnection.getConnection();
                     // Prepare the SQL statement for inserting a new book
                    String sql = "insert into book_details values(?, ?, ?, ?)";
                    PreparedStatement pst = con.prepareStatement(sql);

                    // Set the parameters for the prepared statement
                    pst.setInt(1, book_Id);
                    pst.setString(2, book_Name);
                    pst.setString(3, author);
                    pst.setInt(4, quantity);
                    
                    // Execute the update and check if the row was inserted
                    int rowCount = pst.executeUpdate();
                    if (rowCount > 0){
                        isAdded = true;
                    }else{
                        isAdded = false;
                    }
                }catch (SQLException e){
                    e.printStackTrace();
                }   
        return isAdded; // Return the result of the addition
    }
    
    //Method to check if a string is numeric
    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) { 
            return false;           // Return false if the string is null or empty
        }
        try {
            Integer.parseInt(str);  // Try to parse the string as an integer
            return true;            // Return true if parsing is successful
        } catch (NumberFormatException e) {
            return false;           // Return false if parsing fails
        }
    }
    
    //Method to check for duplicate book_id or book_name
    private boolean isDuplicate(int bookId, String bookName) {
            try {
                // Get the database connection
                Connection con = DBConnection.getConnection();
                // Prepare the SQL statement to check for duplicates
                String sql = "select * from book_details where book_id = ? or book_name = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, bookId);
                pst.setString(2, bookName);
                ResultSet rs = pst.executeQuery();

                // Check if there are any results (duplicates found)
                if (rs.next()) {
                    if (rs.getInt("book_id") == bookId) {
                        JOptionPane.showMessageDialog(this, "Book Id already exists!", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
                    } else if (rs.getString("book_name").equals(bookName)) {
                        JOptionPane.showMessageDialog(this, "Book Name already exists!", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
                    }
                    return true; // Return true if a duplicate is found
                }

            }catch (SQLException e){
                e.printStackTrace();
            } 
        return false; // Return false if no duplicates are found
    }
    
    // Method to update books
    public boolean updateBook(){
        boolean isUpdated = false; // Initialize the boolean flag for successful update
        
        // Check if any field is empty
        if (txt_bookId.getText().isEmpty() || txt_bookName.getText().isEmpty() || txt_authorName.getText().isEmpty() || txt_quantity.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled out", "Input Error", JOptionPane.ERROR_MESSAGE);
            return isUpdated;
        }
        // Check if book ID is numeric
        if (!isNumeric(txt_bookId.getText())) {
            JOptionPane.showMessageDialog(this, "Only numeric inputs are allowed in the Book ID field", "Input Error", JOptionPane.ERROR_MESSAGE);
            return isUpdated;
        }
        // Parse the book details from the input fields
        book_Id = Integer.parseInt(txt_bookId.getText());
        book_Name = txt_bookName.getText();
        author = txt_authorName.getText();
        quantity = Integer.parseInt(txt_quantity.getText());
        // Check if quantity exceeds 100
        if (quantity > 100) {
            JOptionPane.showMessageDialog(this, "Quantity cannot exceed 100", "Input Error", JOptionPane.ERROR_MESSAGE);
            return isUpdated;
        }        
        // Check for duplicate book name
        if (isDuplicateUpdate(book_Id, book_Name)) {
            return isUpdated;
        }
        
            try{
                // Get the database connection
                Connection con = DBConnection.getConnection();
                // Prepare the SQL statement for updating a book
                String sql = "update book_details set book_name = ?, author = ?, quantity = ? where book_id = ?";
                PreparedStatement pst = con.prepareStatement(sql);
                
                // Set the parameters for the prepared statement
                pst.setString(1, book_Name);
                pst.setString(2, author);
                pst.setInt(3, quantity);
                pst.setInt(4, book_Id);

                 // Execute the update and check if the row was updated
                int rowCount = pst.executeUpdate();
                if (rowCount > 0) {
                    isUpdated = true;
                }else{
                    isUpdated = false;
                }

            }catch (SQLException e){
               e.printStackTrace();
        }
        return isUpdated; // Return the result of the update
    }
    
    // Method to check for duplicate book name during update
    private boolean isDuplicateUpdate(int bookId, String bookName) {
            try {
                // Get the database connection
                Connection con = DBConnection.getConnection();
                // Prepare the SQL statement to check for duplicates
                String sql = "select * from book_details where (book_id != ?) and (book_name = ?)";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setInt(1, bookId);
                pst.setString(2, bookName);
                ResultSet rs = pst.executeQuery();

                 // Check if there are any results (duplicates found)
                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Book Name already exists!", "Duplicate Error", JOptionPane.ERROR_MESSAGE);
                    return true;
                }

            }catch (SQLException e){
                    e.printStackTrace();
            } 
        return false;
    }
    
     // Method to delete book details
public boolean deleteBook() {
    boolean isDeleted = false; // Initialize the boolean flag for successful deletion

    // Check if any field is empty
    if (txt_bookId.getText().isEmpty() || txt_bookName.getText().isEmpty() || txt_authorName.getText().isEmpty() || txt_quantity.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "All fields must be filled out", "Input Error", JOptionPane.ERROR_MESSAGE);
        return isDeleted;
    }
    
    // Check if book ID is numeric
    if (!isNumeric(txt_bookId.getText())) {
        JOptionPane.showMessageDialog(this, "Only numeric inputs are allowed in the Book ID field", "Input Error", JOptionPane.ERROR_MESSAGE);
        return isDeleted;
    }

    // Parse the book ID from the input field
    book_Id = Integer.parseInt(txt_bookId.getText());
    book_Name = txt_bookName.getText();
    author = txt_authorName.getText();
    quantity = Integer.parseInt(txt_quantity.getText());

        try {
            // Get the database connection
            Connection con = DBConnection.getConnection();
            // Prepare the SQL statement to select the book details
            String sql = "select * from book_details where book_id = ?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, book_Id);
            ResultSet rs = pst.executeQuery();

            // Check if the book ID exists and matches the provided details
            if (rs.next()) {
                // Retrieve details from the database
                String dbBookName = rs.getString("book_name");
                String dbAuthor = rs.getString("author");
                int dbQuantity = rs.getInt("quantity");

                // Check if the details match
                if (book_Name.equals(dbBookName) && author.equals(dbAuthor) && quantity == dbQuantity) {
                    // Prepare the SQL statement for deleting the book
                    sql = "delete from book_details where book_id = ?";
                    pst = con.prepareStatement(sql);
                    pst.setInt(1, book_Id);

                    // Execute the deletion and check if the row was deleted
                    int rowCount = pst.executeUpdate();
                    if (rowCount > 0) {
                        isDeleted = true;
                    } else {
                        isDeleted = false;
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Book details do not match with the provided Book ID", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Book ID does not exist", "Input Error", JOptionPane.ERROR_MESSAGE);
            }

        }catch (SQLException e){
            e.printStackTrace();
    } 

    return isDeleted; // Return the result of the deletion
}
    
    
    //Method to clear duplicates in table
    public void clearTable(){
        DefaultTableModel model = (DefaultTableModel) tbl_bookDetails.getModel();
        model.setRowCount(0); // Clear all rows in the table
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
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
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
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel1MouseEntered(evt);
            }
        });
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 13, -1, -1));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 40));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Enter Book ID:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(13, 140, -1, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_ID.png"))); // NOI18N
        jPanel1.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 165, -1, -1));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_BookName.png"))); // NOI18N
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 254, -1, -1));

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Enter Book Name:");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(13, 230, -1, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_Author.png"))); // NOI18N
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 330, -1, -1));

        jLabel6.setBackground(new java.awt.Color(255, 255, 255));
        jLabel6.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Author Name:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(13, 310, -1, -1));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_Quantity.png"))); // NOI18N
        jPanel1.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 410, -1, -1));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Quantity:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(13, 390, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/PUP.png"))); // NOI18N
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 5, 50, -1));

        jLabel10.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Library Management System");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, -1, -1));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 330, 550));

        jPanel3.setBackground(new java.awt.Color(241, 228, 195));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Lucida Console", 1, 24)); // NOI18N
        jLabel2.setText("X");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 10, -1, -1));

        jLabel4.setBackground(new java.awt.Color(198, 61, 47));
        jLabel4.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(198, 61, 47));
        jLabel4.setText("MANAGE BOOKS");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 50, -1, -1));

        jPanel4.setBackground(new java.awt.Color(251, 109, 72));
        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 80, 300, -1));

        jLabel19.setBackground(new java.awt.Color(204, 0, 0));
        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Mange.png"))); // NOI18N
        jPanel3.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 45, -1, -1));

        jLabel16.setFont(new java.awt.Font("LT Binary Neue Round", 0, 12)); // NOI18N
        jLabel16.setText("Master Your Books, Maximize Your Time !");
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(135, 100, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Mini_Logo.png"))); // NOI18N
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 495, -1, -1));

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Icon6.png"))); // NOI18N
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 490, 120, 50));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 0, 530, 550));

        setSize(new java.awt.Dimension(860, 551));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseClicked
        Home_Page home = new Home_Page(); // Create an instance of Home_Page
        home.setVisible(true); // Make the Home_Page visible
        dispose();  // Close the current frame
    }//GEN-LAST:event_jLabel1MouseClicked

    private void txt_bookIdFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_bookIdFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_bookIdFocusLost

    private void txt_bookNameFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_bookNameFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_bookNameFocusLost

    private void txt_authorNameFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_authorNameFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_authorNameFocusLost

    private void txt_quantityFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_quantityFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_quantityFocusLost

    private void rSMaterialButtonCircle3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle3ActionPerformed
         if (deleteBook() == true){ // If book deletion is successful
            JOptionPane.showMessageDialog(this, "Book Deleted!");
            clearTable();
            setBookDetailsToTable(); // Reload book details into the table
        }else{
            JOptionPane.showMessageDialog(this, "Deleting Failed!");
        }
    }//GEN-LAST:event_rSMaterialButtonCircle3ActionPerformed

    private void rSMaterialButtonCircle4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle4ActionPerformed
        if (addBook() == true){ // If book addition is successful
            JOptionPane.showMessageDialog(this, "Book Added!");
            clearTable();
            setBookDetailsToTable(); // Reload book details into the table
        }else{
            JOptionPane.showMessageDialog(this, "Adding Book, Failed!");
        }
            
    }//GEN-LAST:event_rSMaterialButtonCircle4ActionPerformed

    private void rSMaterialButtonCircle5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle5ActionPerformed
        if (updateBook() == true){ // If book update is successful
            JOptionPane.showMessageDialog(this, "Book Updated!");
            clearTable();
            setBookDetailsToTable(); // Reload book details into the table
        }else{
            JOptionPane.showMessageDialog(this, "Updating Failed!");
        }
    }//GEN-LAST:event_rSMaterialButtonCircle5ActionPerformed

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        System.exit(0); // Exit the application
    }//GEN-LAST:event_jLabel2MouseClicked

    private void jPanel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel2MouseClicked
        Home_Page home = new Home_Page(); // Create an instance of Home_Page
        home.setVisible(true); // Make the Home_Page visible
        dispose();   // Close the current frame
    }//GEN-LAST:event_jPanel2MouseClicked

    private void jLabel1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel1MouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_jLabel1MouseEntered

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
            java.util.logging.Logger.getLogger(Manage_Books.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Manage_Books.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Manage_Books.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Manage_Books.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Manage_Books().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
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
