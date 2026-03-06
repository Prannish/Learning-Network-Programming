import java.net.*;
import java.io.*;
import java.util.*;

public class SimpleResponseCache extends ResponseCache {

    private boolean cached = false;                 // allow only one cache
    private byte[] cachedData = null;
    private Map<String, List<String>> cachedHeaders = null;

    @Override
    public CacheResponse get(URI uri, String requestMethod, Map<String,List<String>> requestHeaders) {
        if (!cached) return null;                   // no cache available

        return new CacheResponse() {
            @Override
            public Map<String, List<String>> getHeaders() {
                return cachedHeaders;
            }

            @Override
            public InputStream getBody() {
                return new ByteArrayInputStream(cachedData);
            }
        };
    }

    @Override
    public CacheRequest put(URI uri, URLConnection conn) throws IOException {
        if (cached) return null;                    // DO NOT SAVE AGAIN

        cached = true;

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        InputStream in = conn.getInputStream();

        byte[] tmp = new byte[1024];
        int len;

        while ((len = in.read(tmp)) != -1) {
            buffer.write(tmp, 0, len);
        }

        cachedData = buffer.toByteArray();
        cachedHeaders = conn.getHeaderFields();

        return null;     // means: we handled caching manually
    }
}
