package pune;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/login");
		Home h=new Home(driver);
		h.getLoginLink();
		Login l=new Login(driver);
		l.getEmailTextfield().sendKeys("dibya1@gmail.com");
		l.getPasswordTextfield().sendKeys("Dibya@1234");
		l.getLoginButton().click();
	}
}
