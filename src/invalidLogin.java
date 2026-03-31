import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class invalidLogin {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		String msg = "Your username is invalid!";
		
		driver.get("https://the-internet.herokuapp.com/login");
		driver.findElement(By.id("username")).sendKeys("wrongusername");
		driver.findElement(By.id("password")).sendKeys("wrongpassword");
		driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("flash")));
		
				
		WebElement invalidusername = driver.findElement(By.id("flash"));
		String actualMsg = invalidusername.getText();
		
		System.out.println(actualMsg);
		
		Assert.assertTrue(actualMsg.contains(msg));		

	}

}
