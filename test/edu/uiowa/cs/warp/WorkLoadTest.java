/**
 * 
 */
package edu.uiowa.cs.warp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Timeout;
import java.util.concurrent.TimeUnit;

import java.util.List;
/**
 * 
 */
//600 millisecond timeout for all tests 
@Timeout(value= 1000, unit = TimeUnit.MILLISECONDS)

class WorkLoadTest {
	Options myOptions;
	WorkLoad myWorkLoad;
		
	
	/**
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	/**
	 * @throws java.lang.Exception
	 */
	@BeforeEach
	void setUp() throws Exception {
		myOptions= new Options();
		myWorkLoad= new WorkLoad(myOptions);
		
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterEach
	void tearDown() throws Exception {
	}

	//@Test
	//void test() {
	//	fail("Not yet implemented");
	//}

	
//Part a) setFlowsInDMorder()
/*
	@Test
	void test_setFlowsInDMorder() {
		myWorkLoad.addFlow("A1");
		myWorkLoad.setFlowDeadline("A1", 75);
		myWorkLoad.setFlowPriority("A1", 0);
		
		
		myWorkLoad.addFlow("B1");
		myWorkLoad.setFlowDeadline("B1", 100);
		myWorkLoad.setFlowPriority("B1", 0);
		
		
		myWorkLoad.setFlowsInDMorder();
		
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		ArrayList<String> expectedOrder = new ArrayList<>();
	    expectedOrder.add("A1");
	    expectedOrder.add("B1");

		
		assertEquals(expectedOrder,myTestArray);
	}
*/
	
//Part b) getFlowNamesInPriorityOrder
	
	@Test
	void test1_getFlowNamesInPriorityOrder_afterSettingFlowNames() {
		ArrayList<String> myFlowNames = new ArrayList<>();
		myFlowNames.add("first");
		myFlowNames.add("second");
		
		myWorkLoad.setFlowNamesInPriorityOrder(myFlowNames);
		
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		
		              //expected, actual
		assertEquals(myFlowNames, myTestArray, "Method didn't retrieve the ArrayList that was set");
		
	}
	
	
	//Example in class to see how we would use assertNotEquals
	/*
	@Test
	void shouldFail_when_GetFlowNamesInPriorityOrder_isDifferent() {
		ArrayList<String> myFlowNames = new ArrayList<>();
		myFlowNames.add("first");
		myFlowNames.add("second");
		
		ArrayList<String> myIncorrectFlowNames = new ArrayList<>();
		myFlowNames.add("wrong first");
		myFlowNames.add("wrong second");
		
		myWorkLoad.setFlowNamesInPriorityOrder(myIncorrectFlowNames);
		
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		assertNotEquals(myFlowNames, myTestArray);	
	}
	*/
	
	//test getFlowNamesInPriorityOrder with empty list
	@Test
	void test2_getFlowNamesInPriorityOrder_withEmptyArrayList() {
		ArrayList<String> myFlowNames = new ArrayList<>();
		
		myWorkLoad.setFlowNamesInPriorityOrder(myFlowNames);
		
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		assertEquals( new ArrayList<>() , myTestArray);
	}
	
	
	
	

}
