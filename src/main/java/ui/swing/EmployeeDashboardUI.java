package ui.swing;

import config.DBConnection;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.Employee;
import repository.EmployeeRepository;
import service.PayrollService;
import utils.PayslipPDFGenerator;

public class EmployeeDashboardUI extends JPanel {
    JPanel content;
    public EmployeeDashboardUI(MainFrame frame, String email){
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(44, 62, 80));
        topBar.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        JLabel title = new JLabel("Employee Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        JButton logout = new JButton("Logout");
        styleTopButton(logout);
        logout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,"Logout?","Confirm",JOptionPane.YES_NO_OPTION);

            if(confirm == JOptionPane.YES_OPTION){
                SwingUtilities.getWindowAncestor(this).dispose();
                new MainFrame();
            }
        });
        topBar.add(title, BorderLayout.WEST);
        topBar.add(logout, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);
        JPanel sidebar = new JPanel(new GridLayout(0,1,10,10));
        sidebar.setPreferredSize(new Dimension(220, getHeight()));
        sidebar.setBackground(new Color(52, 73, 94));
        sidebar.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        content = new JPanel(new BorderLayout());
        content.setBackground(Color.WHITE);
        content.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        addMenuButton(sidebar,"View Payslip", () -> load(getPayslipPanel(email)));
        addMenuButton(sidebar,"Download Payslip PDF", () -> {
            Employee emp = new EmployeeRepository().findByEmail(email);
            PayslipPDFGenerator.generate(emp);
            JOptionPane.showMessageDialog(this,"PDF Generated!");
        });
        addMenuButton(sidebar,"View Investments", () -> load(getInvestmentPanel(email)));
        addMenuButton(sidebar,"View Goals", () -> load(getGoalsPanel(email)));
        addMenuButton(sidebar,"View Leaves", () -> load(getLeavesPanel(email)));
        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        content.add(new JLabel("Welcome Employee", SwingConstants.CENTER));
    }
    private void addMenuButton(JPanel panel, String name, Runnable action){
        JButton btn = new JButton(name);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(52, 73, 94));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(10,15,10,10));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> action.run());
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(52, 73, 94));
            }
        });
        panel.add(btn);
    }
    private void styleTopButton(JButton btn){
        btn.setFocusPainted(false);
        btn.setBackground(new Color(231, 76, 60));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    private void load(JPanel panel){
        content.removeAll();
        content.add(new JScrollPane(panel), BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }
    private JPanel getPayslipPanel(String email){
        JPanel panel = new JPanel(new GridLayout(0,2,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        Employee emp = new EmployeeRepository().findByEmail(email);
        PayrollService ps = new PayrollService();
        double net = ps.calculateSalary(emp);
        addRow(panel,"Name", emp.getName());
        addRow(panel,"Base Salary", emp.getSalary());
        addRow(panel,"HRA", emp.getHraPercent()+"%");
        addRow(panel,"DA", emp.getDaPercent()+"%");
        addRow(panel,"TA", emp.getTaPercent()+"%");
        addRow(panel,"Bonus", emp.getBonus());
        addRow(panel,"Increment", emp.getIncrementPercent()+"%");
        addRow(panel,"Goals", emp.getGoals());
        addRow(panel,"Leaves", emp.getLeaves());
        addRow(panel,"Net Salary", net);
        return panel;
    }
    private void addRow(JPanel panel, String key, Object value){
        JLabel k = new JLabel(key + ":");
        k.setFont(new Font("Segoe UI", Font.BOLD, 13));
        JLabel v = new JLabel(String.valueOf(value));
        v.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(k);
        panel.add(v);
    }
    private JPanel getInvestmentPanel(String email){
        JPanel panel = new JPanel(new BorderLayout());
        String[] cols = {"Stock Name","Amount"};
        DefaultTableModel model = new DefaultTableModel(cols,0);
        JTable table = new JTable(model);
        Employee emp = new EmployeeRepository().findByEmail(email);
        try{
            Connection con = DBConnection.getConnection();
            String sql = "SELECT stock_name, amount FROM investment WHERE emp_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, emp.getId());
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                model.addRow(new Object[]{
                        rs.getString("stock_name"),
                        rs.getDouble("amount")
                });
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }
    private JPanel getGoalsPanel(String email){
        JPanel panel = new JPanel();
        panel.add(new JLabel("Goals: " +
                new EmployeeRepository().findByEmail(email).getGoals()));
        return panel;
    }
    private JPanel getLeavesPanel(String email){
        JPanel panel = new JPanel();
        panel.add(new JLabel("Leaves: " +
                new EmployeeRepository().findByEmail(email).getLeaves()));
        return panel;
    }
}