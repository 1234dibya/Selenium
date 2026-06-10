package dataDriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demowebshop {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./testData/demowebshop.properties");
		Properties prop=new Properties(); 
		prop.load(fis);
		
		String URL = prop.getProperty("url");
		//String Gender = prop.getProperty("gender");
		String firstname = prop.getProperty("firstname");
		String lastname = prop.getProperty("lastname");
		String email = prop.getProperty("email");
		String Password = prop.getProperty("password");
		String Confirmpassword = prop.getProperty("confirmpassword");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys(firstname);
		driver.findElement(By.id("LastName")).sendKeys(lastname);
		driver.findElement(By.id("Email")).sendKeys(email);
		driver.findElement(By.id("Password")).sendKeys(Password);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(Confirmpassword);
		driver.findElement(By.id("register-button")).click();
		
	}

}
