package Sel1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AiHistory {
	public static void main (String[] args) {
		
		ChromeDriver driver = new ChromeDriver();
		
		driver.get("https://www.wikipedia.org/"); //url navigation
		
		driver.manage().window().maximize(); //maximize
		
		WebElement searchInput = driver.findElement(By.id("searchInput"));
		searchInput.sendKeys("Artificial Intelligence");
		searchInput.sendKeys(Keys.ENTER);
		//searchInput.submit();
		
		//driver.findElement(By.xpath(//*[@id="toc-History"]/a/div);
		
		WebElement historySection = driver.findElement(By.xpath("//li[@id='ca-history']"));
		historySection.click();
		
		WebElement sectionTitle = driver.findElement(By.xpath("//li[@id='ca-history']"));
		String titletext = sectionTitle.getText();
		
		System.out.println("Title of the 'History' section:" + titletext);
		
	}
	
	

}
