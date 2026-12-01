import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Credentials {
            public static void main(String[] args) {
                WebDriver driver;
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                driver.get("https://www.github.com/login");
                driver.findElement(By.id("login_field")).sendKeys("snehi1018");
                driver.findElement(By.id("password")).sendKeys("Snehi@1018");
                driver.findElement(By.name("commit")).submit();


            }
        }
