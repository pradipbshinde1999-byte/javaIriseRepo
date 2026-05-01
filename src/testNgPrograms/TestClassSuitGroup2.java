package testNgPrograms;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestClassSuitGroup2 
{
	@BeforeClass
	public void BeforeClass()
	{
		System.out.println("BeforeClass TestClassSuitGroup2");
	}
	
	@BeforeMethod
	public void BeforeMethod()
	{
		System.out.println("BeforeMethod TestClassSuitGroup2");
	}
	
	@Test (groups = {"Regression"})
	public void TestA()
	{
		System.out.println("TestA TestClassSuitGroup2");
	}
	
	@Test (groups = {"Sanity"})
	public void TestB()
	{
		System.out.println("TestB TestClassSuitGroup2");
	}
	
	@Test (groups = {"Sanity","Regression"})
	public void TestF()
	{
		System.out.println("TestF TestClassSuitGroup2");
	}
	@AfterMethod
	public void AfterMethod()
	{
		System.out.println("AfterMethod TestClassSuitGroup2");
	}
	@AfterClass
	public void AfterClass()
	{
		System.out.println("AfterClass TestClassSuitGroup2");
	}
}
