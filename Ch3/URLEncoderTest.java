//Example 5-7. x-www-form-urlencoded strings
//URLEencode.java
import java.io.*; 
import java.net.*;
class URLEncoderTest{
	public static void main(String[] args) { 
		try {
			System.out.println(URLEncoder.encode("This string has spaces", "UTF-8"));
			System.out.println(URLEncoder.encode("This % string % has % percent % signs", "UTF-8"));
			
			System.out.println(URLEncoder.encode("This = string = has = equals = signs","UTF-8"));
			System.out.println(URLEncoder.encode("This & string & has & ampersan ds","UTF-8"));
			System.out.println(URLEncoder.encode("This é string é has é non-ASCII characters", "UTF-8"));
			
		} catch (UnsupportedEncodingException ex) {
				throw new RuntimeException("Broken VM does not supportUTF-8");
		}
	}
}

//space -> +, = ->3D, & -> %26, é ->%C3%A9 etc