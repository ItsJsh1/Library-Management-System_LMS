package jFrame;

import java.sql.ResultSet;          // Importing the ResultSet class for database query results
import java.sql.PreparedStatement;  // Importing the PreparedStatement class for executing parameterized queries
import java.sql.Connection;         // Importing the Connection class for database connection
import java.util.Date;              // Importing the Date class for date handling
import javax.swing.JOptionPane;     // Importing JOptionPane class for displaying dialog messages

// Main class for Issuing book
public class Issue_Book extends javax.swing.JFrame {

    // Constructor to initialize the form components
    public Issue_Book() {
        initComponents();
    }
    
     // Method to check if the input is numeric
    private boolean isNumeric(String str) {
        return str.matches("\\d+");
    }
       
    // Method to fetch the book details from the database and display them in the book details panel
        public void getBookDetails(){
            String bookIdStr = txt_bookId.getText();                            // Get book ID from the input field
            if (!isNumeric(bookIdStr)) {                                        // Check if the book ID is numeric
                JOptionPane.showMessageDialog(this, "BOOK ID must be numeric");
                lbl_bookError.setText("Invalid Book ID!");                      // Set error message
                return;
            }

            int bookId = Integer.parseInt(bookIdStr);                           // Convert to integer

            try{
                Connection con = DBConnection.getConnection();                  // Establish a connection to the database
                PreparedStatement pst = con.prepareStatement("select * from book_details where book_id = ?");  // Prepare SQL query
                pst.setInt(1, bookId);                                          // Set the book ID in the query
                ResultSet rs = pst.executeQuery();                              // Execute the query and get the result set

                if(rs.next()){                                                  // If the book ID exists in the database
                    lbl_bookError.setText("");                                  // Clear error message
                    lbl_bookId.setText(rs.getString("book_id"));                // Set the book ID label
                    lbl_bookName.setText(rs.getString("book_name"));            // Set the book name label
                    lbl_bookAuthor.setText(rs.getString("author"));             // Set the author label
                    lbl_quantity.setText(rs.getString("quantity"));             // Set the quantity label
                }else {
                    lbl_bookError.setText("Invalid Book ID!");                  // Display error message for invalid book ID
                }          
            } catch(Exception e){
                e.printStackTrace();
            }      
        }
    
