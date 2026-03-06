//Write a program to read stream from Google.com 
import java.net.*;
import java.io.*;

public class URLStream {
    public static void main(String[] args){
        try {
            URL u = new URL("https://www.google.com");
			InputStream in = u.openStream();
			int c;
			while ((c = in.read()) != -1) {
				System.out.write(c);
			}
			in.close();
		
        } catch (IOException ex) {
            System.err.println(ex);
        }
    }
}
