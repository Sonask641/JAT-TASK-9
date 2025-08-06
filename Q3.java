package Task9SeleniumLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org/");
		
		WebElement searchBox =driver.findElement(By.id("searchInput"));
		searchBox.sendKeys("Artificial Intelligence");
		searchBox.submit();
		
		Thread.sleep(2000);
		WebElement historyLink = driver.findElement(By.linkText("History"));
		historyLink.click();
		Thread.sleep(2000);
		System.out.println("section title :"+driver.getTitle());
		driver.quit();
		

	}

}
