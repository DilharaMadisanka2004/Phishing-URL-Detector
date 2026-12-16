
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.net.URI;

public class PhishingGUI extends JFrame {

    private JTextField urlField;
    private JTextArea reportArea;
    private JLabel resultLabel;
    private JLabel scoreLabel;

    private final Color BG = new Color(10, 18, 35);
    private final Color PANEL = new Color(20, 32, 54);
    private final Color BLUE = new Color(40, 130, 255);
    private final Color WHITE = new Color(235, 242, 255);

    public PhishingGUI() {

        setTitle("Phishing URL Detector");
        setSize(850, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(BG);
        main.setBorder(new EmptyBorder(25, 30, 25, 30));

        // HEADER
        JLabel title = new JLabel("PHISHING URL DETECTOR");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(WHITE);

        JLabel subtitle = new JLabel(
                "Cybersecurity URL Risk Analysis Tool");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.LIGHT_GRAY);

        JPanel header = new JPanel(new GridLayout(2, 1, 0, 5));
        header.setBackground(BG);
        header.add(title);
        header.add(subtitle);

        // INPUT PANEL
        JPanel inputPanel = new JPanel(new BorderLayout(10, 12));
        inputPanel.setBackground(PANEL);
        inputPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel inputTitle = new JLabel("Enter URL to Analyze");
        inputTitle.setForeground(WHITE);
        inputTitle.setFont(new Font("Arial", Font.BOLD, 16));

        urlField = new JTextField();
        urlField.setFont(new Font("Arial", Font.PLAIN, 15));
        urlField.setBackground(new Color(30, 45, 70));
        urlField.setForeground(WHITE);
        urlField.setCaretColor(WHITE);
        urlField.setBorder(new CompoundBorder(
                new LineBorder(new Color(65, 85, 115)),
                new EmptyBorder(12, 12, 12, 12)
        ));

        JButton scanButton = new JButton("SCAN URL");
        scanButton.setFont(new Font("Arial", Font.BOLD, 14));
        scanButton.setBackground(BLUE);
        scanButton.setForeground(Color.WHITE);
        scanButton.setFocusPainted(false);
        scanButton.setBorder(new EmptyBorder(12, 25, 12, 25));
        scanButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        scanButton.addActionListener(e -> analyzeURL());


        JButton clearButton = new JButton("CLEAR");
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.setBackground(new Color(75, 85, 105));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.setBorder(new EmptyBorder(12, 20, 12, 20));

        clearButton.addActionListener(e -> {
            urlField.setText("");
            resultLabel.setText("Waiting for scan...");
            resultLabel.setForeground(WHITE);
            scoreLabel.setText("0 / 5");
            reportArea.setText("Your security analysis report will appear here.");
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonPanel.setBackground(PANEL);
        buttonPanel.add(clearButton);
        buttonPanel.add(scanButton);

        JPanel inputBottom = new JPanel(new BorderLayout(10, 0));
        inputBottom.setBackground(PANEL);
        inputBottom.add(urlField, BorderLayout.CENTER);
        inputBottom.add(buttonPanel, BorderLayout.EAST);


        inputPanel.add(inputTitle, BorderLayout.NORTH);
        inputPanel.add(inputBottom, BorderLayout.CENTER);

        // RESULT PANEL
        JPanel resultPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        resultPanel.setBackground(PANEL);
        resultPanel.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel resultTitle = new JLabel("SCAN RESULT");
        resultTitle.setForeground(Color.LIGHT_GRAY);
        resultTitle.setFont(new Font("Arial", Font.BOLD, 13));

        resultLabel = new JLabel("Waiting for scan...");
        resultLabel.setForeground(WHITE);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 22));

        resultPanel.add(resultTitle);
        resultPanel.add(resultLabel);

        // SCORE PANEL
        JPanel scorePanel = new JPanel(new GridLayout(2, 1, 5, 5));
        scorePanel.setBackground(PANEL);
        scorePanel.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel scoreTitle = new JLabel("RISK SCORE");
        scoreTitle.setForeground(Color.LIGHT_GRAY);
        scoreTitle.setFont(new Font("Arial", Font.BOLD, 13));

        scoreLabel = new JLabel("0 / 5");
        scoreLabel.setForeground(BLUE);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 25));

        scorePanel.add(scoreTitle);
        scorePanel.add(scoreLabel);

        JPanel summary = new JPanel(new GridLayout(1, 2, 15, 0));
        summary.setBackground(BG);
        summary.add(resultPanel);
        summary.add(scorePanel);

        // REPORT PANEL
        JPanel reportPanel = new JPanel(new BorderLayout(0, 10));
        reportPanel.setBackground(PANEL);
        reportPanel.setBorder(new EmptyBorder(18, 20, 18, 20));

        JLabel reportTitle = new JLabel("SECURITY ANALYSIS REPORT");
        reportTitle.setForeground(WHITE);
        reportTitle.setFont(new Font("Arial", Font.BOLD, 15));

        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        reportArea.setBackground(new Color(14, 25, 43));
        reportArea.setForeground(new Color(200, 215, 235));
        reportArea.setBorder(new EmptyBorder(15, 15, 15, 15));
        reportArea.setText("Your security analysis report will appear here.");

        reportPanel.add(reportTitle, BorderLayout.NORTH);
        reportPanel.add(new JScrollPane(reportArea), BorderLayout.CENTER);

        // FOOTER
        JLabel footer = new JLabel(
                "Educational Tool | Heuristic Analysis Only");
        footer.setForeground(Color.GRAY);
        footer.setFont(new Font("Arial", Font.PLAIN, 12));

        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setBackground(BG);
        center.add(inputPanel, BorderLayout.NORTH);

        JPanel middle = new JPanel(new BorderLayout(0, 15));
        middle.setBackground(BG);
        middle.add(summary, BorderLayout.NORTH);
        middle.add(reportPanel, BorderLayout.CENTER);

        center.add(middle, BorderLayout.CENTER);

        main.add(header, BorderLayout.NORTH);
        main.add(center, BorderLayout.CENTER);
        main.add(footer, BorderLayout.SOUTH);

        add(main);
    }

    private void analyzeURL() {

        String url = urlField.getText().trim();

        if (url.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Please enter a URL.");
            return;
        }

        int score = 0;
        StringBuilder report = new StringBuilder();

        try {

            URI uri = new URI(url);

            String host = uri.getHost();
            String protocol = uri.getScheme();

            if (host == null || protocol == null ||
                    !(protocol.equalsIgnoreCase("http") ||
                            protocol.equalsIgnoreCase("https"))) {
                throw new IllegalArgumentException("Invalid URL");
            }

            report.append("DOMAIN: ").append(host).append("\n");
            report.append("PROTOCOL: ").append(protocol).append("\n\n");
            report.append("SECURITY CHECKS\n");
            report.append("------------------------------\n");

            if (protocol.equalsIgnoreCase("https")) {
                report.append("[PASS] HTTPS is used\n");
            } else {
                score++;
                report.append("[WARNING] HTTP is used\n");
            }

            if (url.length() > 75) {
                score++;
                report.append("[WARNING] URL is unusually long\n");
            } else {
                report.append("[PASS] URL length looks normal\n");
            }

            if (host.matches("\\d{1,3}(\\.\\d{1,3}){3}")) {
                score++;
                report.append("[WARNING] IP-shaped host detected\n");
            } else {
                report.append("[PASS] No IP-shaped host detected\n");
            }

            if (url.contains("@")) {
                score++;
                report.append("[WARNING] @ symbol detected\n");
            } else {
                report.append("[PASS] No @ symbol detected\n");
            }

            if (host.split("\\.").length > 4) {
                score++;
                report.append("[WARNING] Many subdomain labels\n");
            } else {
                report.append("[PASS] Subdomain count looks normal\n");
            }

            String risk;

            if (score <= 1) {
                risk = "LOW RISK";
                resultLabel.setForeground(new Color(60, 210, 130));
            } else if (score <= 3) {
                risk = "MEDIUM RISK";
                resultLabel.setForeground(new Color(255, 190, 60));
            } else {
                risk = "HIGH RISK";
                resultLabel.setForeground(new Color(255, 85, 85));
            }

            resultLabel.setText(risk);
            scoreLabel.setText(score + " / 5");

            report.append("\n------------------------------\n");
            report.append("RISK LEVEL: ").append(risk).append("\n");
            report.append("RISK SCORE: ").append(score).append(" / 5\n\n");
            report.append("RECOMMENDATION:\n");

            if (score >= 3) {
                report.append("Treat this URL with caution.");
            } else {
                report.append("No major warning indicators found.");
            }

            report.append("\n\nNote: This is a basic heuristic tool.");
            report.append("\nIt cannot confirm whether a URL is safe.");

            reportArea.setText(report.toString());

        } catch (Exception ex) {

            resultLabel.setText("INVALID URL");
            resultLabel.setForeground(new Color(255, 85, 85));
            scoreLabel.setText("-- / 5");
            reportArea.setText(
                    "Please enter a valid URL.\nExample: https://example.com");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PhishingGUI().setVisible(true);
        });
    }
}
