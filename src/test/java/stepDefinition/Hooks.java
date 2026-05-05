package stepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.InvalidPropertiesFormatException;
import java.util.Properties;

public class Hooks {

public static WebDriver driver ;
@Before
    public void setUp() throws IOException {
        Properties prob = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/configuration/frameworkconfig.properties");
        prob.load(fis);
        System.out.println("Browser Launched");
        switch (prob.getProperty("browser").toLowerCase()){
            case "edge":
                driver = new EdgeDriver();
                break;
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firebox":
                driver= new FirefoxDriver();
                break;
            default:
                throw new InvalidPropertiesFormatException("Enter valid browser");
        }
        driver.get(prob.getProperty("url"));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

    }
@After
    public void tearDown() throws InterruptedException {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed......");
        }

    }
}
