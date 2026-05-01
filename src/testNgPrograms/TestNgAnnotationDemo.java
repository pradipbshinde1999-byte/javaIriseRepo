package testNgPrograms;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterClass;


public class TestNgAnnotationDemo 
{

   @BeforeClass
	public void BeforeClass()
	{
		System.out.println("BeforeClass");    //BeforeClass Is constant or fix at first position
	}
   
   @BeforeMethod
   public void BeforeMethod()
   {
	   System.out.println("BeforeMethod");
   }
   
   @Test
   public void TestA()            
   {
	   System.out.println("TestA");               //every tests inside the BeforeMethod and  AfterMethod.
   }                                             //"BeforeMethod
                                                  // TestA
                                                   //AfterMethod"    ....like that
   
   @Test
   public void TestB()
   {
	   System.out.println("TestB");    //All the tests are executed alphabatically...
   }
   
   @Test
   public void TestC()
   {
	   System.out.println("TestC");
   }
   @AfterMethod
   public void AftereMethod()
   {
	   System.out.println("AfterMethod");
   }
   
   @AfterClass
   public void AfterClass()
   {
	   System.out.println("AfterClass");   //AfterClass Is also constant or fix at last position
   }
   
   
   

}
