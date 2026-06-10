package demo;

import org.openqa.selenium.chrome.ChromeDriver;


public class Basics {
	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		String chrome="https://www.amazon.in/";
		driver.get(chrome);
		String title = driver.getTitle();
		System.out.println(title);
		driver.close();
	}
}
