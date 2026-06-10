package assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate_Kalki {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.kalkifashion.com/");
		driver.manage().window().maximize();
		String titleOf = driver.getTitle();
		System.out.println(titleOf);
		driver.close();

	}

}
