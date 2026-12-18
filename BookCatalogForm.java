import javax.swing.*;
import java.awt.*;

public class BookCatalogForm extends JPanel {

    public BookCatalogForm() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 1. HEADING PANEL
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        header.setBackground(new Color(30, 65, 170));

        JLabel heading = new JLabel(" Book Catalog Entry");
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("Arial", Font.BOLD, 18));

        header.add(heading);
        add(header, BorderLayout.NORTH);

        // 2. CENTER PANEL
        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBackground(Color.WHITE);

        // 3. FORM PANEL
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 5, 15, 5));

        panel.add(new JLabel("Book Title:"));
        JTextField bookTitle = new JTextField();
        panel.add(bookTitle);

        panel.add(new JLabel("Author:"));
        JTextField author = new JTextField();
        panel.add(author);

        panel.add(new JLabel("Category:"));
        JComboBox<String> category = new JComboBox<>(
            new String[]{
                "Computer Science",
                "Mathematics",
                "Science",
                "Literature"
            }
        );
        panel.add(category);

        panel.add(new JLabel("ISBN Code:"));
        JTextField ISBNCode = new JTextField();
        panel.add(ISBNCode);

        panel.add(new JLabel("Copies:"));
        JTextField copies = new JTextField();
        panel.add(copies);

        panel.add(new JLabel("Rack Number:"));
        JTextField rackNumber = new JTextField();
        panel.add(rackNumber);

        center.add(panel, BorderLayout.CENTER);

        // 4. RIGHT SIDE BOOK PANEL
        JPanel bookPanel = new JPanel();
        bookPanel.setLayout(new BoxLayout(bookPanel, BoxLayout.Y_AXIS));

        bookPanel.setBackground(new Color(235, 245, 255));
        bookPanel.setBorder(BorderFactory.createLineBorder(new Color(190, 210, 235), 2));

        JLabel icon = new JLabel("BOOK");
        icon.setFont(new Font("Arial", Font.BOLD, 25));
        icon.setForeground(new Color(30, 90, 210));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel text = new JLabel("NEW BOOK");
        text.setFont(new Font("Arial", Font.BOLD, 14));
        text.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel inventory = new JLabel("INVENTORY");
        inventory.setFont(new Font("Arial", Font.BOLD, 14));
        inventory.setAlignmentX(Component.CENTER_ALIGNMENT);

        bookPanel.add(Box.createVerticalGlue());
        bookPanel.add(icon);
        bookPanel.add(Box.createVerticalStrut(15));
        bookPanel.add(text);
        bookPanel.add(inventory);
        bookPanel.add(Box.createVerticalGlue());

        bookPanel.setPreferredSize(new Dimension(125, 160));

        center.add(bookPanel, BorderLayout.EAST);

        add(center, BorderLayout.CENTER);

        // 5. BUTTON PANEL
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        buttonPanel.setBackground(Color.WHITE);

        JButton add = new JButton("+ Add");
        JButton update = new JButton("Update");
        JButton reset = new JButton("Reset");

        add.setBackground(new Color(35, 100, 220));
        update.setBackground(new Color(15, 150, 125));
        reset.setBackground(new Color(210, 40, 40));

        add.setForeground(Color.WHITE);
        update.setForeground(Color.WHITE);
        reset.setForeground(Color.WHITE);

        buttonPanel.add(add);
        buttonPanel.add(update);
        buttonPanel.add(reset);

        add(buttonPanel, BorderLayout.SOUTH);

        // 6. BUTTON ACTIONS
        add.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Book added successfully!");
        });

        update.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Book updated successfully!");
        });

        reset.addActionListener(e -> {
            bookTitle.setText("");
            author.setText("");
            category.setSelectedIndex(0);
            ISBNCode.setText("");
            copies.setText("");
            rackNumber.setText("");
        });
    }
}