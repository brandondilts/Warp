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


//Universal timeout for all tests (10 seconds)
@Timeout(value= 10000, unit = TimeUnit.MILLISECONDS)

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
		// Create a WorkLoad object for each test. These have defaults values
		// and also are initialized with flows {F0, F1}, and flowMap with ["A","B","C"]
		myOptions= new Options();
		myWorkLoad= new WorkLoad(myOptions);
		
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterEach
	void tearDown() throws Exception {
	}

	
//Part a) setFlowsInDMorder() 


	@Test
	void test1_setFlowsInDMorder_basicFunctionality() {
		
		//First flow
		myWorkLoad.setFlowDeadline("F0", 75);
		myWorkLoad.setFlowPriority("F0", 0);
		
		//Second flow
		myWorkLoad.setFlowDeadline("F1", 100);
		myWorkLoad.setFlowPriority("F1", 0);
		
		
		//Sort
		myWorkLoad.setFlowsInDMorder();
		
		//Grab sorted version
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		//Make expected output
		ArrayList<String> expectedOrder = new ArrayList<>();
	    expectedOrder.add("F0");
	    expectedOrder.add("F1");

		
		assertEquals(expectedOrder,myTestArray, "Setting basic/simple flows in DM order");
	}
	
	
	// Seems priority is the second thing checked when deadlines match so this 
	// will check if it's implemented correctly.
	@Test
	void test2_setFlowsInDMorder_correctlyOrderedWhenFlowDeadlinesSame() {
		
		//First flow
		myWorkLoad.setFlowDeadline("F0", 100);
		myWorkLoad.setFlowPriority("F0", 20);
		
		
		//Second flow
		myWorkLoad.setFlowDeadline("F1", 100);
		myWorkLoad.setFlowPriority("F1", 0);
		
		
		//Third flow, needed to add since F0 and F1 were present by default already
		myWorkLoad.addFlow("F2");
		myWorkLoad.setFlowDeadline("F2", 100);
		myWorkLoad.setFlowPriority("F2", 10);
		
		//Sort
		myWorkLoad.setFlowsInDMorder();
		
		//Grab sorted ArrayList
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		
		//Make expected
		ArrayList<String> expectedOrder = new ArrayList<>();
	    expectedOrder.add("F1");
	    expectedOrder.add("F2");
	    expectedOrder.add("F0");
		
	    
		assertEquals(expectedOrder,myTestArray, "Ordering correctly when flow's deadlines are equal");
	}
	
	@Test
	void test3_setFlowsInDMorder_withInputFileStressTest() {
		
		//Recreate Options so we can set input file
		myOptions= new Options();
		myOptions.setInputFile("StressTest.txt");
		
		myWorkLoad= new WorkLoad(myOptions);
		
		
		//Sort
		myWorkLoad.setFlowsInDMorder();
		
		//Grab sorted version of StessTest.txt
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		//Make expected output, not sure how to make this look cleaner....
		ArrayList<String> expectedOrder = new ArrayList<>();
	    expectedOrder.add("F1");
	    expectedOrder.add("AF1");
	    expectedOrder.add("F2");
	    expectedOrder.add("AF2");
	    expectedOrder.add("F3");
	    expectedOrder.add("F4");
	    expectedOrder.add("AF4");
	    expectedOrder.add("F5");
	    expectedOrder.add("AF5");
	    expectedOrder.add("F6");
	    expectedOrder.add("F7");
	    expectedOrder.add("F8");
	    expectedOrder.add("F9");
	    expectedOrder.add("F10");
	    expectedOrder.add("AF10");
	    
		
		assertEquals(expectedOrder,myTestArray, "Setting flows in DM order from StressTest.txt");
	}
	

	
