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
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import repository.CompanyRepository;

public class CreateCompanyPanel extends JPanel {

    public CreateCompanyPanel(MainFrame frame){

        setLayout(new GridBagLayout());
        setBackground(new Color(240, 245, 250));

        JPanel form = new JPanel(new GridBagLayout());
        form.setPreferredSize(new Dimension(400, 250));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200,200,200)),
                BorderFactory.createEmptyBorder(20,20,20,20)
        ));

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(10,10,10,10);
        g.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 13);
        JLabel title = new JLabel("Create Company", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        form.add(title, g);
        g.gridwidth = 1;
        JTextField name = new JTextField();
        JComboBox<String> type = new JComboBox<>(new String[]{"private","government"});
        g.gridy++; g.gridx = 0;
        JLabel nameLabel = new JLabel("Company Name");
        nameLabel.setFont(labelFont);
        form.add(nameLabel, g);
        g.gridx = 1;
        form.add(name, g);
        g.gridy++; g.gridx = 0;
        JLabel typeLabel = new JLabel("Type");
        typeLabel.setFont(labelFont);
        form.add(typeLabel, g);
        g.gridx = 1;
        form.add(type, g);
        JButton create = new JButton("Create");
        styleButton(create);
        g.gridy++; g.gridx = 0; g.gridwidth = 2;
        form.add(create, g);
        add(form);
        create.addActionListener(e -> {
            String companyName = name.getText().trim();
            if(companyName.isEmpty()){
                JOptionPane.showMessageDialog(this,"Company name required!");
                return;
            }
            int id = new CompanyRepository()
                    .createCompany(companyName, type.getSelectedItem().toString());
            JOptionPane.showMessageDialog(this,"Company Created! ID: " + id);
            frame.showPage("register");
        });
    }
    private void styleButton(JButton btn){
        btn.setFocusPainted(false);
        btn.setBackground(new Color(46, 204, 113));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(BorderFactory.createEmptyBorder(10,15,10,15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}