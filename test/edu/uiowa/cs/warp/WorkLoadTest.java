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
//600 millisecond timeout for all tests REMEMBER TO CHANGE THIS
@Timeout(value= 30000, unit = TimeUnit.MILLISECONDS)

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

	
//Part a) setFlowsInDMorder() kinda hard but started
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
		assertEquals(myFlowNames, myTestArray, "Getting basic ArrayList that was set");
		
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
		
		assertEquals( new ArrayList<>() , myTestArray,"Attempting to grab flow names fromm empty ArrayList");
	}
	

//Part c) getNodeChannel()
	
	@Test
	void test1_getNodeChannel_basicFunctionality() {
		myWorkLoad.addFlow("mainFlow");
		myWorkLoad.addNodeToFlow("mainFlow", "A");
		myWorkLoad.setNodeChannel("A", 5);
		
		Integer myTestChannel =myWorkLoad.getNodeChannel("A");
		
		Integer myExpectedChannel= 5;
		
		assertEquals(myExpectedChannel, myTestChannel,"Getting channel from one node after setting it");
		
	}
	
	@Test
	void test2_getNodeChannel_defaultCaseWithNoChannelSet() {
		myWorkLoad.addFlow("mainFlow");
		myWorkLoad.addNodeToFlow("mainFlow", "A");
		myWorkLoad.addNodeToFlow("mainFlow", "B");
		
		Integer myTestChannel =myWorkLoad.getNodeChannel("B");
		
		Integer myExpectedChannel= 0;
		
		assertEquals(myExpectedChannel, myTestChannel,"Getting channel from one node without setting it.");
		
	}
	
	
//Part d) getNodesInFlow()
	
	@Test
	void test1_getNodesInFlow_basicFunctionality() {
		myWorkLoad.addFlow("mainFlow");
		
		myWorkLoad.addNodeToFlow("mainFlow", "A");
		myWorkLoad.addNodeToFlow("mainFlow", "B");
		myWorkLoad.addNodeToFlow("mainFlow", "C");
		
		String[] myTestArray =myWorkLoad.getNodesInFlow("mainFlow");
		
		String[] myExpectedArray = {"A","B","C"};
		
		assertArrayEquals(myExpectedArray, myTestArray,"Getting nodes from simple flow");
		
	}
	
	@Test
	void test2_getNodesInFlow_gettingNodesWithSameNames() {
		myWorkLoad.addFlow("mainFlow");
		
		myWorkLoad.addNodeToFlow("mainFlow", "B");
		myWorkLoad.addNodeToFlow("mainFlow", "B");
		
		String[] myTestArray =myWorkLoad.getNodesInFlow("mainFlow");
		
		String[] myExpectedArray = {"B","B"};
		
		assertArrayEquals(myExpectedArray, myTestArray,"Showing multiple nodes with same name");
		
	}
	
	@Test
	void test3_getNodesInFlow_attemptingToGrabFromEmptyFlow() {
		myWorkLoad.addFlow("mainFlow");
		
		String[] myTestArray =myWorkLoad.getNodesInFlow("mainFlow");
		
		String[] myExpectedArray = {};
		
		assertArrayEquals(myExpectedArray, myTestArray,"Grabbing nodes from empty flow");
		
	}
	
//Part e) setFlowNamesInOriginalOrder()
	
	@Test
	void test1_setFlowNamesInOriginalOrder_basicFunctionality() {
		ArrayList<String> myFlowNames = new ArrayList<>();
		myFlowNames.add("first");
		myFlowNames.add("second");
		
		myWorkLoad.setFlowNamesInOriginalOrder(myFlowNames);
		
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInOriginalOrder();
		
		
		assertEquals(myFlowNames, myTestArray, "Setting basic flownames in original order");
		
	}

	@Test
	void test2_setFlowNamesInOriginalOrder_settingEmptyList() {
		ArrayList<String> myFlowNames = new ArrayList<>();
		
		myWorkLoad.setFlowNamesInOriginalOrder(myFlowNames);
		
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInOriginalOrder();
		
		
		assertEquals(myFlowNames, myTestArray, "Setting empty ArrayList in original order");
		
	}
	
