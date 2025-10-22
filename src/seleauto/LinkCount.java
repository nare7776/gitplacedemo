package seleauto;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("http://qaclickacademy.com/practice.php");
		System.out.println(driver.findElements(By.tagName("a")).size()); // for finding the no.of elements in entire web page
		
		WebElement footer = driver.findElement(By.id("gf-BIG"));
		System.out.println(footer.findElements(By.tagName("a")).size()); // for finding the no.of elements in footer
		
		WebElement firstcolumn = footer.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(firstcolumn.findElements(By.tagName("a")).size());
		
		for(int i=1;i<firstcolumn.findElements(By.tagName("a")).size();i++) {
			String clickonlinktab = Keys.chord(Keys.CONTROL,Keys.ENTER);
			firstcolumn.findElements(By.tagName("a")).get(i).sendKeys(clickonlinktab);
			Thread.sleep(3000);
		} //opens all the tabs
		
		 Set<String> abc =driver.getWindowHandles(); //to get all the browsers opened and store in a string //in total it returns 4 browsers
		 Iterator<String> it = abc.iterator(); //iterator helps us to switch move from one tab to another tab //since it need to move to diff browsers we need to store in a string
         //return type of iterator is Iterator<String>
		 while(it.hasNext()) {  //it.hasnext() tells if any window is present in the next tab or whether the next index is present then go move to that
			 
			 driver.switchTo().window(it.next()); //if it is present then it.next() will move to its base index 0 or it.next() actually move to next index
			 System.out.println(driver.getTitle());
		 }
    }
}
