package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Set;

public class xpathlocatorsexamples{

    public static void main(String[] args) {
        
        
        long startTime = System.currentTimeMillis();
 
        
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions actions = new Actions(driver);
        
        try {
            System.out.println("═══════════════════════════════════════");
            System.out.println("       AMAZON SIGN IN TEST");
            System.out.println("═══════════════════════════════════════\n");
            
            driver.get("https://www.amazon.in");
            System.out.println("✅ Step 1: Opened Amazon");
            System.out.println("   URL: " + driver.getCurrentUrl());
            System.out.println("   Title: " + driver.getTitle());
            
            try {
                WebElement popup = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Continue shopping')]")));
                popup.click();
                System.out.println("✅ Step 2: Clicked Continue Shopping");
            } catch (Exception e) {
                System.out.println("ℹ️  Step 2: No popup found");
            }
            WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("nav-link-accountList")));
            actions.moveToElement(account).perform();
            System.out.println("✅ Step 3: Hovered on Account & Lists");
          
            WebElement signIn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Sign in']")));
            signIn.click();
            System.out.println("✅ Step 4: Clicked Sign In");
            
            Set<String> windows = driver.getWindowHandles();
            String mainWindow = driver.getWindowHandle();
            for (String window : windows) {
                if (!window.equals(mainWindow)) {
                    driver.switchTo().window(window);
                }
            }
            System.out.println("✅ Step 5: Total tabs: " + windows.size());
            
            wait.until(ExpectedConditions.urlContains("signin"));
            System.out.println("✅ Step 6: Sign In Page Details");
            System.out.println("   URL: " + driver.getCurrentUrl());
            System.out.println("   Title: " + driver.getTitle());
            
            WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("ap_email_login")));
            emailInput.sendKeys("8056750354");
            System.out.println("✅ Step 7: Entered mobile: 8056750354");
         
            long endTime = System.currentTimeMillis();
            long totalTime = (endTime - startTime) / 1000;
            
            System.out.println("\n═══════════════════════════════════════");
            System.out.println("       TEST PASSED ✅");
            System.out.println("       Time Taken: " + totalTime + " seconds");
            System.out.println("═══════════════════════════════════════");
            
        } catch (Exception e) {
            System.out.println("\n❌ TEST FAILED: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("\n🔒 Browser closed");
        }
    }
}