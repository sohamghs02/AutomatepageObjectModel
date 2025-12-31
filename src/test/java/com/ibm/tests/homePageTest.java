package com.ibm.tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ibm.base.setupTest;
import com.ibm.pages.homePage;

public class homePageTest extends setupTest {
	homePage obj;
	  @BeforeMethod
	  public void init() {
		obj = new homePage(driver);
	  }
	  @Test
	  public void checkHomePageButton() throws InterruptedException {
		  obj.scrollToTheForm();
		  obj.enterName("Soham");
		  obj.enterEmail("sohamghs02@gmail.com");
		  obj.clickButton();
		  String expectedTitle = "Confirm you’re not a robot";
		  Thread.sleep(4000);
		  String actualTitle = obj.checkTitle();
		  assertEquals(expectedTitle, actualTitle);
	  }
}
