import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.*;

public class JPasswordAuthenticationExample {
    public static void main(String[] args) {
        try {
            InetAddress address = InetAddress.getByName("example.com");
            int port = 8080;
            String protocol = "http";
            String prompt = "Please enter your username and password:";
            String scheme = "Basic";

            PasswordAuthentication authentication = requestPasswordAuthentication(address, port, protocol, prompt, scheme);

            if (authentication != null) {
                System.out.println("Authentication successful!");
                System.out.println("Username: " + authentication.getUserName());
                System.out.println("Password: " + new String(authentication.getPassword()));
            } else {
                System.out.println("Authentication failed!");
            }
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
    }

    public static PasswordAuthentication requestPasswordAuthentication(
            InetAddress address, int port, String protocol, String prompt, String scheme) throws SecurityException {
        final JFrame frame = new JFrame("Authentication Required");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JLabel promptLabel = new JLabel(prompt);
        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");
        final JTextField usernameField = new JTextField(15);
        final JPasswordField passwordField = new JPasswordField(15);
        JButton submitButton = new JButton("Submit");
        final String[] credentials = new String[2];

        frame.add(promptLabel);
        frame.add(usernameLabel);
        frame.add(usernameField);
        frame.add(passwordLabel);
        frame.add(passwordField);
        frame.add(submitButton);

        frame.setVisible(true);

        submitButton.addActionListener(e -> {
            credentials[0] = usernameField.getText();
            credentials[1] = new String(passwordField.getPassword());
            frame.dispose();
        });

        while (frame.isDisplayable()) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        if (credentials[0] != null && credentials[1] != null) {
            return new PasswordAuthentication(credentials[0], credentials[1].toCharArray());
        } else {
            return null;
        }
    }
}
