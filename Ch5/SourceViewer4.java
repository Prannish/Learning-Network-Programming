//Example 7-17. Download a web page with a URLConnection
import java.io.*;
import java.net.*;
public class SourceViewer4 {
	public static void main (String[] args) throws IOException {
			URL u = new URL(args[0]);
			HttpURLConnection uc = (HttpURLConnection) u.openConnection();
			InputStream raw = uc.getInputStream();
			printFromStream(raw);
		}
	private static void printFromStream(InputStream raw) throws IOException {
		InputStream buffer = new BufferedInputStream(raw);
		Reader reader = new InputStreamReader(buffer);
		int c;
		while ((c = reader.read()) != -1) {
			System.out.print((char) c);
		}
	}
}