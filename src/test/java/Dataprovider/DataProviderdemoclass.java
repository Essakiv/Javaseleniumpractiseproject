package Dataprovider;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderdemoclass{

    WebDriver driver;

    // 🔹 Setup
    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    // 🔹 Test Method
    @Test(dataProvider = "dp")
    public void testLogin(String email, String pwd) throws InterruptedException {

        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
        driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(pwd);
        driver.findElement(By.xpath("//input[@value='Login']")).click();

        Thread.sleep(1000);

        boolean status = driver.findElement(
                By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();

        if (status == true) {
            // Logout
            driver.findElement(
                    By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']"))
                    .click();
            Assert.assertTrue(true);
        } else {
            Assert.fail();
        }
    }

    // 🔹 DataProvider
    @DataProvider(name = "dp")
    public Object[][] loginData() {

        Object[][] data = {
                {"testuser1@gmail.com", "test123"},
                {"testuser2@gmail.com", "test123"},
                {"invalid@gmail.com", "wrongpwd"},
                {"tomsmith", "SuperSecretPassword!" }
        };
        return data;
    }

    // 🔹 Tear Down
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
