package cucumberpom.stepdef;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class MThooks {
	@Before
	public void beforeSc()
	{
		System.out.println("this is before scenerio");
	}
	@After
	public void afterSc()
	{
		System.out.println("this is after scenerio");
	}
}
