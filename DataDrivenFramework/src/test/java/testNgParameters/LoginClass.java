package testNgParameters;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class LoginClass {
	@Parameters({"url"})
	@Test
	public void mytest(String URL) {
		WebDriver driver= new ChromeDriver();
		driver.get(URL);
		driver.getTitle();
				
	}
	@Parameters({"url"})
	@Test
	public void mytest1(String URL) {
		WebDriver driver= new ChromeDriver();
		driver.get(URL);
				
	}
	@Parameters({"url"})
	@Test
	public void mytest2(String URL) {
		WebDriver driver= new ChromeDriver();
		driver.get(URL);
		System.out.println("My Test");
				
	}
}
