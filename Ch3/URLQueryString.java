// QueryString.java
import java.io.UnsupportedEncodingException; 
import java.net.URLEncoder;

class QueryString {
    private StringBuilder query = new StringBuilder(); 

    public QueryString() {
    }

    public synchronized void add(String name, String value) { 
        if (query.length() > 0) {
            query.append('&');
        } else {
            query.append('?');
        }
        encode(name, value);
    }

    private synchronized void encode(String name, String value) { 
        try {
            query.append(URLEncoder.encode(name, "UTF-8")); 
            query.append('='); 
            query.append(URLEncoder.encode(value, "UTF-8"));
        } catch (UnsupportedEncodingException ex) {
            throw new RuntimeException("Broken VM does not support UTF-8");
        }
    }

    public synchronized String getQuery() { 
        return query.toString();
    }

    @Override
    public String toString() { 
        return getQuery();
    }
}

// MainClass.java
public class URLQueryString{
    public static void main(String[] args) {
        QueryString queryString = new QueryString();
        queryString.add("name", "John Doe");
        queryString.add("occupation", "developer");
        queryString.add("location", "New York");

        System.out.println(queryString);
    }
}
