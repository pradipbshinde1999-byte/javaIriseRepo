package testNgPrograms;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
public class TestClass1 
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
	
	@Test (priority=3)  // test case priority will be executed according to numbering 
	public void TestA()
	{
		System.out.println("TestA TestClass1");
	}
	
	@Test (priority=2)
	public void TestB()
	{
		System.out.println("TestB TestClass1");
	}
	
	@Test (priority=1)
	public void TestF()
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
