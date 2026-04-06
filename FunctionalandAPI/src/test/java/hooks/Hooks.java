package hooks;

import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.DriverFactory;
import utils.ScreenshotUtil;

public class Hooks {

    @Before
    public void setup() {
        DriverFactory.getDriver();
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            scenario.attach(screenshot, "image/png", "Failed Screenshot");
        } else {
            String path = ScreenshotUtil.takeScreenshot(
                    DriverFactory.getDriver(),
                    scenario.getName()
            );
            System.out.println("Screenshot saved at: " + path);
        }

        DriverFactory.quitDriver();
    }
}