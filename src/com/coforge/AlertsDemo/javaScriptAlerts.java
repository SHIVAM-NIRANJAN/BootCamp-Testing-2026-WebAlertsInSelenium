package com.coforge.AlertsDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class javaScriptAlerts {
@Test
	public void TestPopus() {
	ChromeDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://the-internet.herokuapp.com/javascript_alerts");
	
	System.out.println("First.......................");
	driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();
	driver.switchTo().alert().accept();
    String result = driver.findElement(By.cssSelector("#result")).getText();
    System.out.println(result);
    Assert.assertEquals("You successfully clicked an alert", result);
    
    
    System.out.println("Second.......................");
    driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
	driver.switchTo().alert().dismiss();
    String result2 = driver.findElement(By.cssSelector("#result")).getText();
    System.out.println(result2);
    Assert.assertEquals("You clicked: Cancel", result2);
    
    System.out.println("Third.......................");
    driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
	driver.switchTo().alert().accept();
    String result3 = driver.findElement(By.cssSelector("#result")).getText();
    System.out.println(result3);
    Assert.assertEquals("You clicked: Ok", result3);
    
    System.out.println("Fourth.......................");
    driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
    driver.switchTo().alert().sendKeys("Hello");
    driver.switchTo().alert().accept();
    String result4 = driver.findElement(By.cssSelector("#result")).getText();
    System.out.println(result4);
    Assert.assertEquals("You entered: Hello", result4);
    
    
    System.out.println("..................Done.......................");
    
    
    	driver.quit();	
	}

}
