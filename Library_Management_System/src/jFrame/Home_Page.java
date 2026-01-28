package jFrame;

import java.awt.BorderLayout;                       // Importing BorderLayout for layout management
import java.awt.Color;                              // Importing Color for color manipulation
import java.sql.Date;                       // Importing Date class for handling SQL date
import java.sql.Connection;                         // Importing Connection class for database connection
import java.sql.DriverManager;                      // Importing DriverManager class for managing database drivers
import java.sql.ResultSet;                          // Importing ResultSet class for handling SQL query results
import java.sql.PreparedStatement;              // Importing the PreparedStatement class for SQL statements
import java.sql.Statement;                          // Importing Statement class for executing SQL queries
import javax.swing.table.DefaultTableModel;         // Importing DefaultTableModel for table model management
import org.jfree.chart.ChartFactory;                // Importing ChartFactory for creating charts
import org.jfree.chart.ChartPanel;                  // Importing ChartPanel for displaying charts
import org.jfree.chart.JFreeChart;                  // Importing JFreeChart for chart objects
import org.jfree.chart.plot.PiePlot;                // Importing PiePlot for pie chart plots
import org.jfree.data.general.DefaultPieDataset;    // Importing DefaultPieDataset for dataset management
import org.jfree.chart.title.TextTitle;             // Importing TextTitle for chart title management
import java.awt.Font;                               // Importing Font for font manipulation

// Class declaration extending JFrame
public class Home_Page extends javax.swing.JFrame {

    Color mouseEnterColor = new Color(198,61,47);   // Color when mouse enters
    Color mouseExitColor = new Color(51,51,51);     // Color when mouse exits
    Color mouseEnterColor2 = new Color(204,0, 0);   // Another color when mouse enters
    
    DefaultTableModel model;                        // Table model for storing table data
    
    // Constructor
    public Home_Page() {
        initComponents();               // Initialize components
        showPieChart();                 // Display pie chart
        setStudentDetailsToTable();     // Populate student details table
        setBookDetailsToTable();        // Populate book details table
        setDataToCards();               // Set data to dashboard cards
        
    }
    
    // Method to set student details to table
        public void setStudentDetailsToTable(){

            try {
                // Load MySQL driver
                Class.forName("com.mysql.jdbc.Driver");
                 // Establish connection
                Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", "");
                // Create statement
                Statement st = con.createStatement();
                // Execute query
                ResultSet rs = st.executeQuery("select * from student_details");

                // Iterate through result set
                while (rs.next()){
                    int StudentId = rs.getInt("student_Id");        // Get student ID
                    String StudentName = rs.getString("name");      // Get student name
                    String Program = rs.getString("program");       // Get program
                    String YearLevel = rs.getString("year");        // Get year level

                    Object[] obj = {StudentId, StudentName, Program, YearLevel};        // Create row object
                    model = (DefaultTableModel) tbl_studentDetails.getModel();          // Get table model
                    model.addRow(obj);                                                  // Add row to model
                }

            }catch (Exception e){
                e.printStackTrace();           
        }
    }
    
    // Method to set book details to table
    public void setBookDetailsToTable(){ 
        try {
            // Load MySQL driver
            Class.forName("com.mysql.jdbc.Driver");
            // Establish connection
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/library_management_system", "root", ""); 
            // Create statement
            Statement st = con.createStatement(); 
            // Execute query
            ResultSet rs = st.executeQuery("select * from book_details"); 
            
            while (rs.next()){                                                  // Iterate through result set
                String bookId = rs.getString("book_id");                        // Get book ID
                String bookName = rs.getString("book_name");                    // Get book name
                String author = rs.getString("author");                         // Get author
                int quantity = rs.getInt("quantity");                           // Get quantity
                
                Object[] obj = {bookId, bookName, author, quantity};            // Create row object
                model = (DefaultTableModel) tbl_bookDetails.getModel();         // Get table model
                model.addRow(obj);                                              // Add row to model
            }
        }catch (Exception e){
            e.printStackTrace(); 
        }
    }
     
