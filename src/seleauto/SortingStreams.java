package seleauto;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class SortingStreams {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		
		//click on the column
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
		//capture all web elements into list
		 List<WebElement> elementlist = driver.findElements(By.xpath("//tr/td[1]"));
		
		//capture text of all web elements into new (original) list
		 List<String> originallist = elementlist.stream().map(s->s.getText()).collect(Collectors.toList());
		
		//sort on the original list to sorted list
		 List<String> sortedlist = originallist.stream().sorted().collect(Collectors.toList());
		
		//compare original list vs sorted list
		 Assert.assertTrue(originallist.equals(sortedlist));
		 
		//scan the name column with get text go to beans and print the price
		 List<String> price;
		 
		 do
			 
		 {
			 List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));
		  price = rows.stream().filter(s->s.getText().contains("Rice"))
				 .map(s->getpriceveggie(s)).collect(Collectors.toList());
		 price.forEach(s->System.out.println(s));
		 if(price.size()<1) {
			 driver.findElement(By.cssSelector("[aria-label='Next']")).click();
		 }
		 }while(price.size()<1);
			 
		 
		 
		 
		

	}

	private static String getpriceveggie(WebElement s) {
		
		String pricevalue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		// TODO Auto-generated method stub
		return pricevalue ;
	}

}
	

