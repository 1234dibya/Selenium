package pom_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_DWS_001 {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		HomePage hp=new HomePage(driver);
		hp.getLoginLink().click();
		
		LoginPage l=new LoginPage(driver);
		l.getEmailTextfield().sendKeys("dibya@gmail.com");
		l.getPasswordTextfield().sendKeys("Dibya@1234");
		l.getLoginButton().click();
	}

}
