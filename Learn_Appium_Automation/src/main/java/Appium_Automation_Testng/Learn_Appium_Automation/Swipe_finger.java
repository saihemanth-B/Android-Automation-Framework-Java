package Appium_Automation_Testng.Learn_Appium_Automation;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import io.appium.java_client.android.AndroidDriver;

public class Swipe_finger {
	public static AndroidDriver driver;
	
	
	//swipe left to right 
	
	public void swipeLeft() 
	{
	    int width = driver.manage().window().getSize().width;
	    int height = driver.manage().window().getSize().height;

	    int startX = (int) (width * 0.8);
	    int endX = (int) (width * 0.2);
	    int y = height / 2;

	    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	    Sequence swipe = new Sequence(finger, 0); // use 0 or any sequence id

	    swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
	    swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	    swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), endX, y));
	    swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	    driver.perform(Arrays.asList(swipe));
	}


}
