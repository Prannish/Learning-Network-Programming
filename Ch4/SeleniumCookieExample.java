import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumCookieExample {

    public static void main(String[] args) {
        // Set the path to the ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        // Initialize ChromeDriver
        WebDriver driver = new ChromeDriver();

        try {
            // Navigate to a website
            driver.get("http://example.com");

            // Add a cookie
            Cookie cookie = new Cookie.Builder("test", "value")
                .domain("example.com")
                .build();
            driver.manage().addCookie(cookie);

            // Verify the cookie has been added
            Cookie addedCookie = driver.manage().getCookieNamed("test");
            System.out.println("Added cookie: " + addedCookie);

        } finally {
            // Quit the driver
            driver.quit();
        }
    }
}