//Part b) getFlowNamesInPriorityOrder
	
	@Test
	void test1_getFlowNamesInPriorityOrder_afterSettingFlowNames() {
		
		//Make a list to set
		ArrayList<String> myFlowNames = new ArrayList<>();
		myFlowNames.add("first");
		myFlowNames.add("second");
		
		
		//Set it to private flowNamesInPriorityOrder
		myWorkLoad.setFlowNamesInPriorityOrder(myFlowNames);
		
		//See if it set
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		
		              //expected, actual
		assertEquals(myFlowNames, myTestArray, "Getting basic ArrayList that was set");
		
	}
	
	
	@Test
	void test2_getFlowNamesInPriorityOrder_withEmptyArrayList() {
		
		//Initialize empty ArrayList
		ArrayList<String> myFlowNames = new ArrayList<>();
		
		
		//Set it
		myWorkLoad.setFlowNamesInPriorityOrder(myFlowNames);
		
		
		//Grab it and compare
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		assertEquals( new ArrayList<>() , myTestArray,"Attempting to grab flow names fromm empty ArrayList");
	}
	

//Part c) getNodeChannel()
	
	@Test
	void test1_getNodeChannel_basicFunctionality() {
		
		//Make a new flow and add a node with a set channel
		myWorkLoad.addFlow("mainFlow");
		myWorkLoad.addNodeToFlow("mainFlow", "A");
		myWorkLoad.setNodeChannel("A", 5);
		
		
		//Get the channel just set
		Integer myTestChannel =myWorkLoad.getNodeChannel("A");
		
		
		//Compare to what is expected
		Integer myExpectedChannel= 5;
		
		assertEquals(myExpectedChannel, myTestChannel,"Getting channel from one node after setting it");
		
	}
	
	@Test
	void test2_getNodeChannel_defaultCaseWithNoChannelSet() {
		
		//Make a new channel and node but don't set channel
		myWorkLoad.addFlow("mainFlow");
		myWorkLoad.addNodeToFlow("mainFlow", "B");
		
		
		//Grab value and compare to expected
		Integer myTestChannel =myWorkLoad.getNodeChannel("B");
		
		Integer myExpectedChannel= 0;
		
		assertEquals(myExpectedChannel, myTestChannel,"Getting channel from one node without setting it.");
		
	}
	
	@Test
	void test3_getNodeChannel_getWhenMultipleNodesAndChannels() {
		
		//Initialize flow
		myWorkLoad.addFlow("mainFlow");
		
		//First node+channel
		myWorkLoad.addNodeToFlow("mainFlow", "Z");
		myWorkLoad.setNodeChannel("Z", 4);
		
		//Second node+channel
		myWorkLoad.addNodeToFlow("mainFlow", "X");
		myWorkLoad.setNodeChannel("X", 2);
		
		//Second node+channel
		myWorkLoad.addNodeToFlow("mainFlow", "Y");
		myWorkLoad.setNodeChannel("Y", 5);
		
		
		//Grab value and compare to expected
		Integer myTestChannel =myWorkLoad.getNodeChannel("X");
		
		Integer myExpectedChannel= 2;
		
		assertEquals(myExpectedChannel, myTestChannel,"Getting channel from one node without setting it.");
		
	}
	
	
