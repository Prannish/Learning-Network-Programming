//WAP to Check the equality of the site
//URLEquality.java
import java.net.URL;
public class URLEquality {
	public static void main (String[] args) throws Exception{ 
		URL www = new URL("http://www.ibiblios.org/");
		URL ibi = new URL("http://ibiblio.org/"); 
		
		if (ibi.equals(www)) {
			System.out.println(ibi + " is the same as " + www);
		} else {
			System.out.println(ibi + " is not the same as " + www);
		}
	}
}