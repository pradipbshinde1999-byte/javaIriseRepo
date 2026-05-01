 package testNgPrograms;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

  //this class is only for understanding the groups in testSuits...
public class TestClassSuitGroup1 {

	@BeforeClass
	public void BeforeClass()
	{
		System.out.println("BeforeClass TestClassSuitGroup1");
	}
	
	@BeforeMethod
	public void BeforeMethod()
	{
		System.out.println("BeforeMethod TestClassSuitGroup1");
	}
	
	@Test (groups = {"Sanity"})
	public void TestA()
	{
		System.out.println("TestA TestClassSuitGroup1");
	}
	
	@Test (groups = {"Sanity","Regression"})
	public void TestB()
	{
		System.out.println("TestB TestClassSuitGroup1");
	}
	
	@Test (groups = {"Regression"})
	public void TestF()
	{
		System.out.println("TestF TestClassSuitGroup1");
	}
	@AfterMethod
	public void AfterMethod()
	{
		System.out.println("AfterMethod TestClassSuitGroup1");
	}
	@AfterClass
	public void AfterClass()
	{
		System.out.println("AfterClass TestClassSuitGroup1");
	}

}
