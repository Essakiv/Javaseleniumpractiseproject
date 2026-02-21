package Basics ;
	
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.List;
import java.time.Duration;

public class dropdownsexample2 {
    public static void main(String[] args) throws InterruptedException {
        
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        try {
            
            driver.get("https://testautomationpractice.blogspot.com/");
            Thread.sleep(2000);
            
           
            WebElement colorsDropdown = driver.findElement(By.id("colors"));
            
            
            Select select = new Select(colorsDropdown);
          
            System.out.println("=====================================");
            System.out.println("Is Multiple Select: " + select.isMultiple());
            System.out.println("=====================================");
            
         
            List<WebElement> allOptions = select.getOptions();
            
            
            System.out.println("\nTotal Colors Available: " + allOptions.size());
         
            System.out.println("\nAll Color Options:");
            System.out.println("-------------------------------------");
            for (int i = 0; i < allOptions.size(); i++) {
                System.out.println((i + 1) + ". " + allOptions.get(i).getText());
            }
            System.out.println("-------------------------------------");
            
        
            System.out.println("\nSelecting multiple colors...");
          
            select.selectByVisibleText("Red");
            Thread.sleep(500);
            
            select.selectByValue("green");
            Thread.sleep(500);
            
            select.selectByIndex(2); // Blue
            Thread.sleep(500);
            
            List<WebElement> selectedOptions = select.getAllSelectedOptions();
            System.out.println("\n=====================================");
            System.out.println("Selected Colors:");
            System.out.println("-------------------------------------");
            for (WebElement option : selectedOptions) {
                System.out.println("✓ " + option.getText());
            }
            System.out.println("=====================================");
            
            Thread.sleep(2000);
            
            System.out.println("\nDeselecting 'Red'...");
            select.deselectByVisibleText("Red");
            Thread.sleep(1000);
            
            System.out.println("Deselecting all...");
            select.deselectAll();
            Thread.sleep(1000);
            
            
            System.out.println("\nSelecting ALL colors:");
            for (WebElement option : allOptions) {
                select.selectByVisibleText(option.getText());
                System.out.println("Selected: " + option.getText());
                Thread.sleep(300);
            }
            
        } finally {
            Thread.sleep(3000);
            driver.quit();
        }
    }
}