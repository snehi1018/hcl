import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class screenshot {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://www.instagram.com");

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File folder = new File("actual");

            if (!folder.exists()) {
                folder.mkdirs();
            }

            File actual = new File(folder, "google.png");

            FileHandler.copy(source, actual);

            System.out.println("Screenshot captured successfully!");
            System.out.println("Saved at: " + actual.getAbsolutePath());

            File expectedFile = new File("expected/google.png");

            if (!expectedFile.exists()) {
                System.out.println("Reference screenshot not found!");
                return;
            }

            BufferedImage expected =
                    ImageIO.read(expectedFile);

            BufferedImage actualImage =
                    ImageIO.read(actual);

            if (expected.getWidth() != actualImage.getWidth()
                    || expected.getHeight() != actualImage.getHeight()) {

                System.out.println("FAIL: Image dimensions differ!");
                return;
            }

            boolean match = true;

            for (int y = 0; y < expected.getHeight(); y++) {
                for (int x = 0; x < expected.getWidth(); x++) {

                    if (expected.getRGB(x, y)
                            != actualImage.getRGB(x, y)) {
                        match = false;
                        break;
                    }
                }

                if (!match) break;
            }

            if (match) {
                System.out.println("PASS: Screenshots match!");
            } else {
                System.out.println("FAIL: Visual differences found!");
            }

        } finally {

        }
    }
}