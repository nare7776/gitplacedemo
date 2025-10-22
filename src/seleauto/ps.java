package seleauto;

import org.testng.annotations.BeforeMethod;

public class ps {
	
	public void dothis() {
		System.out.println("i am here");
	}
	
	@BeforeMethod
	public void beforetestrun() {
		
		System.out.println("run me first");
		System.out.println("i am here");
		
	}
	

}
