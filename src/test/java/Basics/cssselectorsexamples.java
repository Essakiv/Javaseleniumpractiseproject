package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssselectorsexamples {

    public static void main(String[] args) throws InterruptedException {
        
       
        WebDriver driver = new ChromeDriver();
        
       
        driver.get("https://www.opencart.com");
        driver.manage().window().maximize();
        
        Thread.sleep(3000);
        
      
        WebElement element1 = driver.findElement(By.cssSelector("a[data-toggle='dropdown']"));
        System.out.println("1) Tag + Attribute (Exact): " + element1.getText());
        
  
        WebElement element2 = driver.findElement(By.cssSelector("a[data-toggle*='drop']"));
        System.out.println("2) Tag + Attribute (Contains): " + element2.getText());
        
       
        WebElement element3 = driver.findElement(By.cssSelector("a[data-toggle^='drop']"));
        System.out.println("3) Tag + Attribute (Starts With): " + element3.getText());
        
        
        WebElement element4 = driver.findElement(By.cssSelector("a[data-toggle$='down']"));
        System.out.println("4) Tag + Attribute (Ends With): " + element4.getText());
        
      
        WebElement element5 = driver.findElement(By.cssSelector("a[href='#'][data-toggle='dropdown']"));
        System.out.println("5) Tag + Multiple Attributes: " + element5.getText());
        
        WebElement element6 = driver.findElement(By.cssSelector("a[aria-expanded='false']"));
        System.out.println("6) Tag + Aria Attribute: " + element6.getText());
        
       
        System.out.println();
        System.out.println("Clicking on dropdown...");
        element1.click();
        
        Thread.sleep(2000);
        
  
        driver.quit();
        
        System.out.println();
        System.out.println("Test Completed Successfully!");
    }
}