package testPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestClass {
@Test
    public void TestMethod(){
    System.out.println("Test Method Executed");
    WebDriver driver = new ChromeDriver();
    System.out.println(driver);
    driver.quit();

}

}
