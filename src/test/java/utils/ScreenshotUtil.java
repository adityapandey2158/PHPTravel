package utils;

import base.BaseTest;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil extends BaseTest {

    public static String takeScreenshot(String screenshotName) {

        String timestamp =
                new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        String destination =
                "target/screenshots/" + screenshotName + "_" + timestamp + ".png";

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File target = new File(destination);

            target.getParentFile().mkdirs(); // create folder if not exists
            Files.copy(source.toPath(), target.toPath());

            System.out.println("Screenshot saved at: " + destination);

        } catch (IOException e) {
            e.printStackTrace();
        }

        return destination;
    }
}