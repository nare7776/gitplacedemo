package seleauto;

import java.util.Arrays;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class insecurecertfs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions options = new ChromeOptions();
		options.setAcceptInsecureCerts(true);
		//refer - https://developer.chrome.com/docs/chromedriver/capabilities
		// for blocking popups like allow location
		//options.setExperimentalOption("excludeSwitches",Arrays.asList("disable-popup-blocking"));
		
		WebDriver driver = new ChromeDriver(options);

		driver.get("https://expired.badssl.com/");
	
		System.out.print(driver.getTitle());

	}

}
