package ui.swing;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import ui.swing.panels.AddDepartmentForm;
import ui.swing.panels.AssignGoalsPanel;
import ui.swing.panels.BonusPanel;
import ui.swing.panels.BudgetPanel;
import ui.swing.panels.DefaulterPanel;
import ui.swing.panels.DepartmentAnalyticsPanel;
import ui.swing.panels.DepartmentHistoryPanel;
import ui.swing.panels.DepartmentTablePanel;
import ui.swing.panels.EmployeeTablePanel;
import ui.swing.panels.IncrementPanel;
import ui.swing.panels.InvestmentPanel;
import ui.swing.panels.MonthEndPanel;
import ui.swing.panels.RegisterEmployeePanel;
import ui.swing.panels.SalaryComponentPanel;
import ui.swing.panels.SalaryHistoryPanel;
import ui.swing.panels.SearchEmployeePanel;

public class AdminDashboardUI extends JPanel {

    JPanel content;
    int companyId;

    public AdminDashboardUI(MainFrame frame, int companyId) {
        this.companyId = companyId;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(44, 62, 80));
        topBar.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        JLabel title = new JLabel("Admin Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        JButton logoutBtn = new JButton("Logout");
        styleTopButton(logoutBtn);
        logoutBtn.addActionListener(e -> logout());
        topBar.add(title, BorderLayout.WEST);
        topBar.add(logoutBtn, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(0,1,8,8));
        sidebar.setPreferredSize(new Dimension(220, getHeight()));
        sidebar.setBackground(new Color(52, 73, 94));
        sidebar.setBorder(BorderFactory.createEmptyBorder(15,10,15,10));
        content = new JPanel(new BorderLayout());
        content.setBackground(Color.WHITE);
        content.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        addMenuButton(sidebar,"Add Department", () -> load(new AddDepartmentForm(companyId)));
        addMenuButton(sidebar,"Register Employee", () -> load(new RegisterEmployeePanel(companyId)));
        addMenuButton(sidebar,"Goals Achieved", () -> load(new AssignGoalsPanel(companyId)));
        addMenuButton(sidebar,"Department Analytics", () -> load(new DepartmentAnalyticsPanel(companyId)));
        addMenuButton(sidebar,"Low Performer", () -> load(new DefaulterPanel(companyId)));
        addMenuButton(sidebar,"Increment", () -> load(new IncrementPanel(companyId)));
        addMenuButton(sidebar,"Bonus", () -> load(new BonusPanel(companyId)));
        addMenuButton(sidebar,"Search Employee", () -> load(new SearchEmployeePanel(companyId)));
        addMenuButton(sidebar,"View Employees", () -> load(new EmployeeTablePanel(companyId)));
        addMenuButton(sidebar,"Salary Components", () -> load(new SalaryComponentPanel(companyId)));
        addMenuButton(sidebar,"Departments", () -> load(new DepartmentTablePanel(companyId)));
        addMenuButton(sidebar,"Update Budget", () -> load(new BudgetPanel(companyId)));
        addMenuButton(sidebar,"Investment", () -> load(new InvestmentPanel(companyId)));
        addMenuButton(sidebar,"Month End", () -> load(new MonthEndPanel(companyId)));
        addMenuButton(sidebar,"Salary History", () -> load(new SalaryHistoryPanel(companyId)));
        addMenuButton(sidebar,"Dept History", () -> load(new DepartmentHistoryPanel(companyId)));

        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
    }
    private void logout(){
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );
        if(confirm == JOptionPane.YES_OPTION){
            SwingUtilities.getWindowAncestor(this).dispose();
            new MainFrame();
        }
    }
    private void addMenuButton(JPanel panel, String name, Runnable action){
        JButton btn = new JButton(name);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(52, 73, 94));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 10));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> action.run());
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
        content.add(panel, BorderLayout.CENTER);
        content.revalidate();
        content.repaint();
    }
}