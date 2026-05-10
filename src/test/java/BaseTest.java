import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseTest {
    WebDriver driver;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);

        options.setAcceptInsecureCerts(true);
        options.addArguments("--headless=new");
        driver.manage().window().maximize();
//        options.addArguments("--window-size=1920,1080");
        driver.get("https://opencart.abstracta.us/");
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}