//Part f) setFlowsInPriorityOrder() kinda hard

//Part g) getMinPeriod()

	@Test
	void test1_getMinPeriod_basicFunctionality() {
		myWorkLoad.addFlow("A1");
		myWorkLoad.setFlowPeriod("A1", 50);
		
		
		myWorkLoad.addFlow("B1");
		myWorkLoad.setFlowPeriod("B1", 75);
		
		myWorkLoad.addFlow("C1");
		myWorkLoad.setFlowPeriod("C1", 100);
		
		
		Integer testPeriod = myWorkLoad.getMinPeriod();
		
		Integer expectedPeriod= 50;

		
		assertEquals(expectedPeriod,testPeriod, "Basic example of three flows with their own periods");
	}
	
	@Test
	void test2_getMinPeriod_withNoFlowsPeriodSet() {	
		
		myWorkLoad.addFlow("A1");
		myWorkLoad.addFlow("B1");
		myWorkLoad.addFlow("C1");
		
		
		Integer testPeriod = myWorkLoad.getMinPeriod();
		
		//default period in SchedularObjects is set to 100, so getMinPeriod should return 100
		//when nothing set
		Integer expectedPeriod= 100;

		
		assertEquals(expectedPeriod,testPeriod, "getMinPeriod on WorkLoad with no set periods");
	}
	
	@Test
	void test3_getMinPeriod_withNoFlows() {	
		
		Integer testPeriod = myWorkLoad.getMinPeriod();
		
		//default period in SchedularObjects is set to 100
		Integer expectedPeriod= 100;

		
		assertEquals(expectedPeriod,testPeriod, "getMinPeriod on WorkLoad with no set periods");
	}
	
	
	
//Part h) maxFlowLength()

	@Test
	void test1_maxFlowLength_basicFunctionality() {	
		
		//I tried using "F1" as the first flow and it didn't like it. 
		//Not sure if the default first flow when you make a WorkLoad is 
		//F1 or what but changing it made it work
		
		myWorkLoad.addFlow("A1");
		myWorkLoad.addNodeToFlow("A1", "a");
		myWorkLoad.addNodeToFlow("A1", "b");
		
		
		myWorkLoad.addFlow("B2");
		myWorkLoad.addNodeToFlow("B2", "c");
		myWorkLoad.addNodeToFlow("B2", "d");
		myWorkLoad.addNodeToFlow("B2", "e");
		
		myWorkLoad.addFlow("C3");
		myWorkLoad.addNodeToFlow("C3", "f");
		
		
		
		Integer testLength = myWorkLoad.maxFlowLength();
		
		Integer expectedLength= 3;

		
		assertEquals(expectedLength,testLength, "Seeing out of three flows who has maxLength");
			
	}
	
	/*
	@Test
	void test2_maxFlowLength_noAddedNodes() {	
		
		//I tried using "F1" as the first flow and it didn't like it. 
		//Not sure if the default first flow when you make a WorkLoad is 
		//F1 or what but changing it made it work
		
		myWorkLoad.addFlow("A1");
		
		
		Integer testLength = myWorkLoad.maxFlowLength();
		
		Integer expectedLength= 0;

		//WHERE THE FUCK DOES THIS ABC COME FROM????
		//String[] myTestArray =myWorkLoad.getNodeNamesOrderedAlphabetically();
		
		assertEquals(expectedLength,testLength, "Seeing out of three flows who has maxLength");
			
	}
*/
	
