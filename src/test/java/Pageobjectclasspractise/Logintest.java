package Pageobjectclasspractise;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class Logintest {

    WebDriver driver;

    @BeforeClass
    void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.manage().window().maximize();
    }

    @Test
    void testLogin() {
        LoginPage2  lp = new LoginPage2(driver);  // ✅ works without import
        lp.setUserName("Admin");
        lp.setPassword("admin123");
        lp.clickLogin();
    }

    @AfterClass
    void tearDown() {
        driver.quit();
    }
}
