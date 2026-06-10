package assignment;

import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.chrome.ChromeDriver;

public class Giallozafferaneo {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.giallozafferano.com/");
		driver.manage().window().maximize();
		Navigation nav = driver.navigate();
		nav.back();
		nav.forward();
		driver.navigate().refresh();
		driver.close();
		

	}

}
