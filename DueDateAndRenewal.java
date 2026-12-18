import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DueDateAndRenewal extends JPanel implements ActionListener {
    JComboBox<String> cmbMember;
    JTextField txtBookTitle, txtNewDueDate, txtFineRate, txtCounter;
    JButton btnRenew, btnReset;

    public DueDateAndRenewal() {
        // Use BorderLayout for structure
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 1. HEADER
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(30, 65, 175));
        JLabel title = new JLabel("  Due Date & Renewal");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        header.add(title);
        add(header, BorderLayout.NORTH);

        // 2. CENTER PANEL (Form on left, Calendar badge on right)
        JPanel centerPanel = new JPanel(new BorderLayout(15, 15));
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Form Fields (Grid of 5 rows, 2 columns)
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        formPanel.setBackground(Color.WHITE);

        formPanel.add(new JLabel("Member:"));
        cmbMember = new JComboBox<>(new String[]{"Siddharth Rao", "Ananya Nair", "Rohan Kulkarni"});
        formPanel.add(cmbMember);

        formPanel.add(new JLabel("Book Title:"));
        txtBookTitle = new JTextField("Operating Systems");
        formPanel.add(txtBookTitle);

        formPanel.add(new JLabel("New Due Date:"));
        txtNewDueDate = new JTextField("19-12-2026");
        formPanel.add(txtNewDueDate);

        formPanel.add(new JLabel("Fine Rate/Day:"));
        txtFineRate = new JTextField("₹ 10.00");
        formPanel.add(txtFineRate);

        formPanel.add(new JLabel("Desk Counter:"));
        txtCounter = new JTextField("Circulation Desk 1");
        formPanel.add(txtCounter);

        centerPanel.add(formPanel, BorderLayout.CENTER);

        // Right Side: Calendar Badge Panel (matching your image: DEC 2026 / 19)
        JPanel calendarCard = new JPanel();
        calendarCard.setLayout(new BoxLayout(calendarCard, BoxLayout.Y_AXIS));
        calendarCard.setBackground(new Color(235, 245, 255));
        calendarCard.setBorder(BorderFactory.createLineBorder(new Color(190, 210, 235), 2));
        calendarCard.setPreferredSize(new Dimension(130, 150));

        JLabel monthLabel = new JLabel("DEC 2026");
        monthLabel.setFont(new Font("Arial", Font.BOLD, 12));
        monthLabel.setForeground(Color.WHITE);
        
        // Header part of calendar card
        JPanel calHeader = new JPanel();
        calHeader.setBackground(new Color(30, 90, 210));
        calHeader.add(monthLabel);
        calHeader.setMaximumSize(new Dimension(130, 35));

        JLabel dayLabel = new JLabel("19");
        dayLabel.setFont(new Font("Arial", Font.BOLD, 45));
        dayLabel.setForeground(new Color(30, 90, 210));
        dayLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        calendarCard.add(calHeader);
        calendarCard.add(Box.createVerticalStrut(20));
        calendarCard.add(dayLabel);

        centerPanel.add(calendarCard, BorderLayout.EAST);
        add(centerPanel, BorderLayout.CENTER);

        // 3. BOTTOM BUTTONS (Renew & Reset)
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        buttonPanel.setBackground(Color.WHITE);

        btnRenew = new JButton("✓ Renew");
        btnRenew.setBackground(new Color(30, 90, 210));
        btnRenew.setForeground(Color.WHITE);
        btnRenew.setFocusPainted(false);

        btnReset = new JButton("Reset");
        btnReset.setBackground(new Color(210, 40, 40));
        btnReset.setForeground(Color.WHITE);
        btnReset.setFocusPainted(false);

        btnRenew.addActionListener(this);
        btnReset.addActionListener(this);

        buttonPanel.add(btnRenew);
        buttonPanel.add(btnReset);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnRenew) {
            JOptionPane.showMessageDialog(this, "Book renewal successful!");
        } else if (e.getSource() == btnReset) {
            txtNewDueDate.setText("");
            txtFineRate.setText("");
        }
    }
}