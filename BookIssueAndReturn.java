import javax.swing.*;
import java.awt.*;

class BookIssueAndReturn extends JPanel {
    JPanel mainPanel;
    JLabel bookTitle, member, dueDate, status;
    JTextField searchText;

    public BookIssueAndReturn() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel header = new JLabel("  Book Circulation");
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setForeground(Color.WHITE);
        header.setBackground(new Color(30, 65, 175));
        header.setOpaque(true);
        add(header, BorderLayout.NORTH);

        mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        searchPanel.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel("Search Member:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 16));

        searchText = new JTextField(18);
        searchText.setFont(new Font("Arial", Font.PLAIN, 16));

        JButton searchButton = new JButton("Search");
        searchButton.setFont(new Font("Arial", Font.BOLD, 14));
        searchButton.setBackground(new Color(40, 100, 230));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFocusPainted(false);

        searchPanel.add(searchLabel);
        searchPanel.add(searchText);
        searchPanel.add(searchButton);

        mainPanel.add(searchPanel, BorderLayout.NORTH);

        JPanel infoPanel = new JPanel(new GridLayout(4, 2, 10, 15));
        infoPanel.setBackground(Color.WHITE);
        Font labelFont = new Font("Arial", Font.BOLD, 16);

        infoPanel.add(new JLabel("Book Title:"));
        infoPanel.add(new JLabel("Operating Systems"));

        infoPanel.add(new JLabel("Member:"));
        infoPanel.add(new JLabel("Siddharth Rao"));

        infoPanel.add(new JLabel("Due Date:"));
        infoPanel.add(new JLabel("05-12-2026"));

        infoPanel.add(new JLabel("Status:"));
        JLabel statusVal = new JLabel("Issued");
        statusVal.setForeground(new Color(30, 100, 200));
        infoPanel.add(statusVal);

        mainPanel.add(infoPanel, BorderLayout.CENTER);

        JButton issueBook = new JButton("Issue Book");
        issueBook.setBackground(new Color(40, 150, 90));
        issueBook.setForeground(Color.WHITE);

        JButton returnBook = new JButton("Return Book");
        returnBook.setBackground(new Color(230, 110, 40));
        returnBook.setForeground(Color.WHITE);

        JButton fineDue = new JButton("Fine Due");
        fineDue.setBackground(new Color(210, 40, 40));
        fineDue.setForeground(Color.WHITE);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(issueBook);
        buttonPanel.add(returnBook);
        buttonPanel.add(fineDue);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel, BorderLayout.CENTER);
    }
}