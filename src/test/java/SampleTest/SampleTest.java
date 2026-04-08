package SampleTest;

import org.testng.annotations.Test;

public class SampleTest {
	@Test
	public static void given() {
		System.out.println("execute given method");
	}
	
	public static void when() {
		System.out.println("executed when method");
	}
	
	public static void then() {
		System.out.println("executed then method");
	}

}