//Part d) getNodesInFlow()
	
	@Test
	void test1_getNodesInFlow_basicFunctionality() {
		//Make new flow
		myWorkLoad.addFlow("mainFlow");
		
		//Add multiple channels to the flow
		myWorkLoad.addNodeToFlow("mainFlow", "E");
		myWorkLoad.addNodeToFlow("mainFlow", "F");
		myWorkLoad.addNodeToFlow("mainFlow", "G");
		
		//Grab the nodes in flow "mainFlow"
		String[] myTestArray =myWorkLoad.getNodesInFlow("mainFlow");
		
		//Make expected output and test against it
		String[] myExpectedArray = {"E","F","G"};
		
		assertArrayEquals(myExpectedArray, myTestArray,"Getting nodes from simple flow");
		
	}
	
	@Test
	void test2_getNodesInFlow_gettingNodesWithSameNames() {
		//Make a flow and add 2 nodes with same name "B"
		myWorkLoad.addFlow("mainFlow");
		myWorkLoad.addNodeToFlow("mainFlow", "B");
		myWorkLoad.addNodeToFlow("mainFlow", "B");
		
		//Grab flows
		String[] myTestArray =myWorkLoad.getNodesInFlow("mainFlow");
		
		//Make expected output and test against it
		String[] myExpectedArray = {"B","B"};
		
		assertArrayEquals(myExpectedArray, myTestArray,"Showing multiple nodes with same name");
		
	}
	
	@Test
	void test3_getNodesInFlow_attemptingToGrabFromEmptyFlow() {
		//Make a flow
		myWorkLoad.addFlow("mainFlow");
		
		//Then grab immediately when nothing is added yet.
		String[] myTestArray =myWorkLoad.getNodesInFlow("mainFlow");
		
		//Make empty list and test against it to make sure it can grab "nothing"
		String[] myExpectedArray = {};
		
		assertArrayEquals(myExpectedArray, myTestArray,"Grabbing nodes from empty flow");
		
	}
	
	@Test
	void test4_getNodesInFlow_withInputFileStressTest() {
		
		//Recreate Options so we can set input file
		myOptions= new Options();
		myOptions.setInputFile("StressTest.txt");
		
		myWorkLoad= new WorkLoad(myOptions);
		
		
		//Grab sorted version of StessTest.txt
		String[] myTestArray =myWorkLoad.getNodesInFlow("F9");
		
		//Make expected output, not sure how to make this look cleaner....
		String[] myExpectedArray = {"A", "B", "C", "D", "E", "J", "K", "L"};
	    
		
		assertArrayEquals(myExpectedArray, myTestArray,"Grabbing number of nodes from flow F9 in StressTest");
	}
	
	
	
	
	
	
	
	
	
	
//Part e) setFlowNamesInOriginalOrder()
	
	@Test
	void test1_setFlowNamesInOriginalOrder_basicFunctionality() {
		
		//Make an arbitrary ArrayList with some values 
		ArrayList<String> myFlowNames = new ArrayList<>();
		myFlowNames.add("first");
		myFlowNames.add("second");
		
		//Set flowNamesInOriginalOrder to that  
		myWorkLoad.setFlowNamesInOriginalOrder(myFlowNames);
		
		//Grab what we just set and test
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInOriginalOrder();
		
		
		assertEquals(myFlowNames, myTestArray, "Setting basic flownames in original order");
		
	}

	@Test
	void test2_setFlowNamesInOriginalOrder_settingEmptyList() {
		//Make an empty ArrayList
		ArrayList<String> myFlowNames = new ArrayList<>();
		
		//Set the value to the empty list
		myWorkLoad.setFlowNamesInOriginalOrder(myFlowNames);
		
		//Grab value we set and test
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInOriginalOrder();
		
		
		assertEquals(myFlowNames, myTestArray, "Setting empty ArrayList in original order");
		
	}
	
//Part f) setFlowsInPriorityOrder() 
	
	@Test
	void test1_setFlowsInPriorityOrder_basicFunctionality() {
		
		//Set first flow; should be last
		myWorkLoad.setFlowPriority("F0", 75);
				
		//Set second flow; should be first
		myWorkLoad.setFlowPriority("F1", 0);
		
		//Add extra third flow just to be sure; should be in the middle
		myWorkLoad.addFlow("F2");
		myWorkLoad.setFlowPriority("F2", 50);
		
		//Sort
		myWorkLoad.setFlowsInPriorityOrder();
		
		//Grab sorted version based on priority
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		//Make expected output and test to see if setFlowsInPriorityOrder correctly ordered
		ArrayList<String> expectedOrder = new ArrayList<>();
	    expectedOrder.add("F1");
	    expectedOrder.add("F2");
	    expectedOrder.add("F0");

		
		assertEquals(expectedOrder,myTestArray, "Ordering three simple flows in priority order");
	}
	
	
	@Test
	void test2_setFlowsInPriorityOrder_allSamePriority() {
		
		//Set first flow to 0
		myWorkLoad.setFlowPriority("F0", 0);
				
		//Set second flow to 0
		myWorkLoad.setFlowPriority("F1", 0);
		
		//Add extra third flow, also set to 0
		myWorkLoad.addFlow("F2");
		myWorkLoad.setFlowPriority("F2", 0);
		
		//Sort
		myWorkLoad.setFlowsInPriorityOrder();
		
		//Grab sorted version based on priority
		ArrayList<String> myTestArray = myWorkLoad.getFlowNamesInPriorityOrder();
		
		// Make expected output which should just be how they came in due to them all
		// having the same priority.
		ArrayList<String> expectedOrder = new ArrayList<>();
	    expectedOrder.add("F0");
	    expectedOrder.add("F1");
	    expectedOrder.add("F2");

		
		assertEquals(expectedOrder,myTestArray, "Ordering three flows with same priority");
	}
	
	
