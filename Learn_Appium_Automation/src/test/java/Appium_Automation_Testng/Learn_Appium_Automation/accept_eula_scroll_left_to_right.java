package Appium_Automation_Testng.Learn_Appium_Automation;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Arrays;

public class accept_eula_scroll_left_to_right {
    public static AndroidDriver driver;

    @Test(priority = 1)
    public void setUp() throws MalformedURLException, InterruptedException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel 5");
        options.setUdid("0A261FDD400449");
        options.setPlatformVersion("13");
        options.setPlatformName("Android");
        options.setApp("C:\\Users\\user\\Desktop\\practice_apps\\MopriaPrintService-2.16.5-beta2-amazonAppAlpha-universal.apk");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
        System.out.println("App installed and launched successfully!");

        for (int i = 0; i < 4; i++) {
            int width = driver.manage().window().getSize().width;
            int height = driver.manage().window().getSize().height;
            int startX = (int) (width * 0.8);
            int endX = (int) (width * 0.2);
            int y = height / 2;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 0);

            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), endX, y));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            driver.perform(Arrays.asList(swipe));
        }
    }

    @Test(priority = 2)
    public void allLocators() throws InterruptedException {
        driver.findElement(By.xpath("//android.widget.HorizontalScrollView[@resource-id=\"org.mopria.printplugin:id/tab_layout\"]/android.widget.LinearLayout/android.widget.LinearLayout[2]")).click();
        Thread.sleep(4000);
        System.out.println("2nd locator clicked");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
