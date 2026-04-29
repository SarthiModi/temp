package ui.swing;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import auth.AdminAuthService;
import auth.EmployeeAuthService;

public class LoginPanel extends JPanel {
    public LoginPanel(MainFrame frame) {
        setLayout(new GridBagLayout());
        setBackground(new Color(240, 245, 250));
        JPanel form = new JPanel(new GridBagLayout());
        form.setPreferredSize(new Dimension(420, 380));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10, 10, 10, 10);
        g.fill = GridBagConstraints.HORIZONTAL;
        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        JLabel title = new JLabel("Payroll Login", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        form.add(title, g);
        g.gridwidth = 1;
        JComboBox<String> role = new JComboBox<>(new String[]{"Admin","Employee"});
        JTextField user = new JTextField();
        JTextField companyIdField = new JTextField();
        JPasswordField pass = new JPasswordField();
        JButton login = createButton("Login", new Color(52, 152, 219));
        JButton create = createButton("Create Company", new Color(46, 204, 113));
        g.gridy++; g.gridx = 0;
        form.add(new JLabel("Role"), g);
        g.gridx = 1;
        form.add(role, g);
        g.gridy++; g.gridx = 0;
        form.add(new JLabel("Username / Email"), g);
        g.gridx = 1;
        form.add(user, g);
        g.gridy++; g.gridx = 0;
        form.add(new JLabel("Password"), g);
        g.gridx = 1;
        form.add(pass, g);
        g.gridy++; g.gridx = 0;
        form.add(new JLabel("Company ID"), g);
        g.gridx = 1;
        form.add(companyIdField, g);
        g.gridy++; g.gridx = 0;
        form.add(login, g);
        g.gridx = 1;
        form.add(create, g);
        add(form);
        // ================= LOGIN LOGIC =================
        login.addActionListener(e -> {
            String username = user.getText().trim();
            String password = new String(pass.getPassword()).trim();
            if(username.isEmpty() || password.isEmpty()){
                JOptionPane.showMessageDialog(this,"Username and Password required!");
                return;
            }
            if(role.getSelectedItem().equals("Admin")){
                if(companyIdField.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this,"Enter Company ID!");
                    return;
                }
                int companyId;
                try{
                    companyId = Integer.parseInt(companyIdField.getText().trim());
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(this,"Company ID must be a number!");
                    return;
                }
                int result = new AdminAuthService().login(companyId, username, password);
                if(result != -1){
                    frame.openAdmin(result);
                } else {
                    JOptionPane.showMessageDialog(this,"Invalid Admin Login");
                }
            } 
            else {
                boolean ok = new EmployeeAuthService().login(username, password);
                if(ok){
                    frame.openEmployee(username);
                } else {
                    JOptionPane.showMessageDialog(this,"Invalid Employee Login");
                }
            }
        });
        create.addActionListener(e -> frame.showPage("company"));
    }
    private JButton createButton(String text, Color color){
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        return btn;
    }
}