//Part g) getMinPeriod()

	@Test
	void test1_getMinPeriod_basicFunctionality() {
		//Add three flows and set each of their flowPeriods to a different value
		myWorkLoad.addFlow("A1");
		myWorkLoad.setFlowPeriod("A1", 50);
		
		myWorkLoad.addFlow("B1");
		myWorkLoad.setFlowPeriod("B1", 75);
		
		myWorkLoad.addFlow("C1");
		myWorkLoad.setFlowPeriod("C1", 100);
		
		//Grab the lowest period and set testPeriod to it
		Integer testPeriod = myWorkLoad.getMinPeriod();
		
		//Test to see if we correctly retrieve 50
		Integer expectedPeriod= 50;

		
		assertEquals(expectedPeriod,testPeriod, "Basic example of three flows with their own periods");
	}
	
	@Test
	void test2_getMinPeriod_withNoFlowsPeriodSet() {	
		
		//Make some flows with no periods set
		myWorkLoad.addFlow("A1");
		myWorkLoad.addFlow("B1");
		myWorkLoad.addFlow("C1");
		
		//Grab period
		Integer testPeriod = myWorkLoad.getMinPeriod();
		
		/* Found out as I was making this that the default period in SchedularObjects 
		 * is set to 100, so getMinPeriod should return 100 when nothing is set.
		 */
		Integer expectedPeriod= 100;

		
		assertEquals(expectedPeriod,testPeriod, "getMinPeriod on WorkLoad with no set periods");
	}
	
	@Test
	void test3_getMinPeriod_withNoFlows() {	
		
		/* Also realised during writing this that there are 2 default flows "F0" and "F1"
		 * with default nodes {"A","B","C"} with default period values of 100
		 */
		
		//Immediately grab min period without setting/adding anyting
		Integer testPeriod = myWorkLoad.getMinPeriod();
		
		//default period in SchedularObjects is set to 100 so we should expect 100 back
		Integer expectedPeriod= 100;

		
		assertEquals(expectedPeriod,testPeriod, "getMinPeriod on WorkLoad with no set periods");
	}
	
	
	