    // Method to fetch the student details from the database and display them in the student details panel
        public void getStudentDetails() {
            String studentIdStr = txt_studentId.getText();                      // Get student ID from the input field
            if (!isNumeric(studentIdStr)) {                                     // Check if the student ID is numeric
                JOptionPane.showMessageDialog(this, "Student ID must be numeric");
                lbl_studentError.setText("Invalid Student ID!");                // Set error message
                return;
            }

            int studentId = Integer.parseInt(studentIdStr);                     // Convert to integer

            try{
                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement("select * from student_details where student_id = ? ");
                pst.setInt(1, studentId);                                       // Set the student ID in the query
                ResultSet rs = pst.executeQuery();                               // Execute the query and get the result set

                if(rs.next()){
                    lbl_studentError.setText("");                               // Clear error message
                    lbl_studentId.setText(rs.getString("student_id"));          // Set the student ID label
                    lbl_studentName.setText(rs.getString("name"));              // Set the student name label
                    lbl_studentProgram.setText(rs.getString("program"));        // Set the student program label
                    lbl_studentYear.setText(rs.getString("year"));              // Set the student year label
                }else{
                    lbl_studentError.setText("Invalid Student ID!");            // Display error message for invalid student ID
                }           
            } catch(Exception e){
                e.printStackTrace();
            }    
        }
    
    
    // Method to insert issue book details into the database
        public boolean issueBook() {
            boolean isIssued = false;                                           // Flag to check if the book is issued successfully

            String bookIdStr = txt_bookId.getText();                            // Get book ID from the input field
            String studentIdStr = txt_studentId.getText();                      // Get student ID from the input field

            if (!isNumeric(bookIdStr) || !isNumeric(studentIdStr)) {            // Check if IDs are numeric
                JOptionPane.showMessageDialog(this, "Numeric characters only for Student ID and Book ID");
                return isIssued;
            }

            int bookId = Integer.parseInt(bookIdStr);                           // Convert to integer
            int studentId = Integer.parseInt(studentIdStr);                     // Convert to integer
            String bookName = lbl_bookName.getText();                           // Get the book name from the label
            String studentName = lbl_studentName.getText();                     // Get the student name from the label

            Date uIssueDate = date_issueDate.getDatoFecha();                    // Get the issue date from the date picker
            Date uDueDate = date_dueDate.getDatoFecha();                        // Get the due date from the date picker

            long issueTime = uIssueDate.getTime();                              // Get the issue date in milliseconds
            long dueTime = uDueDate.getTime();                                  // Get the issue date in milliseconds

            java.sql.Date sIssueDate = new java.sql.Date(issueTime);            // Convert the issue date to SQL date
            java.sql.Date sDueDate = new java.sql.Date(dueTime);                // Convert the due date to SQL date

            try {
                Connection con = DBConnection.getConnection();                  // Establish a connection to the database
                String sql = "insert into issue_book_details(book_id, book_name, student_id, student_name, issue_date, due_date, status) values (?,?,?,?,?,?,?)";

                PreparedStatement pst = con.prepareStatement(sql);              // Prepare the SQL query
                pst.setInt(1, bookId);                                          // Set the book ID in the query
                pst.setString(2, bookName);                                     // Set the book name in the query
                pst.setInt(3, studentId);                                       // Set the student ID in the query
                pst.setString(4, studentName);                                  // Set the student name in the query
                pst.setDate(5, sIssueDate);                                     // Set the issue date in the query
                pst.setDate(6, sDueDate);                                       // Set the due date in the query
                pst.setString(7, "pending");                                    // Set the status in the query

                int rowCount = pst.executeUpdate();
                if (rowCount > 0) {
                    isIssued = true;
                } else {
                    isIssued = false;
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
            return isIssued;
        }
    
    // Method to update the book counts in the database
        public void updateBookCount() {
            String bookIdStr = txt_bookId.getText();                                                    // Get book ID from the input field
            int bookId = Integer.parseInt(bookIdStr);                                                   // Convert to integer

            try {
                Connection con = DBConnection.getConnection();                                          // Establish a connection to the database
                String sql = "update book_details set quantity = quantity - 1 where book_id = ?";       // Prepare SQL update query
                PreparedStatement pst = con.prepareStatement(sql);                                      // Prepare the SQL query
                pst.setInt(1, bookId);                                                                  // Set the book ID in the query  

                int rowCount = pst.executeUpdate();                                                     // Execute the update query

                if (rowCount > 0) {
                    JOptionPane.showMessageDialog(this, "Book count has been Updated!");                // Display success message

                    int initialCount = Integer.parseInt(lbl_quantity.getText());                        // Get the initial quantity from the label and convert it to an integer
                    lbl_quantity.setText(Integer.toString(initialCount - 1));                           // Decrease the quantity by 1 and set it back to the label
                } else {
                    JOptionPane.showMessageDialog(this, "Can't update book count!");                    // Display error message
                }
            } catch (Exception e) { 
                e.printStackTrace();
            }
        }
    
    // Method to check whether a book is already allocated or not
        public boolean isAlreadyIssued() {
            boolean isAlreadyIssued = false;                                    // Flag to check if the book is already issued

            String bookIdStr = txt_bookId.getText();                            // Get book ID from the input field
            String studentIdStr = txt_studentId.getText();                      // Get student ID from the input field

            int bookId = Integer.parseInt(bookIdStr);                           // Convert to integer
            int studentId = Integer.parseInt(studentIdStr);                     // Convert to integer

            try {
                Connection con = DBConnection.getConnection();
                String sql = "select * from issue_book_details where book_id = ? and student_id = ? and status = ?";
                PreparedStatement pst = con.prepareStatement(sql);

                pst.setInt(1, bookId);          // Set the book ID in the query
                pst.setInt(2, studentId);       // Set the student ID in the query
                pst.setString(3, "pending");    // Set the status in the query

                ResultSet rs = pst.executeQuery();  // Execute the query and get the result set

                if (rs.next()) {                 // If the book is already issued
                    isAlreadyIssued = true;     // Set the already issued flag to true
                } else {
                    isAlreadyIssued = false;    // Set the already issued flag to false
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return isAlreadyIssued; // Return the already issued flag   
        }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        lbl_studentId = new javax.swing.JLabel();
        lbl_studentName = new javax.swing.JLabel();
        lbl_studentProgram = new javax.swing.JLabel();
        lbl_studentYear = new javax.swing.JLabel();
        lbl_studentError = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        button_Back = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lbl_quantity = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        lbl_bookId = new javax.swing.JLabel();
        lbl_bookName = new javax.swing.JLabel();
        lbl_bookAuthor = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        lbl_bookError = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(241, 228, 195));
        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 0, -1, 560));

        jPanel3.setBackground(new java.awt.Color(64, 103, 158));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel21.setBackground(new java.awt.Color(204, 0, 0));
        jLabel21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Raise.png"))); // NOI18N
        jPanel3.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 65, -1, -1));

        jLabel17.setBackground(new java.awt.Color(198, 61, 47));
        jLabel17.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("STUDENT DETAILS");
        jPanel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(72, 70, -1, -1));

        jLabel26.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("Student ID:");
        jPanel3.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, -1, -1));

        jLabel27.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("Student Name:");
        jPanel3.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, -1, -1));

        jLabel28.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("Program:");
        jPanel3.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, -1, -1));

        jLabel29.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setText("Year-Level:");
        jPanel3.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, -1, -1));

        lbl_studentId.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_studentId.setForeground(new java.awt.Color(0, 255, 102));
        jPanel3.add(lbl_studentId, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 155, 120, 30));

        lbl_studentName.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_studentName.setForeground(new java.awt.Color(0, 255, 102));
        jPanel3.add(lbl_studentName, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 225, 120, 30));

        lbl_studentProgram.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_studentProgram.setForeground(new java.awt.Color(0, 255, 102));
        jPanel3.add(lbl_studentProgram, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 305, 120, 30));

        lbl_studentYear.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_studentYear.setForeground(new java.awt.Color(0, 255, 102));
        jPanel3.add(lbl_studentYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 385, 120, 30));

        lbl_studentError.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_studentError.setForeground(new java.awt.Color(51, 255, 255));
        jPanel3.add(lbl_studentError, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 460, 220, 30));

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 0, 290, 560));

        jPanel4.setBackground(new java.awt.Color(241, 228, 195));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setBackground(new java.awt.Color(198, 61, 47));
        jLabel4.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(198, 61, 47));
        jLabel4.setText("ISSUE BOOKS");
        jPanel4.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(155, 60, -1, -1));

        jLabel19.setBackground(new java.awt.Color(204, 0, 0));
        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Is.png"))); // NOI18N
        jPanel4.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 56, -1, -1));

        jPanel5.setBackground(new java.awt.Color(251, 109, 72));
        jPanel4.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 90, 250, 10));

        jLabel16.setFont(new java.awt.Font("LT Binary Neue Round", 0, 12)); // NOI18N
        jLabel16.setText("Empowering Minds, Enriching Knowledge Together");
        jPanel4.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/PUP.png"))); // NOI18N
        jPanel4.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 50, -1));

        jLabel2.setFont(new java.awt.Font("Lucida Console", 1, 24)); // NOI18N
        jLabel2.setText("X");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 10, -1, -1));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Book.png"))); // NOI18N
        jPanel4.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, -1, -1));

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel3.setText("Book ID:");
        jPanel4.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, -1, -1));

        jLabel7.setBackground(new java.awt.Color(255, 255, 255));
        jLabel7.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel7.setText("Student ID:");
        jPanel4.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Id.png"))); // NOI18N
        jPanel4.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, -1, -1));

        jLabel9.setBackground(new java.awt.Color(255, 255, 255));
        jLabel9.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel9.setText("Issue Date:");
        jPanel4.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, -1, -1));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Issue.png"))); // NOI18N
        jPanel4.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(32, 350, -1, -1));

        jLabel10.setBackground(new java.awt.Color(255, 255, 255));
        jLabel10.setFont(new java.awt.Font("LT Binary Neue Round", 0, 16)); // NOI18N
        jLabel10.setText("Due Date:");
        jPanel4.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 410, -1, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Obj_Due.png"))); // NOI18N
        jPanel4.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(33, 433, -1, -1));

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 0, 400, 560));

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

        button_Back.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        button_Back.setForeground(new java.awt.Color(255, 255, 255));
        button_Back.setText("BACK");
        button_Back.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        button_Back.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                button_BackMouseClicked(evt);
            }
        });
        jPanel9.add(button_Back, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 13, -1, -1));

        jPanel6.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 40));

        jLabel20.setBackground(new java.awt.Color(204, 0, 0));
        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Mange.png"))); // NOI18N
        jPanel6.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(48, 65, -1, -1));

        jLabel15.setBackground(new java.awt.Color(198, 61, 47));
        jLabel15.setFont(new java.awt.Font("LT Binary Neue Round", 0, 22)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("BOOK DETAILS");
        jPanel6.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 70, -1, -1));

        jLabel1.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Quantity:");
        jPanel6.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, -1, -1));

        lbl_quantity.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_quantity.setForeground(new java.awt.Color(0, 255, 102));
        jPanel6.add(lbl_quantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 385, 150, 30));

        jLabel22.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Book Name:");
        jPanel6.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, -1, -1));

        jLabel23.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Author:");
        jPanel6.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, -1, -1));

        lbl_bookId.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_bookId.setForeground(new java.awt.Color(0, 255, 102));
        jPanel6.add(lbl_bookId, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 155, 150, 30));

        lbl_bookName.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_bookName.setForeground(new java.awt.Color(0, 255, 102));
        jPanel6.add(lbl_bookName, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 225, 150, 30));

        lbl_bookAuthor.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_bookAuthor.setForeground(new java.awt.Color(0, 255, 102));
        jPanel6.add(lbl_bookAuthor, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 305, 170, 30));

        jLabel30.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setText("Book ID:");
        jPanel6.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, -1, -1));

        lbl_bookError.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        lbl_bookError.setForeground(new java.awt.Color(51, 255, 255));
        jPanel6.add(lbl_bookError, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 460, 170, 30));

        jLabel18.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Mini_Logo.png"))); // NOI18N
        jPanel6.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 500, -1, -1));

        getContentPane().add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 290, 560));

        setSize(new java.awt.Dimension(988, 558));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void rSMaterialButtonCircle4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rSMaterialButtonCircle4ActionPerformed
        // Check if any field is empty
            if (txt_bookId.getText().equals("") || txt_studentId.getText().equals("") || date_issueDate.getDatoFecha() == null || date_dueDate.getDatoFecha() == null) {
                JOptionPane.showMessageDialog(this, "Fill the given fields first");
                return; // Return from the method
            }

            // New condition: Check if Book ID or Student ID is invalid
            if (lbl_bookError.getText().equals("Invalid Book ID!") || lbl_studentError.getText().equals("Invalid Student ID!")) {
                JOptionPane.showMessageDialog(this, "Invalid Book ID or Student ID!");
                return; // Return from the method
            }

            // Existing logic
            if (lbl_quantity.getText().equals("0")) {                                // If the book is not available
                JOptionPane.showMessageDialog(this, "Book is not available!");       // Display error message
            } else {
                if (isAlreadyIssued() == false) {                                    // If the book is not already issued
                    if (issueBook() == true) {                                       // If the book is issued successfully
                        JOptionPane.showMessageDialog(this, "Issued Successfully!"); // Display success message
                        updateBookCount();
                    } else {
                        JOptionPane.showMessageDialog(this, "Can't Issue the Book!"); // Display error message
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Student already has this Book!"); // Display error message
                }
            }
    }//GEN-LAST:event_rSMaterialButtonCircle4ActionPerformed

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        System.exit(0);                    // Exit the application
    }//GEN-LAST:event_jLabel2MouseClicked

    private void button_BackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_button_BackMouseClicked
        Home_Page home = new Home_Page();  // Create a new instance of the Home_Page class
        home.setVisible(true);             // Make the home page visible
        dispose();                         // Dispose of the current frame
    }//GEN-LAST:event_button_BackMouseClicked

    private void jPanel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9MouseClicked
        Home_Page home = new Home_Page();   // Create a new instance of the Home_Page class
        home.setVisible(true);              // Make the home page visible
        dispose();                          // Dispose of the current frame
    }//GEN-LAST:event_jPanel9MouseClicked

    private void txt_bookIdFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_bookIdFocusLost
        if(!txt_bookId.getText().equals("")){   // If the book ID field is not empty
            getBookDetails();                   // Fetch and display the book details
        }
    }//GEN-LAST:event_txt_bookIdFocusLost

    private void txt_studentIdFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_studentIdFocusLost
        if(!txt_studentId.getText().equals("")){     // If the student ID field is not empty
            getStudentDetails();                     // Fetch and display the student details
        }
    }//GEN-LAST:event_txt_studentIdFocusLost

    private void txt_bookIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_bookIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_bookIdActionPerformed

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
            java.util.logging.Logger.getLogger(Issue_Book.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Issue_Book.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Issue_Book.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Issue_Book.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Issue_Book().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel button_Back;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel lbl_bookAuthor;
    private javax.swing.JLabel lbl_bookError;
    private javax.swing.JLabel lbl_bookId;
    private javax.swing.JLabel lbl_bookName;
    private javax.swing.JLabel lbl_quantity;
    private javax.swing.JLabel lbl_studentError;
    private javax.swing.JLabel lbl_studentId;
    private javax.swing.JLabel lbl_studentName;
    private javax.swing.JLabel lbl_studentProgram;
    private javax.swing.JLabel lbl_studentYear;
    // End of variables declaration//GEN-END:variables
}
