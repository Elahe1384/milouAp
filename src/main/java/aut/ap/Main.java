package milou;

public class Main {
    public static void main(String[] args) {
        AuthService authService = new AuthService();
        EmailService emailService = new EmailService(authService);
        GraphicalUI graphicalUI = new GraphicalUI(authService, emailService);
        graphicalUI.start();
    }
}