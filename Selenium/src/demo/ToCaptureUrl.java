package demo;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureUrl {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		String urlofwebpage = driver.getCurrentUrl();
		System.out.println(urlofwebpage);

	}

}
