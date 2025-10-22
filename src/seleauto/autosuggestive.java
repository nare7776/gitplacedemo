package seleauto;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestive {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chromedriver", "C:\\Program Files\\chrome driver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys("in");
		Thread.sleep(1000);
		List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		// in the above line whatever options we get when we give input, should be stored in a variable and also it has a return type//
		Thread.sleep(2000);
		
		for(WebElement option:options) {
			//for every iterate in options pick one option which is a web element//
		   if(option.getText().equalsIgnoreCase("India")) {
			   option.click();
			   break;
		   }
			
		}


	}

}
