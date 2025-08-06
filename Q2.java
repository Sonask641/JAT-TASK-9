package Task9SeleniumLocator;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q2 {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/");
		String actualTitle = driver.getTitle();
		Thread.sleep(2000);
		if(actualTitle.equals("STORE")){
			System.out.println("Page landed on correct website");
			
		} else {
			System.out.println("page not landed on correect website");
		}
		driver.quit();	}

}
