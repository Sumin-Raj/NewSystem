package webfirefox;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Webfirefox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Stc first demo test using main method");
		System.setProperty("webdriver.gecko.driver","C:\\Users\\hp\\Downloads\\geckodriver-v0.26.0-win64\\geckodriver.exe");
		WebDriver driver=new FirefoxDriver();
		driver.get("https://www.amazone.in");
	}

}



//If WE Using Fire Fox

//gecko.driver 
//geckodriver.exe
//FirefoxDriver