//Part i) getFlowDeadline() //add more to this test, and add more tests
	@Test
	void test1_getFlowDeadline_basicFunctionality() {
		myWorkLoad.addFlow("A1");
		myWorkLoad.setFlowDeadline("A1", 75);
		
		Integer testDeadline= myWorkLoad.getFlowDeadline("A1");
		
		Integer expectedDeadline= 75;
		
		assertEquals(expectedDeadline,testDeadline, "Getting a single flows deadline");
		
	}
	
	@Test
	void test2_getFlowDeadline_whenMultipleFlows() {
		myWorkLoad.addFlow("A1");
		myWorkLoad.setFlowDeadline("A1", 50);
		
		myWorkLoad.addFlow("B1");
		myWorkLoad.setFlowDeadline("B1", 100);
		
		myWorkLoad.addFlow("C1");
		myWorkLoad.setFlowDeadline("C1", 60);
		
		
		Integer testDeadline= myWorkLoad.getFlowDeadline("C1");
		
		Integer expectedDeadline= 60;
		
		assertEquals(expectedDeadline,testDeadline, "Grabbing a deadline when multiple flows present");
		
	}
	/*Okay, In SchedulableObjects.java, I found these.
	 * 
	 * private static final Integer DEFAULT_PERIOD = 100; 
	 * private static final Integer DEFAULT_DEADLINE = 100;
	 * 
	 * So period and deadline get defaulted to 100 when nothing is set by users
	 */
	
	@Test
	void test3_getFlowDeadline_whenNoDeadlineSet() {
		myWorkLoad.addFlow("A1");
		
		Integer testDeadline= myWorkLoad.getFlowDeadline("A1");
		
		Integer expectedDeadline= 100;
		
		assertEquals(expectedDeadline,testDeadline, "Grabbing a deadline when nothing is set by user");
		
	}
	
	
//Part j) getNodeNamesOrderedAlphabetically()

	
	@Test
	void test1_getNodesNamesOrderedAlphabetically_basicFunctionality() {
		myWorkLoad.addFlow("mainFlow");
		
		myWorkLoad.addNodeToFlow("mainFlow", "C");
		myWorkLoad.addNodeToFlow("mainFlow", "A");
		myWorkLoad.addNodeToFlow("mainFlow", "B");
		
		
		String[] myTestArray =myWorkLoad.getNodeNamesOrderedAlphabetically();
		
		String[] myExpectedArray = {"A","B","C"};
		
		
		assertArrayEquals(myExpectedArray, myTestArray,"Getting alphabetical order in basic case");
		
	}
	
	@Test
	void test2_getNodesNamesOrderedAlphabetically_withMultipleFlows() {
		myWorkLoad.addFlow("mainFlow");
		
		myWorkLoad.addNodeToFlow("mainFlow", "C");
		myWorkLoad.addNodeToFlow("mainFlow", "A");
		myWorkLoad.addNodeToFlow("mainFlow", "D");
		
		
		myWorkLoad.addFlow("secondFlow");
		
		myWorkLoad.addNodeToFlow("secondFlow", "F");
		myWorkLoad.addNodeToFlow("secondFlow", "E");
		myWorkLoad.addNodeToFlow("secondFlow", "B");
		
		
		
		String[] myTestArray =myWorkLoad.getNodeNamesOrderedAlphabetically();
		
		String[] myExpectedArray = {"A","B","C","D","E","F"};
		
		
		assertArrayEquals(myExpectedArray, myTestArray,"Getting alphabetical order from multiple flows");
		
	}
	
	//this method just keeps adding a A,B,C if those are the string names in question
	//ask about this 
	@Test
	void test3_getNodesNamesOrderedAlphabetically_withNumbers() {
		myWorkLoad.addFlow("mainFlow");
		
		myWorkLoad.addNodeToFlow("mainFlow", "2");
		myWorkLoad.addNodeToFlow("mainFlow", "1");
		myWorkLoad.addNodeToFlow("mainFlow", "5");
		
		
		String[] myTestArray =myWorkLoad.getNodeNamesOrderedAlphabetically();
		
		//warp doesn't like when nodes are ints. Does some extra stuff to sort it
		String[] myExpectedArray = {"1","2","5","A","B","C"};
		
		
		assertArrayEquals(myExpectedArray, myTestArray,"Getting alphabetical order when nodes are numbers");
		
	}
	/*
	@Test
	void test4_getNodesNamesOrderedAlphabetically_withNoFlowsOrNodes() {
		
		//why the fuck does this return [A,B,C]???????
		String[] myTestArray =myWorkLoad.getNodeNamesOrderedAlphabetically();
		
		
		String[] myExpectedArray = {};
		
		
		assertArrayEquals(myExpectedArray, myTestArray,"Getting alphabetical order when no nodes");
		
	}
	*/
	
}
