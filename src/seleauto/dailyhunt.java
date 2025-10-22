package seleauto;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;
import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class dailyhunt {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://dhcreator.dailyhunt.in/app/post/list");
		driver.findElement(By.className("nsm7Bb-HzV7m-LgbsSe-bN97Pc-sM5MNb")).click();
		Set<String> windows = driver.getWindowHandles(); //[parentid,childid]
		Iterator<String> it = windows.iterator();
		String parentid = it.next();
		String childid = it.next();
		
		driver.switchTo().window(childid);
		//driver.get("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Faccounts.google.com%2Fgsi%2Fselect%3Fclient_id%3D17344308122-57t2752ntmubsmqvi2llcjplapqqmrsd.apps.googleusercontent.com%26ux_mode%3Dpopup%26ui_mode%3Dcard%26as%3DN2SWBr9ijUYRv7PvO3lvbQ%26channel_id%3D4345e4b62864e36cc247f6f4c2a87f5892d2785816ceee88fa061838a4c20bce%26origin%3Dhttps%3A%2F%2Fdhcreator.dailyhunt.in&faa=1&ifkv=ARpgrqdGKyxFKm2q5Ji3BDIISIPx_Y_sKL3wIoogCZSp-TESCcd9vWFmuFWKjTdcuBsjaQTO4i4pNw&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S1275153975%3A1726987366576375&ddm=0");
		driver.findElement(By.id("identifierId")).sendKeys("suribabuallada123@gmail.com");
		driver.findElement(By.xpath("//span[@jsname='V67aGc']")).click();
		
	    
		

	}

}
