import java.io.*;
import java.security.*;
import java.security.cert.CertificateException;
import javax.net.ssl.*;
import java.util.Arrays;

public class SecureOrderTaker {
    public final static int PORT = 7000;
    public final static String algorithm = "SSL";

    public static void main(String[] args) throws IOException, NoSuchAlgorithmException, KeyStoreException, CertificateException, UnrecoverableKeyException, KeyManagementException {
        
        SSLContext context = SSLContext.getInstance(algorithm);
        
        // The reference implementation only supports X.509 keys
        KeyManagerFactory kmf = KeyManagerFactory.getInstance("SunX509");
        // Oracle's default kind of key store
        KeyStore ks = KeyStore.getInstance("JKS");

        // For security, every key store is encrypted with a passphrase that must be provided before we can load it from disk.
        // The passphrase is stored as a char[] array so it can be wiped from memory quickly after use by setting each of its elements to zero.
        char[] password = System.console().readPassword();
        ks.load(new FileInputStream("jnp4e.keys"), password);
        kmf.init(ks, password);
        context.init(kmf.getKeyManagers(), null, null);
        // Wipe the password
        Arrays.fill(password, '0');

        SSLServerSocketFactory factory = context.getServerSocketFactory();
        SSLServerSocket server = (SSLServerSocket) factory.createServerSocket(PORT);

        String[] supported = server.getSupportedCipherSuites();
        String[] anonCipherSuitesSupported = new String[supported.length];
        int numAnonCipherSuitesSupported = 0;
        for (int i = 0; i < supported.length; i++) {
            if (supported[i].contains("_anon_")) {
                anonCipherSuitesSupported[numAnonCipherSuitesSupported++] = supported[i];
            }
        }
        String[] oldEnabled = server.getEnabledCipherSuites();
        String[] newEnabled = new String[oldEnabled.length + numAnonCipherSuitesSupported];
        System.arraycopy(oldEnabled, 0, newEnabled, 0, oldEnabled.length);
        System.arraycopy(anonCipherSuitesSupported, 0, newEnabled, oldEnabled.length, numAnonCipherSuitesSupported);
        server.setEnabledCipherSuites(newEnabled);

        // Now all the setup is complete and we can focus on the actual communication.
        while (true) {
            // This socket will be secure, but there's no indication of that in the code!
            try (SSLSocket theConnection = (SSLSocket) server.accept()) {
                InputStream in = theConnection.getInputStream();
                int c;
                while ((c = in.read()) != -1) {
                    System.out.write(c);
                }
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}
