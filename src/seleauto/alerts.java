package seleauto;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class alerts {

	public static void main(String[] args) throws InterruptedException {
		
		String text="Rahul";



		WebDriver driver = new ChromeDriver();
		
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));


		driver.get("https://rahulshettyacademy.com/AutomationPractice/");

		driver.findElement(By.id("name")).sendKeys(text);
		Thread.sleep(3000);
		
		//w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("[id='alertbtn']")));
		

		driver.findElement(By.cssSelector("[id='alertbtn']")).click();
		Thread.sleep(3000);

		System.out.println(driver.switchTo().alert().getText());

		driver.switchTo().alert().accept();
		w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.id("confirmbtn")));
		Thread.sleep(3000);

		driver.findElement(By.id("confirmbtn")).click();
		Thread.sleep(3000);
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(3000);


		driver.switchTo().alert().dismiss();



	}

}
