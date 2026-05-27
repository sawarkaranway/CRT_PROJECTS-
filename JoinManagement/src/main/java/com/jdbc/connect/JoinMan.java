package com.jdbc.connect;

// GUI
import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

// EVENT
import java.awt.event.*;

// JDBC
import java.sql.*;

public class JoinMan extends JFrame
implements ActionListener {

    // TEXTFIEuuuyuyuyuyuyyuyuyuyuyuyuyuyununsklihrj grihgjb ng rhgrghooejhg hruhgrrururuLDS
    JTextField tfEmpId,
               tfEmpName,
               tfMgrId,
               tfDeptId;

    // BUTTONS
    JButton btnInsert,
            btnSelfJoin,
            btnCrossJoin,
            btnCompositeJoin,
            btnMultiJoin;

    // TABLE
    JTable table;

    DefaultTableModel model;

    // JDBC
    Connection con;

    // CONSTRUCTOR
    JoinMan() {

        setTitle("Join Management");

        setSize(1000,600);

        setLayout(new BorderLayout());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ================= TOP PANEL =================

        JPanel topPanel = new JPanel();

        tfEmpId = new JTextField(5);
        tfEmpName = new JTextField(10);
        tfMgrId = new JTextField(5);
        tfDeptId = new JTextField(5);

        topPanel.add(new JLabel("EmpId"));
        topPanel.add(tfEmpId);

        topPanel.add(new JLabel("EmpName"));
        topPanel.add(tfEmpName);

        topPanel.add(new JLabel("MgrId"));
        topPanel.add(tfMgrId);

        topPanel.add(new JLabel("DeptId"));
        topPanel.add(tfDeptId);

        btnInsert = new JButton("INSERT");

        topPanel.add(btnInsert);

        add(topPanel, BorderLayout.NORTH);

        // ================= BUTTON PANEL =================

        JPanel btnPanel = new JPanel();

        btnSelfJoin =
                new JButton("Self Join");

        btnCrossJoin =
                new JButton("Cross Join");

        btnCompositeJoin =
                new JButton("Composite Join");

        btnMultiJoin =
                new JButton("Multi Table Join");

        btnPanel.add(btnSelfJoin);
        btnPanel.add(btnCrossJoin);
        btnPanel.add(btnCompositeJoin);
        btnPanel.add(btnMultiJoin);

        add(btnPanel, BorderLayout.SOUTH);

        // ================= TABLE =================

        model = new DefaultTableModel();

        table = new JTable(model);

        JScrollPane sp =
                new JScrollPane(table);

        add(sp, BorderLayout.CENTER);

        // ================= EVENTS =================

        btnInsert.addActionListener(this);

        btnSelfJoin.addActionListener(this);

        btnCrossJoin.addActionListener(this);

        btnCompositeJoin.addActionListener(this);

        btnMultiJoin.addActionListener(this);

        // ================= DB =================

        connectDB();

        setVisible(true);
    }

    // ================= DATABASE =================

    void connectDB() {

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver"
            );

            con = DriverManager.getConnection(

                    "jdbc:mysql://localhost:3306/factory",

                    "root",

                    "root"
            );

            System.out.println(
                    "Connected Successfully"
            );
        }

        catch(Exception e) {

            e.printStackTrace();
        }
    }

    // ================= LOAD TABLE =================

    void loadData(String query) {

        try {

            model.setRowCount(0);

            model.setColumnCount(0);

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(query);

            ResultSetMetaData md =
                    rs.getMetaData();

            int cols =
                    md.getColumnCount();

            for(int i=1;i<=cols;i++) {

                model.addColumn(
                        md.getColumnName(i)
                );
            }

            while(rs.next()) {

                Object row[] =
                        new Object[cols];

                for(int i=1;i<=cols;i++) {

                    row[i-1] =
                            rs.getObject(i);
                }

                model.addRow(row);
            }
        }

        catch(Exception e) {

            e.printStackTrace();
        }
    }

    // ================= ACTION =================

    public void actionPerformed(ActionEvent e) {

        // INSERT

        if(e.getSource()==btnInsert) {

            try {

                int deptId =
                        Integer.parseInt(
                                tfDeptId.getText());

                int empId =
                        Integer.parseInt(
                                tfEmpId.getText());

                String empName =
                        tfEmpName.getText();

                int mgrId =
                        Integer.parseInt(
                                tfMgrId.getText());

                String query =
                        "insert into Employee values(?,?,?,?)";

                PreparedStatement ps =
                        con.prepareStatement(query);

                ps.setInt(1, deptId);

                ps.setInt(2, empId);

                ps.setString(3, empName);

                ps.setInt(4, mgrId);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                        this,
                        "Inserted Successfully"
                );
            }

            catch(Exception ex) {

                ex.printStackTrace();
            }
        }

        // SELF JOIN

        if(e.getSource()==btnSelfJoin) {

            String query =

                    "SELECT e1.emp_name Employee, " +
                    "e2.emp_name Manager " +

                    "FROM Employee e1 " +

                    "JOIN Employee e2 " +

                    "ON e1.manager_id = e2.emp_id";

            loadData(query);
        }

        // CROSS JOIN

        if(e.getSource()==btnCrossJoin) {

            String query =

                    "SELECT d.dept_name, " +
                    "p.project_name " +

                    "FROM Department d " +

                    "CROSS JOIN Project p";

            loadData(query);
        }

        // COMPOSITE JOIN

        if(e.getSource()==btnCompositeJoin) {

            String query =

                    "SELECT e.emp_name, " +
                    "d.dept_name " +

                    "FROM Employee e " +

                    "JOIN Department d " +

                    "ON e.dept_id = d.dept_id";

            loadData(query);
        }

        // MULTI TABLE JOIN

        if(e.getSource()==btnMultiJoin) {

            String query =

                    "SELECT e.emp_name, " +
                    "d.dept_name, " +
                    "p.project_name " +

                    "FROM Employee e " +

                    "JOIN Department d " +

                    "ON e.dept_id = d.dept_id " +

                    "JOIN Project p " +

                    "ON d.dept_id = p.dept_id";

            loadData(query);
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        new JoinMan();
    }
}