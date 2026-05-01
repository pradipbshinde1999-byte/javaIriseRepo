package testNgPrograms;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class TestClassTimeoutEx 
{
	@BeforeClass
	public void BeforeClass()
	{
		System.out.println("BeforeClass TestClass1");
	}
	
	@BeforeMethod
	public void BeforeMethod()
	{
		System.out.println("BeforeMethod TestClass1");
	}
	
	@Test  
	public void TestA()
	{
		System.out.println("TestA TestClass1");
	}
	
	@Test 
	public void TestB()
	{
		System.out.println("TestB TestClass1");
	}
	
	@Test (timeOut=3000)  //if test case is run during 3 seconds it will pass otherwise fail
	public void TestF() throws InterruptedException
	{
		System.out.println("TestF TestClass1");
	//	Thread.sleep(4000); //here it gives the time 4 sec that time test case is fail..
	}
	@AfterMethod
	public void AfterMethod()
	{
		System.out.println("AfterMethod TestClass1");
	}
	@AfterClass
	public void AfterClass()
	{
		System.out.println("AfterClass TestClass1");
	}
}
