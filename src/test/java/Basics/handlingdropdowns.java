package Basics ;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.List;
import java.time.Duration;

public class handlingdropdowns {
    public static void main(String[] args) throws InterruptedException {
        
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        try {
      
            driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
            Thread.sleep(2000);
            
            WebElement countryDropdown = driver.findElement(By.id("country-list"));
            
            Select select = new Select(countryDropdown);
            
            List<WebElement> allOptions = select.getOptions();
            System.out.println("=====================================");
            System.out.println("a) Total number of options: " + allOptions.size());
            System.out.println("=====================================");
            
            System.out.println("\nb) All Options in Dropdown:");
            System.out.println("-------------------------------------");
            for (int i = 0; i < allOptions.size(); i++) {
                System.out.println((i + 1) + ". " + allOptions.get(i).getText());
            }
            System.out.println("-------------------------------------");
         
            System.out.println("\nc) Selecting 'India' from dropdown...");
           
            select.selectByVisibleText("India");
            Thread.sleep(1000);
            System.out.println("Selected by Visible Text: " + select.getFirstSelectedOption().getText());
            
       
            
        } finally {
            Thread.sleep(2000);
            driver.quit();
        }
    }
}