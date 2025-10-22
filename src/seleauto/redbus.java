package seleauto;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class redbus {
	    	public static void main(String[] args) throws InterruptedException {

	    		ChromeOptions chromeOptions = new ChromeOptions();

	    		chromeOptions.addArguments("--start-maximized");

	    		// I want to launch the browser!!! ChromeBrowser

	    		WebDriver wd = new ChromeDriver (chromeOptions);

	    		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds (30));


	    		wd.get("https://www.redbus.in");


	    		By sourceButtonLocator = By.xpath("//div[contains(@class,\"srcDestWrapper\")and @role=\"button\"]");



	    		WebElement sourceButton = wait.until (ExpectedConditions.visibilityOfElementLocated (sourceButtonLocator));

	    		sourceButton.click();



	    		By searchSuggestionSectionLocator = By.xpath("//div[contains(@class,\"searchSuggestionWrapper\")]"); wait.until(ExpectedConditions.visibilityOfElementLocated (searchSuggestionSectionLocator));

	    		WebElement searchTextBoxElement = wd.switchTo().activeElement(); // give me that textbox!!

	    		searchTextBoxElement.sendKeys("Hyderabad");
	    		
	    	}
	    	
}