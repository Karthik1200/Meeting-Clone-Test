package com.example.Meeting_Clone;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class JoinMeeting {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("http://localhost:8080/lobby");

        driver.findElement(By.id("roomID")).sendKeys("ROOM123");

        driver.findElement(By.id("joinBtn")).click();

        Thread.sleep(5000);

        driver.quit();
    }
}