    public void setDataToCards() {
       Connection con = null; // Declare the Connection variable
       Statement st = null; // Declare the Statement variable
       ResultSet rs = null; // Declare the ResultSet variable

       long l = System.currentTimeMillis(); // Get current time in milliseconds
       Date todaysDate = new Date(l); // Convert milliseconds to Date object

       try {
           con = DBConnection.getConnection(); // Initialize the Connection object
           st = con.createStatement(); // Initialize the Statement object

           // Query for total number of books
           rs = st.executeQuery("select * from book_details");
           rs.last(); // Move to last row
           lbl_noBooks.setText(Integer.toString(rs.getRow())); // Set number of books

           // Query for total number of students
           rs = st.executeQuery("select * from student_details");
           rs.last(); // Move to last row
           lbl_noStudents.setText(Integer.toString(rs.getRow())); // Set number of students

           // Query for total number of issued books
           rs = st.executeQuery("select * from issue_book_details");
           rs.last(); // Move to last row
           lbl_issuedBooks.setText(Integer.toString(rs.getRow())); // Set number of issued books

           // Query for total number of overdue books
           String query = "select * from issue_book_details where due_date < ? and status = ?";
           PreparedStatement pst = con.prepareStatement(query);
           pst.setDate(1, todaysDate);
           pst.setString(2, "pending");
           rs = pst.executeQuery();
           rs.last(); // Move to last row
           lbl_overDue.setText(Integer.toString(rs.getRow())); // Set number of defaulters

       } catch (Exception e) {
           e.printStackTrace();
       } finally {
           try {
               if (rs != null) rs.close(); // Close ResultSet
               if (st != null) st.close(); // Close Statement
               if (con != null) con.close(); // Close Connection
           } catch (Exception e) {
               e.printStackTrace();
           }
       }
   }

// Method to show pie chart   
    public void showPieChart(){ 
        DefaultPieDataset barDataset = new DefaultPieDataset();         // Create dataset

            try {
                Connection con = DBConnection.getConnection();          // Get database connection
                String sql = "select book_name ,count(*) as issue_count from issue_book_details group by book_id"; // SQL query
                Statement st  = con.createStatement();                  // Create statement
                ResultSet rs = st.executeQuery(sql);                    // Execute query

                while(rs.next()){                                       // Iterate through result set
                    barDataset.setValue(rs.getString("book_name"), Double.valueOf(rs.getDouble("issue_count"))); // Add data to dataset
                }
            } catch(Exception e) {
                e.printStackTrace();
            } 

                JFreeChart piechart = ChartFactory.createPieChart("BOOK ISSUED CHART", barDataset, true, true, false); // Create chart
                PiePlot piePlot = (PiePlot) piechart.getPlot();                 // Get plot from chart
                piePlot.setBackgroundPaint(new Color(241, 228, 195));           // Set plot background color

                piechart.setBackgroundPaint(new Color(241, 228, 195));          // Set chart background color
                piePlot.setOutlinePaint(null);                                  // Remove plot outline

                TextTitle chartTitle = piechart.getTitle();                     // Get chart title
                chartTitle.setFont(new Font("Lt Binary Neue", Font.BOLD, 16));  // Set font for chart title

                ChartPanel barChartPanel = new ChartPanel(piechart);            // Create chart panel to display chart
                panelPieChart.removeAll();                                      // Remove all existing components from panel
                panelPieChart.add(barChartPanel, BorderLayout.CENTER);          // Add chart panel to panel
                panelPieChart.validate();                                       // Validate the panel to display the chart
        }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        lbl_noBooks = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        lbl_noStudents = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        lbl_issuedBooks = new javax.swing.JLabel();
        jPanel20 = new javax.swing.JPanel();
        lbl_overDue = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        panelPieChart = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(198, 61, 47));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 255, 102));
        jLabel3.setText("Welcome Back, Admin!");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(965, 23, -1, -1));

        jLabel4.setFont(new java.awt.Font("LT Binary Neue Round", 0, 25)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Library Management System");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 20, -1, -1));

        jLabel2.setFont(new java.awt.Font("Lucida Console", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("X");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(1250, 8, -1, 20));

        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Username.png"))); // NOI18N
        jPanel1.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 5, -1, -1));

        jLabel30.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Mini_Logo.png"))); // NOI18N
        jLabel30.setText("jLabel1");
        jPanel1.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 5, 50, 50));

        jLabel31.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/PUP.png"))); // NOI18N
        jLabel31.setText("jLabel1");
        jPanel1.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(1190, 5, 50, 50));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1280, 60));

        jPanel2.setBackground(new java.awt.Color(51, 51, 51));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(51, 51, 51));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText(" Manage Students");
        jLabel6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel6MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel6MouseExited(evt);
            }
        });
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 13, -1, 20));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Student.png"))); // NOI18N
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 2, -1, -1));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 290, 40));

        jPanel4.setBackground(new java.awt.Color(198, 61, 47));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel7.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("DASHBOARD");
        jPanel4.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 13, -1, 20));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Dashboard.png"))); // NOI18N
        jPanel4.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, -1));

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 290, 40));

        jLabel9.setFont(new java.awt.Font("LT Binary Neue Round", 0, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Features");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 120, -1, -1));

        jPanel5.setBackground(new java.awt.Color(51, 51, 51));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("HOME PAGE");
        jPanel5.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 13, -1, 20));

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_HomePage.png"))); // NOI18N
        jPanel5.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, -1));

        jPanel2.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 290, 40));

        jPanel6.setBackground(new java.awt.Color(51, 51, 51));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText(" Issue Book");
        jLabel12.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel12.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel12MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel12MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel12MouseExited(evt);
            }
        });
        jPanel6.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 13, -1, 20));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Issue.png"))); // NOI18N
        jPanel6.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(28, 1, -1, -1));

        jPanel2.add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 250, 290, 40));

        jPanel7.setBackground(new java.awt.Color(51, 51, 51));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel14.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText(" Return Book");
        jLabel14.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel14MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel14MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel14MouseExited(evt);
            }
        });
        jPanel7.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 13, -1, 20));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Return.png"))); // NOI18N
        jPanel7.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(29, -12, -1, 60));

        jPanel2.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 300, 290, 40));

        jPanel9.setBackground(new java.awt.Color(51, 51, 51));
        jPanel9.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jPanel9MouseClicked(evt);
            }
        });
        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel18.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(255, 255, 255));
        jLabel18.setText(" Manage Books");
        jLabel18.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel18.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel18MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel18MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel18MouseExited(evt);
            }
        });
        jPanel9.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 13, -1, 20));

        jLabel19.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Books.png"))); // NOI18N
        jPanel9.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 5, -1, -1));

        jPanel2.add(jPanel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 150, 290, 40));

        jPanel10.setBackground(new java.awt.Color(51, 51, 51));
        jPanel10.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel20.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText(" View Records");
        jLabel20.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel20.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel20MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel20MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel20MouseExited(evt);
            }
        });
        jPanel10.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 13, -1, 20));

        jLabel21.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Records.png"))); // NOI18N
        jPanel10.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(33, 4, -1, -1));

        jPanel2.add(jPanel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 350, 290, 40));

        jPanel11.setBackground(new java.awt.Color(51, 51, 51));
        jPanel11.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel22.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText(" View Issued Books");
        jLabel22.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel22.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel22MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel22MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel22MouseExited(evt);
            }
        });
        jPanel11.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 13, -1, 20));

        jLabel23.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_Issued.png"))); // NOI18N
        jPanel11.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(32, 3, -1, -1));

        jPanel2.add(jPanel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 400, 290, 40));

        jPanel12.setBackground(new java.awt.Color(51, 51, 51));
        jPanel12.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel24.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Overdue Lists");
        jLabel24.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel24.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel24MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel24MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel24MouseExited(evt);
            }
        });
        jPanel12.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 10, -1, 20));

        jLabel25.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_List.png"))); // NOI18N
        jPanel12.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(33, 3, -1, -1));

        jPanel2.add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 450, 290, 40));

        jPanel13.setBackground(new java.awt.Color(51, 51, 51));
        jPanel13.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel26.setFont(new java.awt.Font("LT Binary Neue Round", 0, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText(" Log-Out");
        jLabel26.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel26.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel26MouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jLabel26MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jLabel26MouseExited(evt);
            }
        });
        jPanel13.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 13, -1, 20));

        jLabel27.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Main_LogOut.png"))); // NOI18N
        jPanel13.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(34, 4, -1, -1));

        jPanel2.add(jPanel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 520, 290, 40));

        jPanel8.setBackground(new java.awt.Color(198, 61, 47));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel16.setFont(new java.awt.Font("LT Binary Neue Round", 0, 10)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("BSIT 2-1 Vidal, Joshua");
        jPanel8.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(45, 13, -1, 20));

        jLabel17.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Programmer.png"))); // NOI18N
        jPanel8.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 5, -1, -1));

        jLabel28.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Social_Git.png"))); // NOI18N
        jPanel8.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 10, -1, -1));

        jPanel2.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 580, 290, 40));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 290, 620));

        jPanel14.setBackground(new java.awt.Color(241, 228, 195));
        jPanel14.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel15.setBorder(javax.swing.BorderFactory.createMatteBorder(15, 0, 1, 1, new java.awt.Color(251, 109, 72)));
        jPanel15.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_noBooks.setFont(new java.awt.Font("Segoe UI Black", 1, 50)); // NOI18N
        lbl_noBooks.setForeground(new java.awt.Color(102, 102, 102));
        lbl_noBooks.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_NoBooks.png"))); // NOI18N
        lbl_noBooks.setText(" ");
        jPanel15.add(lbl_noBooks, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 160, -1));

        jPanel14.add(jPanel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 230, 120));

        jLabel32.setFont(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        jLabel32.setText("BOOK DETAILS");
        jPanel14.add(jLabel32, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 390, -1, -1));

        jPanel18.setBorder(javax.swing.BorderFactory.createMatteBorder(15, 0, 1, 1, new java.awt.Color(255, 64, 125)));
        jPanel18.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_noStudents.setFont(new java.awt.Font("Segoe UI Black", 1, 50)); // NOI18N
        lbl_noStudents.setForeground(new java.awt.Color(102, 102, 102));
        lbl_noStudents.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_User.png"))); // NOI18N
        jPanel18.add(lbl_noStudents, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 150, -1));

        jPanel14.add(jPanel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 30, 230, 120));

        jLabel38.setFont(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        jLabel38.setText("NUMBER OF STUDENTS");
        jPanel14.add(jLabel38, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 10, -1, -1));

        jLabel39.setFont(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        jLabel39.setText("ISSUED BOOKS");
        jPanel14.add(jLabel39, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 10, -1, -1));

        jPanel19.setBorder(javax.swing.BorderFactory.createMatteBorder(15, 0, 1, 1, new java.awt.Color(51, 115, 87)));
        jPanel19.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_issuedBooks.setFont(new java.awt.Font("Segoe UI Black", 1, 50)); // NOI18N
        lbl_issuedBooks.setForeground(new java.awt.Color(102, 102, 102));
        lbl_issuedBooks.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_Issued.png"))); // NOI18N
        jPanel19.add(lbl_issuedBooks, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 170, -1));

        jPanel14.add(jPanel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 30, 230, 120));

        jPanel20.setBorder(javax.swing.BorderFactory.createMatteBorder(15, 0, 1, 1, new java.awt.Color(64, 103, 158)));
        jPanel20.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_overDue.setFont(new java.awt.Font("Segoe UI Black", 1, 50)); // NOI18N
        lbl_overDue.setForeground(new java.awt.Color(102, 102, 102));
        lbl_overDue.setIcon(new javax.swing.ImageIcon(getClass().getResource("/My_Images/Icons_Images/Sub_Lists.png"))); // NOI18N
        jPanel20.add(lbl_overDue, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 160, -1));

        jPanel14.add(jPanel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 30, 230, 120));

        jLabel42.setFont(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        jLabel42.setText("OVERDUE BOOKS");
        jPanel14.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 10, -1, -1));

        jLabel33.setFont(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        jLabel33.setText("NUMBER OF BOOKS");
        jPanel14.add(jLabel33, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, -1, -1));

        jLabel34.setFont(new java.awt.Font("LT Binary Neue Round", 1, 14)); // NOI18N
        jLabel34.setText("STUDENT DETAILS");
        jPanel14.add(jLabel34, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, -1, -1));

        panelPieChart.setBackground(new java.awt.Color(241, 228, 195));
        panelPieChart.setLayout(new java.awt.BorderLayout());
        jPanel14.add(panelPieChart, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 190, 480, 420));

        getContentPane().add(jPanel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 60, 990, 620));

        setSize(new java.awt.Dimension(1279, 678));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        System.exit(0);       
    }//GEN-LAST:event_jLabel2MouseClicked

    private void jPanel9MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel9MouseClicked
       Manage_Books books = new Manage_Books();
       books.setVisible(true);
       dispose(); // Close current window
    }//GEN-LAST:event_jPanel9MouseClicked

    private void jLabel18MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel18MouseEntered
        jPanel9.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel18MouseEntered

    private void jLabel18MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel18MouseExited
       jPanel9.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel18MouseExited

    private void jLabel6MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseEntered
       jPanel3.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel6MouseEntered

    private void jLabel6MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseExited
        jPanel3.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel6MouseExited

    private void jLabel12MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseEntered
        jPanel6.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel12MouseEntered

    private void jLabel12MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseExited
       jPanel6.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel12MouseExited

    private void jLabel14MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel14MouseEntered
        jPanel7.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel14MouseEntered

    private void jLabel14MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel14MouseExited
        jPanel7.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel14MouseExited

    private void jLabel20MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel20MouseEntered
        jPanel10.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel20MouseEntered

    private void jLabel20MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel20MouseExited
        jPanel10.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel20MouseExited

    private void jLabel22MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel22MouseEntered
        jPanel11.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel22MouseEntered

    private void jLabel22MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel22MouseExited
        jPanel11.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel22MouseExited

    private void jLabel24MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel24MouseEntered
        jPanel12.setBackground(mouseEnterColor);
    }//GEN-LAST:event_jLabel24MouseEntered

    private void jLabel24MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel24MouseExited
        jPanel12.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel24MouseExited

    private void jLabel26MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel26MouseEntered
        jPanel13.setBackground(mouseEnterColor2);
    }//GEN-LAST:event_jLabel26MouseEntered

    private void jLabel26MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel26MouseExited
         jPanel13.setBackground(mouseExitColor);
    }//GEN-LAST:event_jLabel26MouseExited

    private void jLabel18MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel18MouseClicked
        Manage_Books home = new Manage_Books();
                    home.setVisible(true);
                    this.dispose();
    }//GEN-LAST:event_jLabel18MouseClicked

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
         Manage_Students home = new Manage_Students();
                    home.setVisible(true);
                    this.dispose();
    }//GEN-LAST:event_jLabel6MouseClicked

    private void jLabel12MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel12MouseClicked
        Issue_Book home = new Issue_Book();
                    home.setVisible(true);
                    this.dispose();
    }//GEN-LAST:event_jLabel12MouseClicked

    private void jLabel14MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel14MouseClicked
        Return_Book home = new Return_Book();
                    home.setVisible(true);
                    this.dispose();
    }//GEN-LAST:event_jLabel14MouseClicked

    private void jLabel20MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel20MouseClicked
        View_Records home = new View_Records();
                    home.setVisible(true);
                    this.dispose();
    }//GEN-LAST:event_jLabel20MouseClicked

    private void jLabel22MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel22MouseClicked
        Issued_Details home = new Issued_Details();
                    home.setVisible(true);
                    this.dispose();
    }//GEN-LAST:event_jLabel22MouseClicked

    private void jLabel24MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel24MouseClicked
        OverDue_List home = new OverDue_List();
                    home.setVisible(true);
                    this.dispose();
    }//GEN-LAST:event_jLabel24MouseClicked

    private void jLabel26MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel26MouseClicked
        LogIn_Page home = new LogIn_Page();
                    home.setVisible(true);
                    this.dispose();
    }//GEN-LAST:event_jLabel26MouseClicked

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
            java.util.logging.Logger.getLogger(Home_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Home_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Home_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Home_Page.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new Home_Page().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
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
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel lbl_issuedBooks;
    private javax.swing.JLabel lbl_noBooks;
    private javax.swing.JLabel lbl_noStudents;
    private javax.swing.JLabel lbl_overDue;
    private javax.swing.JPanel panelPieChart;
    // End of variables declaration//GEN-END:variables
}
