import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class SimpleUrlCache {

    private static final Map<URI, byte[]> CONTENT_CACHE = new ConcurrentHashMap<>();
    private static final Map<URI, Map<String, List<String>>> HEADER_CACHE = new ConcurrentHashMap<>();
    private static final String TEST_URL = "https://www.example.com";

    private static class SimpleCacheResponse extends CacheResponse {
        private final byte[] content;
        private final Map<String, List<String>> headers;

        public SimpleCacheResponse(byte[] content, Map<String, List<String>> headers) {
            this.content = content;
            this.headers = headers;
        }

        @Override
        public Map<String, List<String>> getHeaders() throws IOException {
            return headers;
        }

        @Override
        public InputStream getBody() throws IOException {
            return new ByteArrayInputStream(content);
        }
    }

    private static class SimpleCacheRequest extends CacheRequest {
        private final URI uri;
        private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        public SimpleCacheRequest(URI uri) {
            this.uri = uri;
        }

        @Override
        public OutputStream getBody() throws IOException {
            return outputStream;
        }

        @Override
        public void abort() {
            CONTENT_CACHE.remove(uri);
            HEADER_CACHE.remove(uri);
            System.out.println("[CacheRequest] Aborted PUT for " + uri);
        }

        public void complete() throws IOException {
            CONTENT_CACHE.put(uri, outputStream.toByteArray());
            System.out.println("[CacheRequest] Stored content for " + uri + " (Size: " + outputStream.size() + " bytes)");
        }
    }

    private static class SimpleResponseCache extends ResponseCache {

        @Override
        public CacheResponse get(URI uri, String requestMethod,
                                 Map<String, List<String>> requestHeaders) throws IOException {

            System.out.println("--- ResponseCache.get() called for: " + uri + " ---");
            
            if (!"GET".equalsIgnoreCase(requestMethod)) {
                return null; 
            }

            if (CONTENT_CACHE.containsKey(uri)) {
                System.out.println("** CACHE HIT ** Retrieving from in-memory cache.");
                return new SimpleCacheResponse(CONTENT_CACHE.get(uri), HEADER_CACHE.get(uri));
            }

            System.out.println("-- CACHE MISS -- Proceeding to network request.");
            return null;
        }

        @Override
        public CacheRequest put(URI uri, URLConnection connection) throws IOException {
            System.out.println("--- ResponseCache.put() called for: " + uri + " ---");
            
            if (connection.getHeaderField(null) != null && connection.getHeaderField(null).contains("200")) {
                HEADER_CACHE.put(uri, connection.getHeaderFields());
                return new SimpleCacheRequest(uri);
            }
            
            System.out.println("[ResponseCache] Response not cacheable (e.g., status not 200 OK).");
            return null;
        }
    }

    public static void main(String[] args) {

        System.out.println("==================================================");
        System.out.println("1. Installing SimpleResponseCache...");
        ResponseCache.setDefault(new SimpleResponseCache());
        System.out.println("Cache installed successfully.");
        System.out.println("==================================================");

        System.out.println("\n--- RUN 1: First attempt (Expected Cache MISS) ---");
        fetchUrlContent(TEST_URL);

        System.out.println("\n--- RUN 2: Second attempt (Expected Cache HIT) ---");
        fetchUrlContent(TEST_URL);
    }

    private static void fetchUrlContent(String urlString) {
        SimpleCacheRequest cacheRequest = null;
        try {
            URL url = new URL(urlString);
            URLConnection connection = url.openConnection();
            
            connection.connect();
            
            if (connection.getHeaderField(null) == null) {
                System.out.println(">>> Content retrieved from CACHE (No HTTP status line in response).");
            } else {
                System.out.println(">>> Content retrieved from NETWORK (Status: " + connection.getHeaderField(null) + ")");
            }

            if (ResponseCache.getDefault() instanceof SimpleResponseCache) {
                cacheRequest = (SimpleCacheRequest) ResponseCache.getDefault().put(url.toURI(), connection);
            }

            try (InputStream is = connection.getInputStream();
                 BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
                
                String content = reader.lines().limit(3).collect(Collectors.joining("\n"));
                System.out.println("Content successfully read. (First 3 lines:\n" + content + "\n...)");
            }

        } catch (Exception e) {
            System.err.println("An error occurred during URL fetch: " + e.getMessage());
        } finally {
            if (cacheRequest != null) {
                try {
                    cacheRequest.complete(); 
                } catch (IOException e) {
                    cacheRequest.abort();
                }
            }
        }
    }
}