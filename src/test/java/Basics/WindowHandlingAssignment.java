package Basics ;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;
import java.util.Set;

public class WindowHandlingAssignment {
    
    static WebDriver driver;
    static WebDriverWait wait;
    
    public static void main(String[] args) throws InterruptedException {
        
        // Setup
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // Open the URL
        driver.get("https://testautomationpractice.blogspot.com/");
        System.out.println("📍 URL: " + driver.getCurrentUrl());
        
        // Get main window handle
        String mainWindowHandle = driver.getWindowHandle();
        System.out.println("🏠 Main Window ID: " + mainWindowHandle);
        
        // ============================================
        // 1) Provide some string search for it
        // ============================================
        
        // Wait for search box and enter text
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.id("Wikipedia1_wikipedia-search-input")
        ));
        searchBox.sendKeys("Selenium");
        System.out.println("🔍 Searched for: Selenium");
        
        // ✅ CORRECTED: Use correct XPath for Wikipedia search button
        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[@class='wikipedia-search-button']")
        ));
        searchButton.click();
        System.out.println("✅ Search button clicked");
        
        Thread.sleep(2000);
        
        // ============================================
        // 2) Count number of links
        // ============================================
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        System.out.println("🔗 Total number of links: " + allLinks.size());
        
        // Print first 10 link texts
        System.out.println("\n📋 First 10 Links:");
        int count = 1;
        for (WebElement link : allLinks) {
            if (count > 10) break;
            String linkText = link.getText();
            String href = link.getAttribute("href");
            if (!linkText.isEmpty() && href != null) {
                System.out.println("   " + count + ". " + linkText);
                count++;
            }
        }
        
        // ============================================
        // 3) Click on each link using for loop
        // 4) Get window ID's for every browser window
        // ============================================
        System.out.println("\n🖱️ Clicking on links and getting window IDs:");
        
        // Get links that open in new window/tab
        List<WebElement> newWindowLinks = driver.findElements(
            By.xpath("//a[@target='_blank']")
        );
        
        System.out.println("🔗 Links that open in new window: " + newWindowLinks.size());
        
        // Click on first 3 links only
        int linksToClick = Math.min(3, newWindowLinks.size());
        
        for (int i = 0; i < linksToClick; i++) {
            try {
                // Re-find elements to avoid stale element exception
                newWindowLinks = driver.findElements(By.xpath("//a[@target='_blank']"));
                
                if (i < newWindowLinks.size()) {
                    WebElement link = newWindowLinks.get(i);
                    String linkText = link.getText().isEmpty() ? "Link " + (i+1) : link.getText();
                    
                    // Scroll to element and click
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("arguments[0].scrollIntoView(true);", link);
                    Thread.sleep(500);
                    link.click();
                    
                    System.out.println("   ✅ Clicked: " + linkText);
                    Thread.sleep(1000);
                }
            } catch (Exception e) {
                System.out.println("   ⚠️ Could not click link " + (i+1) + ": " + e.getMessage());
            }
        }
        
        // Get all window handles
        Set<String> allWindowHandles = driver.getWindowHandles();
        System.out.println("\n🪟 Total Windows Open: " + allWindowHandles.size());
        
        int windowNumber = 1;
        for (String windowHandle : allWindowHandles) {
            driver.switchTo().window(windowHandle);
            System.out.println("   Window " + windowNumber + ":");
            System.out.println("      ID: " + windowHandle);
            System.out.println("      Title: " + driver.getTitle());
            System.out.println("      URL: " + driver.getCurrentUrl());
            windowNumber++;
        }
        
        // ============================================
        // 5) Close specific browser window
        // ============================================
        System.out.println("\n🚫 Closing child windows...");
        
        allWindowHandles = driver.getWindowHandles();
        
        for (String windowHandle : allWindowHandles) {
            if (!windowHandle.equals(mainWindowHandle)) {
                driver.switchTo().window(windowHandle);
                System.out.println("   ❌ Closing: " + driver.getTitle());
                driver.close();
            }
        }
        
        // Switch back to main window
        driver.switchTo().window(mainWindowHandle);
        System.out.println("\n✅ Switched back to main window: " + driver.getTitle());
        
        // Close browser
        Thread.sleep(2000);
        driver.quit();
        System.out.println("🏁 Test Completed!");
    }
}