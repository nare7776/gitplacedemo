package seleauto;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ps2 extends ps{
	
	
	
	@Test
	public void tesrun() {
		dothis();
	}
	
	@AfterMethod
	public void lastrun() {
		System.out.println("run me last");
	}

}
