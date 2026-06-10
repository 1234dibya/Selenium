package demo;

import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;

public class TogetWindowsHandles {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		String parentIds = driver.getWindowHandle();//to get parent id of the windows
		System.out.println(parentIds);
		Thread.sleep(2000);
		Set<String> allWindowIds = driver.getWindowHandles();//to get both parent id and child id of the windows
		System.out.println(allWindowIds);
		allWindowIds.remove(parentIds);//to remove parent id
		for(String id:allWindowIds) {
			driver.switchTo().window(id);
			driver.close();
			Thread.sleep(2000);
		}
		

	}

}
