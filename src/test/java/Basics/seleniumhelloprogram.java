package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumhelloprogram {
    
    public static void main(String[] args) {
        
        WebDriver driver = new ChromeDriver();
        
        driver.get("https://www.yahoo.com");
        driver.manage().window().maximize();
        
    
        WebElement searchBox = driver.findElement(By.id("ybar-sbq"));
        
       
        searchBox.sendKeys("Selenium WebDriver");
        
       
        searchBox.sendKeys(Keys.ENTER);
        
        System.out.println("Page Title: " + driver.getTitle());
        System.out.println("Current URL: " + driver.getCurrentUrl());
        
        driver.quit();
        
        System.out.println("Test Completed Successfully!");
    }
}