package assignment;

import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate_Carlifornia {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.californiaburrito.in/");
		driver.manage().window().maximize();
		String urlOfWebpage = driver.getCurrentUrl();
		System.out.println(urlOfWebpage);
		driver.close();

	}

}
