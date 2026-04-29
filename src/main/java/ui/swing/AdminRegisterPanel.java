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
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import repository.AdminRepository;
public class AdminRegisterPanel extends JPanel {
    public AdminRegisterPanel(MainFrame frame){
        setLayout(new GridBagLayout());
        setBackground(new Color(240, 245, 250));
        JPanel form = new JPanel(new GridBagLayout());
        form.setPreferredSize(new Dimension(400, 300));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200,200,200)),
                BorderFactory.createEmptyBorder(20,20,20,20)
        ));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10,10,10,10);
        g.fill = GridBagConstraints.HORIZONTAL;
        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        JLabel title = new JLabel("Admin Registration", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        form.add(title, g);
        g.gridwidth = 1;
        JTextField companyId = new JTextField();
        JTextField user = new JTextField();
        JPasswordField pass = new JPasswordField();
        g.gridy++; g.gridx = 0;
        JLabel cidLabel = new JLabel("Company ID");
        cidLabel.setFont(labelFont);
        form.add(cidLabel, g);
        g.gridx = 1;
        form.add(companyId, g);
        g.gridy++; g.gridx = 0;
        JLabel userLabel = new JLabel("Username");
        userLabel.setFont(labelFont);
        form.add(userLabel, g);
        g.gridx = 1;
        form.add(user, g);
        g.gridy++; g.gridx = 0;
        JLabel passLabel = new JLabel("Password");
        passLabel.setFont(labelFont);
        form.add(passLabel, g);
        g.gridx = 1;
        form.add(pass, g);
        JButton register = new JButton("Register");
        styleButton(register);
        g.gridy++; g.gridx = 0; g.gridwidth = 2;
        form.add(register, g);
        add(form);
        register.addActionListener(e -> {
            String cidText = companyId.getText().trim();
            String username = user.getText().trim();
            String password = new String(pass.getPassword()).trim();
            if(cidText.isEmpty() || username.isEmpty() || password.isEmpty()){
                JOptionPane.showMessageDialog(this,"All fields are required!");
                return;
            }
            int cid;
            try{
                cid = Integer.parseInt(cidText);
            }catch(Exception ex){
                JOptionPane.showMessageDialog(this,"Company ID must be numeric!");
                return;
            }
            new AdminRepository().registerAdmin(cid, username, password);
            JOptionPane.showMessageDialog(this,"Admin Registered Successfully!");
            frame.showPage("login");
        });
    }
    private void styleButton(JButton btn){
        btn.setFocusPainted(false);
        btn.setBackground(new Color(52, 152, 219));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
