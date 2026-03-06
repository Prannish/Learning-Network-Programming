import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.*;

public class IPResolver extends JFrame {

    private JTextField urlTextField;
    private JLabel ipLabel;
    private JLabel urlLabel;

    public IPResolver() {
        setTitle("IP Resolver");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); 
        setSize(500, 180);
        setLocationRelativeTo(null);

        urlLabel = new JLabel("URL:");
        urlTextField = new JTextField("www.google.com");
        ipLabel = new JLabel("URL here", SwingConstants.CENTER);
        JButton getIpButton = new JButton("Get IP");
        
        urlLabel.setBounds(20, 20, 40, 30); 
        urlTextField.setBounds(65, 20, 250, 30); 
        getIpButton.setBounds(330, 20, 120, 30); 
        ipLabel.setBounds(20, 80, 460, 30); 

        add(urlLabel);
        add(urlTextField);
        add(getIpButton);
        add(ipLabel);

		//Action Event
        getIpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String urlString = urlTextField.getText().trim();
                //isEmpty
                if (urlString.isEmpty()) {
                    ipLabel.setText("URL field empty!");
                    return;
                }
                //Resolve Domain Name
                try {
					InetAddress address = InetAddress.getByName(urlString);
                    String ip = address.getHostAddress();
                    ipLabel.setText("IP Address: " + ip);
					
                } catch (UnknownHostException ex) {
                    ipLabel.setText("Host unknown: " + urlString);
                }
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new IPResolver();
    }
}