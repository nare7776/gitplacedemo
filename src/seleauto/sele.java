package seleauto;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class sele {
	
	public static void main(String[] args) {
		
		
		
		System.setProperty("webdriver.chromedriver", "C:\\Program Files\\chrome driver.exe");
		WebDriver driver1 = new ChromeDriver();
		
		System.setProperty("webdriver.edgedriver", "C:\\Program Files\\edge driver.exe");
		WebDriver driver = new EdgeDriver();
		
		
		driver1.get("https://rahulshettyacademy.com/");
		System.out.println(driver1.getTitle());
		System.out.println(driver1.getCurrentUrl());
		
		
		driver.get("https://rahulshettyacademy.com/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		
		
	}

}
