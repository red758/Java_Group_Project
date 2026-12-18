import javax.swing.*;
import java.awt.*;

public class FineSummary {
    public static JPanel createFineSummaryPanel() {
        JPanel f = new JPanel(new BorderLayout(10, 10));
        f.setBackground(Color.WHITE);
        f.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("★ Issued & Fine Summary");
        title.setForeground(Color.WHITE);
        title.setBackground(new Color(30, 65, 175));
        title.setOpaque(true);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        f.add(title, BorderLayout.NORTH);

        JLabel star = new JLabel("★ Top Readers & Circulation");
        star.setForeground(new Color(230, 140, 20));
        star.setFont(new Font("Arial", Font.BOLD, 14));
        f.add(star, BorderLayout.WEST);

        JTextArea t = new JTextArea(
            "Active Borrowers & Fines\n\n" +
            "1. Siddharth Rao - Operating Systems (Due: 05-12-2026)\n\n" +
            "2. Ananya Nair - Database Internals (Due: 08-12-2026)\n\n" +
            "3. Rohan Kulkarni - Fine: Rs. 30"
        );
        t.setFont(new Font("Arial", Font.PLAIN, 14));
        t.setEditable(false);
        f.add(t, BorderLayout.CENTER);

        JButton b = new JButton("View Report");
        b.setBackground(new Color(30, 65, 175));
        b.setForeground(Color.WHITE);
        f.add(b, BorderLayout.EAST);

        return f;
    }
}