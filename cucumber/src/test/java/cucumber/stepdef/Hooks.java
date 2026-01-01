package cucumber.stepdef;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

	@Before
	public void beforeSc()
	{
		System.out.println("this before scenerio");	
	}
	
	@After
	public void afterSc()
	{
		System.out.println("this after scenario");
	}
	
}