//Part h) maxFlowLength()

	@Test
	void test1_maxFlowLength_basicFunctionality() {	
		
		//Create three new flows with varying amount of additional nodes
		myWorkLoad.addFlow("A1");
		myWorkLoad.addNodeToFlow("A1", "a");
		myWorkLoad.addNodeToFlow("A1", "b");
		
		myWorkLoad.addFlow("B2");
		myWorkLoad.addNodeToFlow("B2", "c");
		myWorkLoad.addNodeToFlow("B2", "d");
		myWorkLoad.addNodeToFlow("B2", "e");
		myWorkLoad.addNodeToFlow("B2", "f");
		
		myWorkLoad.addFlow("C3");
		myWorkLoad.addNodeToFlow("C3", "g");
		
		
		/* Get the maxFlowLength from each of the 5 flows (F0 and F1 are included with their 
		 * 3 nodes, so max flow should have at least 4 to make code easier to understand)
		 */
		Integer testLength = myWorkLoad.maxFlowLength();
		
		//Make expected integer value and test
		Integer expectedLength= 4;

		
		assertEquals(expectedLength,testLength, "Seeing out of three flows who has maxLength");
			
	}
	
	
	@Test
	void test2_maxFlowLength_whenNodesHaveNumbers() {	
		
		//Add flow with multiple nodes with integers
		myWorkLoad.addFlow("A1");
		myWorkLoad.addNodeToFlow("A1", "1");
		myWorkLoad.addNodeToFlow("A1", "2");
		myWorkLoad.addNodeToFlow("A1", "3");
		myWorkLoad.addNodeToFlow("A1", "4");
		
		
		//Grab max flow
		Integer testLength = myWorkLoad.maxFlowLength();
		
		//Make our expected answer and test against it
		Integer expectedLength= 4;
		
		assertEquals(expectedLength,testLength, "Seeing maxLength with no nodes added");
			
	}
	
	@Test
	void test3_maxFlowLength_withInputFileStressTest() {
		
		//Recreate Options so we can set input file
		myOptions= new Options();
		myOptions.setInputFile("StressTest.txt");
		myWorkLoad= new WorkLoad(myOptions);
		
		
		//Grab max flow
		Integer testLength = myWorkLoad.maxFlowLength();

		
		//Make expected output
		Integer expectedLength= 8;
	    
		
		assertEquals(expectedLength,testLength, "Getting max flow length from StressTest.txt");
	}
	
	@Test
	void test4_maxFlowLength_withAddedNodesToStressTest() {
		
		//Recreate Options so we can set input file, but then add additional nodes to longer flows
		myOptions= new Options();
		myOptions.setInputFile("StressTest.txt");
		myWorkLoad= new WorkLoad(myOptions);
		
		myWorkLoad.addNodeToFlow("F9", "X");
		myWorkLoad.addNodeToFlow("F9", "Y");
		myWorkLoad.addNodeToFlow("F9", "Z");
		
		
		//Grab max flow
		Integer testLength = myWorkLoad.maxFlowLength();

		
		//Make expected output
		Integer expectedLength= 11;
	    
		
		assertEquals(expectedLength,testLength, "Getting max flow length from StressTest.txt "
													+ "after changing input file");
		
	}

	
//Part i) getFlowDeadline() 
	
	@Test
	void test1_getFlowDeadline_basicFunctionality() {
		//Add generic flow and set its deadline
		myWorkLoad.addFlow("A1");
		myWorkLoad.setFlowDeadline("A1", 75);
		
		
		//Get deadline and set testDeadline equal to it
		Integer testDeadline= myWorkLoad.getFlowDeadline("A1");
		
		//Make our expected answer and test
		Integer expectedDeadline= 75;
		
		assertEquals(expectedDeadline,testDeadline, "Getting a single flows deadline");
		
	}
	
	@Test
	void test2_getFlowDeadline_whenMultipleFlows() {
		
		//Make 3 flows with each of their own deadlines
		myWorkLoad.addFlow("A1");
		myWorkLoad.setFlowDeadline("A1", 50);
		
		myWorkLoad.addFlow("B1");
		myWorkLoad.setFlowDeadline("B1", 100);
		
		myWorkLoad.addFlow("C1");
		myWorkLoad.setFlowDeadline("C1", 60);
		
		
		//Get flowDeadline from a specific flow out of the three
		Integer testDeadline= myWorkLoad.getFlowDeadline("C1");
		
		
		//Make the answer we expect and see if it checks out
		Integer expectedDeadline= 60;
		
		assertEquals(expectedDeadline,testDeadline, "Grabbing a deadline when multiple flows present");
		
	}
	
	/* In SchedulableObjects.java, I found these.
	 * 
	 * private static final Integer DEFAULT_PERIOD = 100; 
	 * private static final Integer DEFAULT_DEADLINE = 100;
	 * 
	 * So period and deadline get defaulted to 100 when nothing is set by users.
	 * This will examine if this functionality is correct.
	 */
	@Test
	void test3_getFlowDeadline_whenNoDeadlineSet() {
		
		//Make a flow and set no deadline
		myWorkLoad.addFlow("A1");
		
		//Grab deadline
		Integer testDeadline= myWorkLoad.getFlowDeadline("A1");
		
		//Found out that all nodes by default have deadline of 100, so it should come to 100
		Integer expectedDeadline= 100;
		
		assertEquals(expectedDeadline,testDeadline, "Grabbing a deadline when nothing is set by user");
		
	}
	
	
