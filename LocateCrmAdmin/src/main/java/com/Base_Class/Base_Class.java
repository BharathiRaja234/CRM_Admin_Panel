package com.Base_Class;



import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_Class {

	public static WebDriver driver;
	
	public static  WebDriver Browser_Launch() {
		WebDriverManager.chromedriver().setup();
		return driver = new ChromeDriver();
		
	}
	
	
	public static void maximize() {
		driver.manage().window().maximize();
		
	}
	public static void  implicitwait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		

	}
	public void waitforClick(WebElement element) {
		 WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		
	}	
		
	public  void sendkeys(WebElement webelement,String s) {
		webelement.sendKeys(s);
	}
    public static  void click(WebElement cl) {
    	cl.click();

	}
   public static  void clear(WebElement element) {
	   
	element.clear();

}
	public boolean isElementDisplayed (WebElement element) {
		
		return element.isDisplayed();

	
}

	public void selecyByVisibletext(WebElement element,String text) {
		
		Select s=new Select(element);
		s.selectByVisibleText(text);
	}
   public void selectByValue(WebElement element,String Value) {
	   Select s=new Select(element);
	   s.selectByValue(Value);
	   
   }
	
   public  void selectByIndex(WebElement element,int index) {
	   Select s=new Select(element);
	   s.selectByIndex(index);

}
	public boolean isMultiple(WebElement element) {
		Select s =new Select(element);
		return s.isMultiple();
		
	}
	
	public void mouseHobver(WebElement element) {
		Actions act=new Actions(driver);
		act.moveToElement(element).perform();
		
	}

	
	public void scrollUp(WebElement scrollup) {
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,3000)", scrollup);
		

	}
	
	public void pagescrollDown(WebElement scrolldown) {
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,2500)", scrolldown);
	
	}
	
	public void scrolltoElement(WebElement element) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		
		
	}
	public void jsClick(WebElement element) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",element);
		
	}
	public void navigateBack() {
		driver.navigate().back();

	}
	public void navigateForward() {
		driver.navigate().forward();
	}
	public void refresh() {
		driver.navigate().refresh();
	}
	

	
	
	
	
	
	
}
