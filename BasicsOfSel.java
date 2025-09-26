package Sel1;

import org.openqa.selenium.firefox.FirefoxDriver;

public class BasicsOfSel {

	public static void main (String[] args) {
		
		FirefoxDriver driver = new FirefoxDriver();
		
		driver.manage().window().maximize(); //maximize
		
		driver.get("https://www.google.com/"); //url navigation
		
		System.out.println("Current URL:" + driver.getCurrentUrl());// printing url
		
		driver.navigate().refresh(); //reload
		
		driver.quit(); //closing the browser
		
		
		
	}
}
