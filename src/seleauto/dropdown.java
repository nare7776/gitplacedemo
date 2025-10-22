package seleauto;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


public class dropdown {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chromedriver", "C:\\Program Files\\chrome driver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).click();
		Thread.sleep(1000);
		Assert.assertFalse(driver.findElement(By.cssSelector(" [id*='SeniorCitizenDiscount']")).isSelected());
		//System.out.println(driver.findElement(By.cssSelector(" [id*='SeniorCitizenDiscount']")).isSelected());
		driver.findElement(By.cssSelector(" [id*='SeniorCitizenDiscount']")).click();
		Thread.sleep(1000);
		Assert.assertTrue(driver.findElement(By.cssSelector(" [id*='SeniorCitizenDiscount']")).isSelected());
		//System.out.println(driver.findElement(By.cssSelector(" [id*='SeniorCitizenDiscount']")).isSelected());
		System.out.println(driver.findElements(By.cssSelector(" [type='checkbox']")).size());
		Thread.sleep(1000);
		
		
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(1000);
	
		/*for(int i=1;i<9;i++) {
		driver.findElement(By.id("hrefIncAdt")).click();
		Thread.sleep(1000);
		}*/
		
		int i=1;
		while(i<9) {
			driver.findElement(By.id("hrefIncAdt")).click();
			i++;
			
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "9 Adult");
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		

	}

}
