package popup;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Notification {

	public static void main(String[] args) {
		ChromeOptions settings=new ChromeOptions();
		settings.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(settings);
		driver.get("https://in.best-jobs-online.com/");
		driver.manage().window().maximize();
	}

}
