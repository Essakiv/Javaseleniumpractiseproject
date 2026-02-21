package Basics;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Getallelements {

    public static void main(String[] args) {
        
        long startTime = System.currentTimeMillis();
        
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        
        try {
            System.out.println("═══════════════════════════════════════");
            System.out.println("   MONEYCONTROL - ALL 'C' COMPANIES");
            System.out.println("═══════════════════════════════════════\n");
            
            
            driver.get("https://www.moneycontrol.com/india/stockpricequote/C");
            System.out.println("✅ Opened: " + driver.getCurrentUrl());
            
            
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//table//tr")));
            System.out.println("✅ Page loaded");
            
            
            List<WebElement> links = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//table//a")));
            
            System.out.println("✅ Total links found: " + links.size());
            
            
            System.out.println("\n─────────────────────────────────────────");
            System.out.println("   COMPANIES STARTING WITH 'C'");
            System.out.println("─────────────────────────────────────────\n");
            
            int count = 0;
            for (WebElement link : links) {
                String text = link.getText().trim();
                if (!text.isEmpty()) {
                    count++;
                    System.out.println(count + ". " + text);
                }
            }
            
            
            long totalTime = (System.currentTimeMillis() - startTime) / 1000;
            
            System.out.println("\n═══════════════════════════════════════");
            System.out.println("✅ Total Companies: " + count);
            System.out.println("✅ Time Taken: " + totalTime + " seconds");
            System.out.println("═══════════════════════════════════════");
            
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("\n🔒 Browser closed");
        }
    }
}