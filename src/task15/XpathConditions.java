package task15;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class XpathConditions {
         public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver=new EdgeDriver();
		
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='name'and@class='form-control']")).sendKeys("Lakshmi Narayana");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='email'or@class='formcontro']")).sendKeys("Arjun89@gmail.com");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='male']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[@id='sunday']")).click();
		Thread.sleep(3000);
		driver.quit();

	}

}
