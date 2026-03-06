//PasswordAuthenticationExample.java
import java.net.*;
import java.util.Scanner;

public class PasswordAuthenticationExample {
    public static void main(String[] args) {
        try {
            // example usage of requestPasswordAuthentication
            InetAddress address = InetAddress.getByName("example.com");
            int port = 8080;
            String protocol = "http";
            String prompt = "Please enter your username and password:";
            String scheme = "Basic";

            // Request password authentication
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
        Scanner scanner = new Scanner(System.in);

        // Display the prompt
        System.out.println(prompt);

        // Ask for username and password
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        char[] password = scanner.nextLine().toCharArray();

        // Create and return the PasswordAuthentication object
        return new PasswordAuthentication(username, password);
    }
}
