//Write a program to return URL factor in a single URL
import java.net.*;

public class URLRelative {
    public static void main(String[] args) throws Exception{
		try {
			URL relURL = new URL("http", "fourier.dur.ac.uk", 8000, "/~dma3mjh/jsci/");
			System.out.println(relURL);
		} catch (MalformedURLException ex) {
			throw new RuntimeException("shouldn't happen; all VMs recognize http");
		}
	}
}
