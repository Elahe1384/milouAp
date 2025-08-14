package milou;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.border.EmptyBorder;

public class GraphicalUI {
    private AuthService authService;
    private EmailService emailService;
    private JFrame mainFrame;
    private User currentUser;

    public GraphicalUI(AuthService authService, EmailService emailService) {
        this.authService = authService;
        this.emailService = emailService;
        initializeUI();
    }

    private void initializeUI() {
        mainFrame = new JFrame("Milou Email Service");
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setSize(600, 400);
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setLayout(new BorderLayout());
        mainFrame.getContentPane().setBackground(new Color(240, 248, 255));
        showAuthPanel();
        mainFrame.setVisible(true);
    }

    private void showAuthPanel() {
        JPanel authPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        authPanel.setBackground(new Color(240, 248, 255));
        authPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel welcomeLabel = new JLabel("Welcome to Milou Email Service!");
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton signupButton = new JButton("Sign Up");
        signupButton.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton quitButton = new JButton("Quit");
        quitButton.setFont(new Font("Arial", Font.PLAIN, 14));

        loginButton.addActionListener(e -> showLoginPanel());
        signupButton.addActionListener(e -> showSignupPanel());
        quitButton.addActionListener(e -> System.exit(0));

        authPanel.add(welcomeLabel);
        authPanel.add(loginButton);
        authPanel.add(signupButton);
        authPanel.add(quitButton);

        mainFrame.getContentPane().removeAll();
        mainFrame.add(authPanel, BorderLayout.CENTER);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    private void showLoginPanel() {
        JPanel loginPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        loginPanel.setBackground(new Color(240, 248, 255));
        loginPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setHorizontalAlignment(SwingConstants.CENTER);
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField emailField = new JTextField();
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setHorizontalAlignment(SwingConstants.CENTER);
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.PLAIN, 14));

