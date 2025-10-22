package seleauto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class streams {
	
	public static void main(String[] args) {
	//count the number of names starting with alphabet A in List
	//@Test
	//public void regular() {
		ArrayList<String>names = new ArrayList<String>();
		names.add("Abhijeet");
		names.add("Don");
		names.add("Alekhya");
		names.add("Adam");
		names.add("Rama");
		int count=0;
		
		for(int i=0;i<names.size();i++) {
			
			String actual = names.get(i);
			if(actual.startsWith("A")) {
				count++;
			}
		}
		System.out.println(count);
		
		
		List<Integer> values = Arrays.asList(3,4,1,1,4,6,3,5);
		
		// print unique number from the list using stream
		//sort the array and print the 3rd index
		
		List<Integer> li = values.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(li);
		System.out.println(li.get(3));
		
		
		
		
		
	}

}
	

