import java.io.*;
import java.net.*;
import java.util.*;

public class LocalProxySelector extends ProxySelector {
    private List<URI> failed = new ArrayList<URI>();

    @Override
    public List<Proxy> select(URI uri) {
        List<Proxy> result = new ArrayList<Proxy>();
        if (failed.contains(uri) || !"http".equalsIgnoreCase(uri.getScheme())) {
            result.add(Proxy.NO_PROXY);
        } else {
            SocketAddress proxyAddress = new InetSocketAddress("proxy.example.com", 8000);
            Proxy proxy = new Proxy(Proxy.Type.HTTP, proxyAddress);
            result.add(proxy);
        }
        return result;
    }

    @Override
    public void connectFailed(URI uri, SocketAddress address, IOException ex) {
        failed.add(uri);
    }

    public static void main(String[] args) {
        LocalProxySelector proxySelector = new LocalProxySelector();
        URI testUri;
        
        try {
            testUri = new URI("http://example.com");
            List<Proxy> proxies = proxySelector.select(testUri);
            for (Proxy proxy : proxies) {
                System.out.println("Proxy: " + proxy);
            }

            // Simulating a connection failure
            proxySelector.connectFailed(testUri, new InetSocketAddress("proxy.example.com", 8000), new IOException("Connection failed"));
            proxies = proxySelector.select(testUri);
            for (Proxy proxy : proxies) {
                System.out.println("Proxy after failure: " + proxy);
            }

        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
    }
}
