package com.example.Meeting_Clone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {

    public static void main(String[] args) throws InterruptedException {

        
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        
        driver.get("http://localhost:8080/loginpage");
        driver.manage().window().maximize();

        Thread.sleep(2000);

        
        WebElement email = driver.findElement(By.id("email"));
        WebElement password = driver.findElement(By.id("password"));

        
        email.sendKeys("test@example.com");
        password.sendKeys("123456");

       
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(5000);

        System.out.println("Login Test Executed");

        driver.quit();
    }
}