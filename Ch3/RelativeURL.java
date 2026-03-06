//Write a program to show relative URL demo
import java.net.*;

public class RelativeURL {
    public static void main(String[] args) throws Exception{
		try {
			URL u1 = new URL("http://www.ibiblio.org/javafaq/index.html");
			URL u2 = new URL (u1, "PrabhuPayment.html");
			System.out.println("Relative URL : " + u2);
		} catch (MalformedURLException ex) {
			System.err.println(ex);
		}
	}
}