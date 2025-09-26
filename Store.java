package Sel1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Store {
	
public static void main (String[] args) {
	
	ChromeDriver driver = new ChromeDriver();
	
	driver.get("https://www.demoblaze.com/"); //url navigation
	
	driver.manage().window().maximize(); //maximize
	
	String S = driver.getTitle();
	//System.out.println(S);
	
	if(S.equals("STORE")) {
		System.out.println("Page landed on correct website");
	}else {
		System.out.println("Page not landed on correct website");
	}
	
	
	}
}
