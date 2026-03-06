import java.io.*;
import java.net.*;
public class URLPrinter {
	public static void main(String[] args) throws Exception {
		URL u = new URL("http://www.oreilly.com/");
		URLConnection uc = u.openConnection();
		System.out.println(uc.getURL());
	}
}