package milou;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String email;
    private String password;
    private List<String> readEmails = new ArrayList<>();

    public User(String name, String email, String password) {
        this.name = name;
        this.email = Utils.formatEmail(email);
        this.password = password;
    }

    // Getters and setters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public List<String> getReadEmails() { return readEmails; }

    public void markEmailAsRead(String emailId) {
        if (!readEmails.contains(emailId)) {
            readEmails.add(emailId);
        }
    }

    public boolean hasReadEmail(String emailId) {
        return readEmails.contains(emailId);
    }
}