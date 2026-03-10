package TESTNG_PRGRM;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TESTNG_ANNOTATIONS {

@Test 
public void test1() {
	System.out.println("Test Case 1");
}
@Test 
public void test2() {
	System.out.println("Test Case 2");
}
@BeforeMethod 
public void beforeMethod() {
	System.out.println("Before Method");
}
@AfterMethod
public void afterMethod() {
	System.out.println("After Method");
}
@BeforeClass
public void beforeClass() {
	System.out.println("Before Class");
}
@AfterClass
public void afterClass() {
	System.out.println("After Calss");
}
@BeforeTest
public void beforeTest() {
	System.out.println("Before Test");
}
@AfterSuite
public void afterSuite() {
	System.out.println("After Suite");
}

	
}


