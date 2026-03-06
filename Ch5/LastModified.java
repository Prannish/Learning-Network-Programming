import java.io.*;
import java.net.*;
import java.util.*;
public class LastModified {
	public static void main(String[] args) throws Exception {
		for (int i = 0; i < args.length; i++) {
			URL u = new URL(args[i]);
			HttpURLConnection http = (HttpURLConnection) u.openConnection();
			http.setRequestMethod("HEAD");
			System.out.println(u + " was last modified at "+ new Date(http.getLastModified()));
		}
         System.out.println();
	}
}