        loginButton.addActionListener(e -> {
            try {
                String email = emailField.getText().trim();
                String password = new String(passwordField.getPassword()).trim();
                authService.login(email, password);
                currentUser = authService.getCurrentUser();
                JOptionPane.showMessageDialog(mainFrame, "Welcome back, " + currentUser.getName() + "!");
                showUnreadEmailsDialog();
                showMainPanel();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Login Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        loginPanel.add(emailLabel);
        loginPanel.add(emailField);
        loginPanel.add(passwordLabel);
        loginPanel.add(passwordField);
        loginPanel.add(new JLabel(""));
        loginPanel.add(loginButton);

        mainFrame.getContentPane().removeAll();
        mainFrame.add(loginPanel, BorderLayout.CENTER);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    private void showSignupPanel() {
        JPanel signupPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        signupPanel.setBackground(new Color(240, 248, 255));
        signupPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setHorizontalAlignment(SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField nameField = new JTextField();
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setHorizontalAlignment(SwingConstants.CENTER);
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField emailField = new JTextField();
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setHorizontalAlignment(SwingConstants.CENTER);
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton signupButton = new JButton("Sign Up");
        signupButton.setFont(new Font("Arial", Font.PLAIN, 14));

        signupButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String email = emailField.getText().trim();
                String password = new String(passwordField.getPassword()).trim();
                authService.register(name, email, password);
                JOptionPane.showMessageDialog(mainFrame, "Your new account is created. Go ahead and login!");
                showAuthPanel();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Signup Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        signupPanel.add(nameLabel);
        signupPanel.add(nameField);
        signupPanel.add(emailLabel);
        signupPanel.add(emailField);
        signupPanel.add(passwordLabel);
        signupPanel.add(passwordField);
        signupPanel.add(new JLabel(""));
        signupPanel.add(signupButton);

        mainFrame.getContentPane().removeAll();
        mainFrame.add(signupPanel, BorderLayout.CENTER);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    private void showMainPanel() {
        JPanel mainPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        mainPanel.setBackground(new Color(240, 248, 255));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JButton sendButton = new JButton("Send Email");
        sendButton.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton viewButton = new JButton("View Emails");
        viewButton.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton replyButton = new JButton("Reply to Email");
        replyButton.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton forwardButton = new JButton("Forward Email");
        forwardButton.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(new Font("Arial", Font.PLAIN, 14));

        sendButton.addActionListener(e -> showSendEmailPanel());
        viewButton.addActionListener(e -> showViewOptionsDialog());
        replyButton.addActionListener(e -> showReplyPanel());
        forwardButton.addActionListener(e -> showForwardPanel());
        logoutButton.addActionListener(e -> {
            authService.logout();
            currentUser = null;
            showAuthPanel();
        });

        mainPanel.add(sendButton);
        mainPanel.add(viewButton);
        mainPanel.add(replyButton);
        mainPanel.add(forwardButton);
        mainPanel.add(logoutButton);

        mainFrame.getContentPane().removeAll();
        mainFrame.add(mainPanel, BorderLayout.CENTER);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    private void showUnreadEmailsDialog() {
        List<Email> unreadEmails = emailService.getUnreadEmails(currentUser);
        if (unreadEmails.isEmpty()) {
            JOptionPane.showMessageDialog(mainFrame, "You have no unread emails.");
            return;
        }

        StringBuilder sb = new StringBuilder("Unread Emails:\n");
        sb.append(unreadEmails.size()).append(" unread emails:\n");
        for (Email email : unreadEmails) {
            sb.append("+ ").append(email.getSender()).append(" - ").append(email.getSubject())
                    .append(" (").append(email.getId()).append(")\n");
        }
        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 200));
        JOptionPane.showMessageDialog(mainFrame, scrollPane);
    }

    private void showSendEmailPanel() {
        JPanel sendPanel = new JPanel(new GridLayout(5, 1, 10, 10));
        sendPanel.setBackground(new Color(240, 248, 255));
        sendPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel recipientsLabel = new JLabel("Recipient(s) (comma separated):");
        recipientsLabel.setHorizontalAlignment(SwingConstants.CENTER);
        recipientsLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField recipientsField = new JTextField();
        recipientsField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel subjectLabel = new JLabel("Subject:");
        subjectLabel.setHorizontalAlignment(SwingConstants.CENTER);
        subjectLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField subjectField = new JTextField();
        subjectField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel bodyLabel = new JLabel("Body:");
        bodyLabel.setHorizontalAlignment(SwingConstants.CENTER);
        bodyLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextArea bodyArea = new JTextArea();
        bodyArea.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        JButton sendButton = new JButton("Send");
        sendButton.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 14));

        sendButton.addActionListener(e -> {
            try {
                String recipientsInput = recipientsField.getText().trim();
                List<String> recipients = Arrays.asList(recipientsInput.split("\\s*,\\s*"));
                String subject = subjectField.getText().trim();
                String body = bodyArea.getText();
                Email sentEmail = emailService.sendEmail(recipients, subject, body);
                JOptionPane.showMessageDialog(mainFrame, "Successfully sent your email.\nCode: " + sentEmail.getId());
                showMainPanel();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Send Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showMainPanel());

        sendPanel.add(recipientsLabel);
        sendPanel.add(recipientsField);
        sendPanel.add(subjectLabel);
        sendPanel.add(subjectField);
        sendPanel.add(bodyLabel);
        sendPanel.add(new JScrollPane(bodyArea));
        buttonPanel.add(sendButton);
        buttonPanel.add(backButton);
        sendPanel.add(buttonPanel);

        mainFrame.getContentPane().removeAll();
        mainFrame.add(sendPanel, BorderLayout.CENTER);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    private void showViewOptionsDialog() {
        String[] options = {"All emails", "Unread emails", "Sent emails", "Read by Code"};
        String choice = (String) JOptionPane.showInputDialog(mainFrame, "Choose an option:", "View Emails",
                JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (choice == null) return;

        switch (choice) {
            case "All emails":
                showAllEmails();
                break;
            case "Unread emails":
                showUnreadEmailsDialog();
                break;
            case "Sent emails":
                showSentEmails();
                break;
            case "Read by Code":
                showReadByCodePanel();
                break;
        }
    }

    private void showAllEmails() {
        List<Email> emails = emailService.getInboxEmails(currentUser);
        if (emails.isEmpty()) {
            JOptionPane.showMessageDialog(mainFrame, "You have no emails.");
            return;
        }

        StringBuilder sb = new StringBuilder("All Emails:\n");
        for (Email email : emails) {
            sb.append("+ ").append(email.getSender()).append(" - ").append(email.getSubject())
                    .append(" (").append(email.getId()).append(")\n");
        }
        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 200));
        JOptionPane.showMessageDialog(mainFrame, scrollPane);
    }

    private void showSentEmails() {
        List<Email> emails = emailService.getSentEmails(currentUser);
        if (emails.isEmpty()) {
            JOptionPane.showMessageDialog(mainFrame, "You have no sent emails.");
            return;
        }

        StringBuilder sb = new StringBuilder("Sent Emails:\n");
        for (Email email : emails) {
            sb.append("+ ").append(email.getRecipientsAsString()).append(" - ").append(email.getSubject())
                    .append(" (").append(email.getId()).append(")\n");
        }
        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(400, 200));
        JOptionPane.showMessageDialog(mainFrame, scrollPane);
    }

    private void showReadByCodePanel() {
        JPanel readPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        readPanel.setBackground(new Color(240, 248, 255));
        readPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel codeLabel = new JLabel("Code:");
        codeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        codeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField codeField = new JTextField();
        codeField.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        JButton readButton = new JButton("Read");
        readButton.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 14));

        readButton.addActionListener(e -> {
            String code = codeField.getText().trim();
            if (code.isEmpty()) {
                JOptionPane.showMessageDialog(mainFrame, "Please enter a code.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                if (!emailService.canUserReadEmail(currentUser, code)) {
                    JOptionPane.showMessageDialog(mainFrame, "You cannot read this email.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Email email = emailService.getEmailById(code);
                if (email == null) {
                    JOptionPane.showMessageDialog(mainFrame, "Email not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                currentUser.markEmailAsRead(email.getId());

                StringBuilder sb = new StringBuilder();
                sb.append("Code: ").append(email.getId()).append("\n");
                sb.append("Recipient(s): ").append(email.getRecipientsAsString()).append("\n");
                sb.append("Subject: ").append(email.getFormattedSubject()).append("\n");
                sb.append("Date: ").append(Utils.formatDate(email.getDate())).append("\n\n");
                sb.append(email.getBody());

                JTextArea textArea = new JTextArea(sb.toString());
                textArea.setFont(new Font("Arial", Font.PLAIN, 14));
                JScrollPane scrollPane = new JScrollPane(textArea);
                scrollPane.setPreferredSize(new Dimension(400, 200));
                JOptionPane.showMessageDialog(mainFrame, scrollPane);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Read Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showMainPanel());

        readPanel.add(codeLabel);
        readPanel.add(codeField);
        buttonPanel.add(readButton);
        buttonPanel.add(backButton);
        readPanel.add(buttonPanel);

        mainFrame.getContentPane().removeAll();
        mainFrame.add(readPanel, BorderLayout.CENTER);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    private void showReplyPanel() {
        JPanel replyPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        replyPanel.setBackground(new Color(240, 248, 255));
        replyPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel codeLabel = new JLabel("Code:");
        codeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        codeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField codeField = new JTextField();
        codeField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel bodyLabel = new JLabel("Body:");
        bodyLabel.setHorizontalAlignment(SwingConstants.CENTER);
        bodyLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextArea bodyArea = new JTextArea();
        bodyArea.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        JButton replyButton = new JButton("Reply");
        replyButton.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 14));

        replyButton.addActionListener(e -> {
            try {
                String code = codeField.getText().trim();
                String body = bodyArea.getText();
                Email reply = emailService.replyToEmail(code, body);
                JOptionPane.showMessageDialog(mainFrame, "Successfully sent your reply to email " + code + ".\nCode: " + reply.getId());
                showMainPanel();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Reply Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showMainPanel());

        replyPanel.add(codeLabel);
        replyPanel.add(codeField);
        replyPanel.add(bodyLabel);
        replyPanel.add(new JScrollPane(bodyArea));
        buttonPanel.add(replyButton);
        buttonPanel.add(backButton);
        replyPanel.add(buttonPanel);

        mainFrame.getContentPane().removeAll();
        mainFrame.add(replyPanel, BorderLayout.CENTER);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    private void showForwardPanel() {
        JPanel forwardPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        forwardPanel.setBackground(new Color(240, 248, 255));
        forwardPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel codeLabel = new JLabel("Code:");
        codeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        codeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField codeField = new JTextField();
        codeField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel recipientsLabel = new JLabel("Recipient(s) (comma separated):");
        recipientsLabel.setHorizontalAlignment(SwingConstants.CENTER);
        recipientsLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField recipientsField = new JTextField();
        recipientsField.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(240, 248, 255));
        JButton forwardButton = new JButton("Forward");
        forwardButton.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.PLAIN, 14));

        forwardButton.addActionListener(e -> {
            try {
                String code = codeField.getText().trim();
                String recipientsInput = recipientsField.getText().trim();
                List<String> recipients = Arrays.asList(recipientsInput.split("\\s*,\\s*"));
                Email forwarded = emailService.forwardEmail(code, recipients);
                JOptionPane.showMessageDialog(mainFrame, "Successfully forwarded your email.\nCode: " + forwarded.getId());
                showMainPanel();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Forward Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        backButton.addActionListener(e -> showMainPanel());

        forwardPanel.add(codeLabel);
        forwardPanel.add(codeField);
        forwardPanel.add(recipientsLabel);
        forwardPanel.add(recipientsField);
        buttonPanel.add(forwardButton);
        buttonPanel.add(backButton);
        forwardPanel.add(buttonPanel);

        mainFrame.getContentPane().removeAll();
        mainFrame.add(forwardPanel, BorderLayout.CENTER);
        mainFrame.revalidate();
        mainFrame.repaint();
    }

    public void start() {
        // UI is already initialized and visible
    }
}