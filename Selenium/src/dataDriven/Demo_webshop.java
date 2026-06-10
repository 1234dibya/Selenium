package dataDriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo_webshop {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./testData/Demo_webshop.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String URL = prop.getProperty("url");
		String GEN = prop.getProperty("gender");
		String FN = prop.getProperty("firstname");
		String LN = prop.getProperty("lastname");
		String EMAIL = prop.getProperty("email");
		String PASS = prop.getProperty("password");
		String CPASS = prop.getProperty("confirmpassword");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
		driver.findElement(By.linkText("Register")).click();
		driver.findElement(By.id("gender-male")).click();
		driver.findElement(By.id("FirstName")).sendKeys(FN);
		driver.findElement(By.id("LastName")).sendKeys(LN);
		driver.findElement(By.id("Email")).sendKeys(EMAIL);
		driver.findElement(By.id("Password")).sendKeys(PASS);
		driver.findElement(By.id("ConfirmPassword")).sendKeys(CPASS);
		driver.findElement(By.id("register-button")).click();
		
		

	}

}
