package demo;

import org.openqa.selenium.chrome.ChromeDriver;

public class ToCaptureTitle {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		String titleOfWebpage = driver.getTitle();//capture title
		System.out.println(titleOfWebpage);

	}

}
