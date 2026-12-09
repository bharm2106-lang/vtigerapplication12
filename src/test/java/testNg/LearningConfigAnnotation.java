package testNg;

import org.testng.annotations.Test;

import com.vtiger.BaseClassUtility.BaseClass;

public class LearningConfigAnnotation extends BaseClass{
	
	@Test
	public void test ()
	{
		System.out.println("test method executed");
	}
	
	@Test
	public void test1 ()
	{
		System.out.println("test1 method executed");
	}

}
