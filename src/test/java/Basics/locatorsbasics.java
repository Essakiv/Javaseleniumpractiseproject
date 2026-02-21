package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class locatorsbasics {

    public static void main(String[] args) throws InterruptedException {
     
        WebDriver driver = new ChromeDriver();
        
        
        driver.get("https://www.demoblaze.com/index.html");
        driver.manage().window().maximize();
        
        Thread.sleep(3000);
   
        List<WebElement> allLinks = driver.findElements(By.tagName("a"));
        
        System.out.println("============ LINKS ============");
        System.out.println("Total number of links: " + allLinks.size());
        System.out.println();
        
        for (int i = 0; i < allLinks.size(); i++) {
            String text = allLinks.get(i).getText();
            String href = allLinks.get(i).getAttribute("href");
            System.out.println("Link " + (i + 1) + ": " + text + " --> " + href);
        }
        
        System.out.println();
  
        List<WebElement> allImages = driver.findElements(By.tagName("img"));
        
        System.out.println("============ IMAGES ============");
        System.out.println("Total number of images: " + allImages.size());
        System.out.println();
        
        for (int i = 0; i < allImages.size(); i++) {
            String src = allImages.get(i).getAttribute("src");
            System.out.println("Image " + (i + 1) + ": " + src);
        }
        
        System.out.println();
  
        System.out.println("============ CLICK PRODUCT ============");
      
        System.out.println("Clicking 'Samsung galaxy s6' using linkText...");
        WebElement product1 = driver.findElement(By.linkText("Samsung galaxy s6"));
        product1.click();
        
        Thread.sleep(2000);
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Page URL: " + driver.getCurrentUrl());
   
        driver.navigate().back();
        Thread.sleep(2000);
        
        System.out.println();
        System.out.println("Clicking 'Nokia' using partialLinkText...");
        WebElement product2 = driver.findElement(By.partialLinkText("Nokia"));
        product2.click();
        
        Thread.sleep(2000);
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Page URL: " + driver.getCurrentUrl());
    
        driver.quit();
        
        System.out.println();
        System.out.println("============ TEST COMPLETED ============");
    }
}