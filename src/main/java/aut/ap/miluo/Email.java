package milou;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Email {
    private String id;
    private String sender;
    private List<String> recipients;
    private String subject;
    private String body;
    private Date date;
    private String originalEmailId; // For replies/forwards
    private boolean isReply;
    private boolean isForward;

    public Email(String sender, List<String> recipients, String subject, String body) {
        this.id = Utils.generateRandomId(6);
        this.sender = sender;
        this.recipients = new ArrayList<>(recipients);
        this.subject = subject;
        this.body = body;
        this.date = new Date();
        this.isReply = false;
        this.isForward = false;
    }

    // For replies
    public Email(String sender, List<String> recipients, String subject, String body, String originalEmailId) {
        this(sender, recipients, subject, body);
        this.originalEmailId = originalEmailId;
        this.isReply = true;
    }

    // For forwards
    public Email(String sender, List<String> recipients, String subject, String body, String originalEmailId, boolean isForward) {
        this(sender, recipients, subject, body, originalEmailId);
        this.isForward = isForward;
    }

    // Getters
    public String getId() { return id; }
    public String getSender() { return sender; }
    public List<String> getRecipients() { return recipients; }
    public String getSubject() { return subject; }
    public String getBody() { return body; }
    public Date getDate() { return date; }
    public String getOriginalEmailId() { return originalEmailId; }
    public boolean isReply() { return isReply; }
    public boolean isForward() { return isForward; }

    public String getRecipientsAsString() {
        return String.join(", ", recipients);
    }

    public String getFormattedSubject() {
        if (isReply) {
            return "[Re] " + subject;
        } else if (isForward) {
            return "[Fw] " + subject;
        }
        return subject;
    }
}