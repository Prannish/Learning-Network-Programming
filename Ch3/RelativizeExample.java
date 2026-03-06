//RelativizeExample.java
//WAP to finds relative URI
import java.net.URI;
public class RelativizeExample {
    public static void main(String[] args) throws Exception {
        URI absolute = new URI("http://www.example.com/images/logo.png");
        URI top = new URI("http://www.example.com");

        URI relative = top.relativize(absolute);
        System.out.println(relative); // prints "/images/logo.png"
    }
}