//Part j) getNodeNamesOrderedAlphabetically()
	
/* I am not convinced this method is working correctly. Workload initializes three nodes
 * {A,B,C} to the node table and never rewrites them even when you add new ones. So 
 * whenever you try to getNodesNamesOrderedAlphabetically, it always includes them (?)
 * since it's looking at all nodes from ALL flows, not just the ones I care about. Unless 
 * you add ABC, then it doesn't overlap. It just doesn't seem correct.
*/

	@Test
	void test1_getNodesNamesOrderedAlphabetically_basicFunctionality() {
		
		//Create flow and add 3 nodes to it out of order
		myWorkLoad.addFlow("mainFlow");
		myWorkLoad.addNodeToFlow("mainFlow", "C");
	    myWorkLoad.addNodeToFlow("mainFlow", "A");
		myWorkLoad.addNodeToFlow("mainFlow", "B");
		
		//Order them alphabetically and set myTestArray equal to output
		String[] myTestArray =myWorkLoad.getNodeNamesOrderedAlphabetically();

		//Create what we expect and see if its correct
		String[] myExpectedArray = {"A","B","C"};
		
		assertArrayEquals(myExpectedArray, myTestArray,"Getting alphabetical order in basic case");
		
	}
	
	@Test
	void test2_getNodesNamesOrderedAlphabetically_withMultipleFlows() {
		//Create multiple flows with their own unique nodes
		myWorkLoad.addFlow("mainFlow");
		myWorkLoad.addNodeToFlow("mainFlow", "C");
		myWorkLoad.addNodeToFlow("mainFlow", "A");
		myWorkLoad.addNodeToFlow("mainFlow", "D");
		
		myWorkLoad.addFlow("secondFlow");
		myWorkLoad.addNodeToFlow("secondFlow", "F");
		myWorkLoad.addNodeToFlow("secondFlow", "E");
		myWorkLoad.addNodeToFlow("secondFlow", "B");
		
		
		//Order them alphabetically and set myTestArray equal to output
		String[] myTestArray =myWorkLoad.getNodeNamesOrderedAlphabetically();
		
		//Create what we expect and see if its correct
		String[] myExpectedArray = {"A","B","C","D","E","F"};
		
		
		assertArrayEquals(myExpectedArray, myTestArray,"Getting alphabetical order from multiple flows");
		
	}
	
	@Test
	void test3_getNodesNamesOrderedAlphabetically_withNumbers() {
		//Make new Flow and add nodes to it out of order
		myWorkLoad.addFlow("mainFlow");
		myWorkLoad.addNodeToFlow("mainFlow", "2");
		myWorkLoad.addNodeToFlow("mainFlow", "1");
		myWorkLoad.addNodeToFlow("mainFlow", "5");
		
		
		//Grab sorted String[]
		String[] myTestArray =myWorkLoad.getNodeNamesOrderedAlphabetically();
		
		/* {"A","B","C"} are nodes set by default in flows F0 and F1 I believe and 
		 * they don't seem to leave when adding new nodes to other flows. So I 
		 * expect this String[] back.
		 */
		String[] myExpectedArray = {"1","2","5","A","B","C"};
		
		//Test to see if it gives correct output
		assertArrayEquals(myExpectedArray, myTestArray,"Getting alphabetical order when nodes are numbers");
		
	}
	
	
	
	@Test
	void test4_getNodesNamesOrderedAlphabetically_withInputFileExample2() {
		
		//Recreate Options so we can set input file
		myOptions= new Options();
		myOptions.setInputFile("Example2.txt");
		
		myWorkLoad= new WorkLoad(myOptions);
		
		
		//Grab node alphabetically sorted String[]
		String[] myTestArray =myWorkLoad.getNodeNamesOrderedAlphabetically();
		
		
		//Make expected output
		String[] myExpectedArray = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "P", "Q", 
									"R", "S", "T", "U", "V", "W", "X", "Y", "Z"};
	    
		
		assertArrayEquals(myExpectedArray,myTestArray, "Getting names in alphabetical order from Example2.txt");
	}
	
	
}
