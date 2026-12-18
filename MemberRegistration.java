import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MemberRegistration extends JPanel implements ActionListener {
    JLabel title, nameLabel, emailLabel;
    JLabel phoneLabel, deptLabel, typeLabel;
    JTextField txtName, txtEmail, txtPhone, txtDept, txtMembership;
    JButton register, reset;

    public MemberRegistration() {
        setLayout(null);
        setBackground(Color.WHITE);

        title = new JLabel("MEMBER REGISTRATION");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(270, 20, 250, 35);
        add(title);

        // Name
        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 132, 100, 30);
        add(nameLabel);
        txtName = new JTextField();
        txtName.setBounds(150, 135, 200, 30);
        add(txtName);

        // Email
        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 177, 100, 30);
        add(emailLabel);
        txtEmail = new JTextField();
        txtEmail.setBounds(150, 180, 200, 30);
        add(txtEmail);

        // Phone
        phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(50, 222, 100, 30);
        add(phoneLabel);
        txtPhone = new JTextField();
        txtPhone.setBounds(150, 225, 200, 30);
        add(txtPhone);

        // Membership
        typeLabel = new JLabel("Membership:");
        typeLabel.setBounds(50, 267, 100, 30);
        add(typeLabel);
        txtMembership = new JTextField();
        txtMembership.setBounds(150, 270, 200, 30);
        add(txtMembership);

        // Department
        deptLabel = new JLabel("Department:");
        deptLabel.setBounds(50, 312, 100, 30);
        add(deptLabel);
        txtDept = new JTextField();
        txtDept.setBounds(150, 315, 200, 30);
        add(txtDept);

        // Register Button
        register = new JButton("Register");
        register.setBounds(150, 400, 120, 35);
        register.setBackground(new Color(35, 100, 220));
        register.setForeground(Color.WHITE);
        register.addActionListener(this);
        add(register);

        // Reset Button
        reset = new JButton("Reset");
        reset.setBounds(300, 400, 120, 35);
        reset.setBackground(new Color(210, 40, 40));
        reset.setForeground(Color.WHITE);
        reset.addActionListener(this);
        add(reset);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == reset) {
            txtName.setText("");
            txtEmail.setText("");
            txtDept.setText("");
            txtMembership.setText("");
            txtPhone.setText("");
        } else if(e.getSource() == register) {
            JOptionPane.showMessageDialog(this, "Member Registered Successfully!");
        }
    }
}