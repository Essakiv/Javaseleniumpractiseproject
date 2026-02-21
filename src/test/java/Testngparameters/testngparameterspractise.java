
package Testngparameters;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class testngparameterspractise  {

    WebDriver driver;

    // 🔹 Setup method gets browser name from XML
    @BeforeClass
    @Parameters({"browser"})
    public void setup(String br) throws InterruptedException {

        switch (br.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            default:
                System.out.println("Invalid browser");
                return;
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    // 🔹 Test Case
    @Test
    public void testLogin() {

        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");

        driver.findElement(By.id("input-email"))
              .sendKeys("testuser@gmail.com");

        driver.findElement(By.id("input-password"))
              .sendKeys("test123");

        driver.findElement(By.xpath("//input[@value='Login']")).click();

        boolean status = driver.findElement(
                By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();

        Assert.assertTrue(status);
    }

    // 🔹 Tear Down
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
