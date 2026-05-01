package testNgPrograms;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClassInvocationCountEx 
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
	
	@Test  (enabled=false)  //this method is used to skip that test case..mesns test a is not visible..
	public void TestA()
	{
		System.out.println("TestA TestClass1");
	}
	
	@Test 
	public void TestB()
	{
		System.out.println("TestB TestClass1");
	}
	//we can use invocationCount and priority at one time
	@Test (invocationCount=4,priority=1)   //the invocation count will print a that perticular test case 4 times
	public void TestF()         //whatever no. will print you entered
	{
		System.out.println("TestF TestClass1");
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
