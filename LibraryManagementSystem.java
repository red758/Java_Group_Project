import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class LibraryManagementSystem extends JFrame implements ActionListener {
    JLabel l1, l2, l3, l4;
    JTextField t1;
    JPasswordField t2;
    JButton b1, b2;
    JPanel p1, p2, p3;

    public LibraryManagementSystem() {
        setTitle("Login Form");
        setSize(700, 400);
        setLocationRelativeTo(null);

        Container c = getContentPane();
        c.setLayout(new FlowLayout());

        p3 = new JPanel();
        p3.setLayout(new GridLayout(1, 2));
        p3.setPreferredSize(new Dimension(600, 250));

        p1 = new JPanel();
        p1.setLayout(new GridLayout(2, 1));

        l1 = new JLabel("LIBRARY MANAGEMENT SYSTEM");
        l2 = new JLabel("Read | Learn | Grow");

        p1.add(l1);
        p1.add(l2);

        p2 = new JPanel();
        p2.setLayout(new GridLayout(3, 2));

        l3 = new JLabel("Username:");
        l4 = new JLabel("Password:");

        t1 = new JTextField();
        t2 = new JPasswordField();

        b1 = new JButton("Login");
        b2 = new JButton("Clear");

        p2.add(l3);
        p2.add(t1);
        p2.add(l4);
        p2.add(t2);
        p2.add(b1);
        p2.add(b2);

        p3.add(p1);
        p3.add(p2);

        c.add(p3);

        b1.addActionListener(this);
        b2.addActionListener(this);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == b1) {
            String username = t1.getText();
            String password = new String(t2.getPassword());

            // You can use your original credentials
            if(username.equals("admin") && password.equals("1234") || username.equals("librarian")) {
                JOptionPane.showMessageDialog(this, "Login Successful");
                dispose(); // Close login window
                new MainApp(); // Open Main Application Dashboard
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            }
        }

        if(ae.getSource() == b2) {
            t1.setText("");
            t2.setText("");
        }
    }

    public static void main(String[] args) {
        new LibraryManagementSystem();
    }
}