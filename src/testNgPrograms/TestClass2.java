package testNgPrograms;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClass2
{

	@BeforeClass
	public void BeforeClass()
	{
		System.out.println("BeforeClass TestClass2");
	}
	
	@BeforeMethod
	public void BeforeMethod()
	{
		System.out.println("BeforeMethod TestClass2");
	}
	
	@Test 
	public void TestA()
	{
		System.out.println("TestA TestClass2");
	}
	
	@Test 
	public void TestB()  //TestA is paased--TestB is failed--TestF is Skipped..
	{
		System.out.println("TestB TestClass2");
		//Assert.fail();   //but here TestB method will be failed because we use Assert.fail here
	}                   //suppose we cant use Assert.fail its run dependsOn methods..
	
	@Test  (dependsOnMethods= {"TestB"})  // dependsOnMethods will be executed first that which
	public void TestF()                    //method name gives.. i will give TestB
	{                                       //So TestB executed First 
		System.out.println("TestF TestClass2");
	}    //if we use asser.fail that perticular methd will be skipped otherwise it will passed all..
	@AfterMethod
	public void AfterMethod()
	{
		System.out.println("AfterMethod TestClass2");
	}
	@AfterClass
	public void AfterClass()
	{
		System.out.println("AfterClass TestClass2");
	}
}
