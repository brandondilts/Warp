package edu.uiowa.cs.warp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;


/**
 * Tests for the ChannelAnalysis class, focusing on its ability to correctly
 * build the channel analysis table, detect channel conflicts, and retrieve the
 * resulting table.
 * 
 * A universal timeout is applied to all tests to ensure they complete within a reasonable time limit.
 */
@Timeout(value= 6000, unit = TimeUnit.MILLISECONDS)
class ChannelAnalysisTest {
	/**Options that we'll pass our input to  */
	Options myOptions;
	/**Main object that allows for warp to operate, taking in an Options */
	WarpSystem myWarpSystem;
	/**Object that creates the entries of the ChannelVisualization file/display.*/
	ChannelAnalysis myChannelAnalysis;
	
	
	

	/**Set up before each test. Essentially creating a Channel Analysis 
	 * with input of ExampleX. 
	 * 
	 * @throws java.lang.Exception if any initialization step, such as reading the input file,
	 * encounters an error
	 */
	@BeforeEach
	void setUp() throws Exception {
		myOptions= new Options();
		myOptions.setInputFile("ExampleX.txt");
		myWarpSystem=new WarpSystem(myOptions);
		myChannelAnalysis= new ChannelAnalysis(myWarpSystem);
		
	}

	

	
//buildChannelAnalysisTable tests
	
	/**
	 * See if the created ProgramSchedule has correct number of rows for ExampleX (with no faults set).
	 */
	@Test
	void test1_buildChannelAnalysisTable_correctRowCount() {
		/**Use helper that uses buildChannelAnalysisTable to create channel Analysis table*/
		ProgramSchedule finalTable=tableMaker(myWarpSystem);
		
		
		int numRows= finalTable.getNumRows();
		
		/**For exampleX it should have 16 channels*/
		assertEquals(16,numRows,"Table created in channelAnalysis doesn't have correct number of rows.");
	}
	
	/**
	 * See if the created ProgramSchedule has correct number of columns for ExampleX (with no faults set).
	 */
	@Test
	void test2_buildChannelAnalysisTable_correctColumnCount() {
		/**Use helper that uses buildChannelAnalysisTable to create channel Analysis table*/	
		ProgramSchedule finalTable=tableMaker(myWarpSystem);
		
		int numColumns= finalTable.getNumColumns();
		
		assertEquals(13,numColumns,"Table created in channelAnalysis doesn't have correct number of columns.");
	}
	
	
	/**
	 * Want to test "extreme" cell/entry on border edge for accuracy. Specifically the instruction
	 * "if has(F1) push(F1: B -> A, #10)" in timeslot 12, Node B in programTable for ExampleX, which
	 * will occupy the last column of ChannelAnalysis table.
	 */
	@Test
	void test3_buildChannelAnalysisTable_accurateBorderCellEntry() {
		
		/**Use helper that uses buildChannelAnalysisTable to create channel Analysis table	*/
		ProgramSchedule finalTable=tableMaker(myWarpSystem);
		
		
		/**Grab respective cell from channelAnalysis where channel=10 and timeslot =12, which 
		 * is the respective location for the instruction "if has(F1) push(F1: B -> A, #10)" 
		 */
		String cellEntry=finalTable.get(10, 12);
		
		/**
		 * The instruction "if has(F1) push(F1: B -> A, #10)" should be "[B]::F1:(B:A)" in 
		 * the channelAnalysis table, where [B] is the coordinator, F1 is the flow and (B,A) 
		 * are the src,snk nodes respectively.
		 */
		assertEquals("[B]::F1:(B:A)", cellEntry,"Table entry for channel 10, timeslot 12 doesn't contain correct data");
	}
	
	/**
	 * See if the created ProgramSchedule has correct number of columns for a different input than ExampleX.
	 */
	@Test
	void test4_buildChannelAnalysisTable_correctColumnCountForDifferentInput() {
		
		myOptions= new Options();
		myOptions.setInputFile("StressTest4.txt");
		myWarpSystem=new WarpSystem(myOptions);
		myChannelAnalysis= new ChannelAnalysis(myWarpSystem);
		
		/**Use helper that uses buildChannelAnalysisTable to create channel Analysis table	*/
		ProgramSchedule finalTable=tableMaker(myWarpSystem);
		
		
		int numColumns= finalTable.getNumColumns();
		
		/**For exampleX it should have 300 timeslots, example file on ICON goes from 0-299*/
		assertEquals(300,numColumns,"New table created in channelAnalysis with StressTest4.txt"
													+ "doesn't have correct number of columns.");
	}
	
	/**
	 * Want to see if it can place an entry correctly whose input file doesn't typical flow and 
	 * node names. Specifcally with non F0 like flows, and numbers for nodes names. Example below
	 * 
	 * TestingExample {
	 *	ooga: 1-> 2 -> 3
	 *	booga: 3 -> 2 -> 1
	 * 	}
	 */
	@Test
	void test5_buildChannelAnalysisTable_canItDisplayWeirdInputs() {
		
		myOptions= new Options();
		myOptions.setInputFile("TestingExample.txt");
		myWarpSystem=new WarpSystem(myOptions);
		myChannelAnalysis= new ChannelAnalysis(myWarpSystem);
		
		/**Use helper that uses buildChannelAnalysisTable to create channel Analysis table	*/
		ProgramSchedule finalTable=tableMaker(myWarpSystem);
		
		/**Grab the entry*/
		String realEntry=finalTable.get(1, 0);
		
		/**This input is the same as Example.txt, so its result in this entry should be 
		* the same with its values interchanged.
		*/
		assertEquals("[1]::ooga:(1:2)",realEntry,"Grabbing a single entry of a weird input, showing doesn't crash with"
														+ "integer node names, or non typical flows");
	}
	
	/**
	 * Seeing if buildChannelAnalysisTable is setting conflictExists to True
	 * when there are conflicts.
	 */
	@Test
	void test6_buildChannelAnalysisTable_settingConflictTrueCorrectly() {
		
		myOptions= new Options();
		myOptions.setInputFile("Example2.txt");
		myWarpSystem=new WarpSystem(myOptions);
		myChannelAnalysis= new ChannelAnalysis(myWarpSystem);
		
		
		Boolean conflictAnswer=myChannelAnalysis.conflictExists;
		
		/**Example2 has TONS of conflicts so after running buildChannelAnalysisTable 
		 * (which is done implicitly in ChannelAnalysis' constructor, and we aren't interacting
		 * directly with the table so we can ignore it), conflictAnswer should be true*/
		assertEquals(true,conflictAnswer,"buildChannelAnalysisTable didn't set conflictExists correctly to true");
	}
	
	
	/**
	 * Seeing if buildChannelAnalysisTable is setting conflictExists to False
	 * when there are no conflicts.
	 */
	@Test
	void test7_buildChannelAnalysisTable_settingConflictFalseCorrectly() {
		
		myOptions= new Options();
		myOptions.setInputFile("Example3.txt");
		myWarpSystem=new WarpSystem(myOptions);
		myChannelAnalysis= new ChannelAnalysis(myWarpSystem);
		
		
		
		Boolean conflictAnswer=myChannelAnalysis.conflictExists;
		
		/**Example3 doesn't have any conflicts so after running buildChannelAnalysisTable, 
		 * conflcitExists should return false*/
		assertEquals(false,conflictAnswer,"buildChannelAnalysisTable didn't set conflictExists correctly to false");
	}
	
	/**
	 * Want to make sure given ExampleX that the code can build the entries that have multiple instructions from 
	 * the same coordinator.
	 */
	@Test
	void test8_buildChannelAnalysisTable_sameCoordinatorDifferentInstruction() {
		
		/**Use helper that uses buildChannelAnalysisTable to create channel Analysis table	*/
		ProgramSchedule finalTable=tableMaker(myWarpSystem);
		
		
		/**Grab respective cell from channelAnalysis where channel=2 and timeslot =1, which 
		 * is the respective location for the instructions "if has(F0) push(F0: B -> C, #2) else pull(F0: A -> B, #2)"
		 * in the .dsl/programTable.
		 * 
		 */
		String cellEntry=finalTable.get(2, 1);
		
		/**
		 * This instruction should return "[B]::F0:(B:C), F0: (A:B)" as shown in example document. 
		 * This shows the method can accurately construct entries that have multiple instructions (if/else's)
		 * from the same coordinator.
		 */
		assertEquals("[B]::F0:(B:C), F0:(A:B)", cellEntry,"Table entry for channel 2, timeslot 1 couldn't build multiple instruction string");
	}
	
	/**
	 * Want to make sure given ExampleX that the code can build the entries that have multiple instructions from 
	 * the same coordinator.
	 */
	@Test
	void test9_buildChannelAnalysisTable_differentCoordinators() {
		/**Change the input to Example2 instead of ExampleX*/
		myOptions= new Options();
		myOptions.setInputFile("Example2.txt");
		myWarpSystem=new WarpSystem(myOptions);
		myChannelAnalysis= new ChannelAnalysis(myWarpSystem);
		
		
		/**Use helper that uses buildChannelAnalysisTable to create channel Analysis table	*/
		ProgramSchedule finalTable=tableMaker(myWarpSystem);
		
		
		/**Grab respective cell where there should be a conflict in finalTable. In this case it's channel 1, timeslot 0
		 * which corresponds to these instructions: 
		 * 		if has(F0) push(F0: A -> B, #1)
		 *  	if has(F2) push(F2: D -> E, #1)
		 * 		if has(F4) push(F4: G -> H, #1)
		 *		if has(F3) push(F3: P -> Q, #1)
		 * 		if has(F5) push(F5: V -> W, #1)
		 */
		String cellEntry=finalTable.get(1, 0);
		
		/**
		 * This instruction should return the expected string in (1,0) because of the instructions listed earlier.
		 * Each has a different coordinator so each instruction should include said coordinator following a ";" to 
		 * indicate a conflict.
		 * 		
		 */
		assertEquals("[A]::F0:(A:B); [D]::F2:(D:E); [G]::F4:(G:H); [P]::F3:(P:Q); [V]::F5:(V:W)", cellEntry,
				"Table entry for channel 1, timeslot 0 couldn't build multiple instruction string from different coordinators.");
	}
	
	
	
	
	
	

//isChannelConflict tests
	
	/**Directly setting conflictExists to a value and seeing if the method
	 * can get it correctly. To show isChannelConflict doesn't return hard coded
	 * answer. Also decided to do it this way to avoid reusing other methods from
	 * the same class effectively testing multiple things at the same time.
	 */
	@Test
	void test1_isChannelConflict_withTrue() {
		
		myChannelAnalysis.conflictExists=true;
		boolean conflictResult=myChannelAnalysis.isChannelConflict();
		assertEquals(true ,conflictResult, "Couldn't return correct answer when changed to true");
	}
	
	/**
	 * Same test as above but testing false to show that isChannelConflict isn't just always
	 * returning true. Showing it's not hard coded.
	 */
	@Test
	void test2_isChannelConflict_withFalse() {
		myChannelAnalysis.conflictExists=false;
		boolean conflictResult=myChannelAnalysis.isChannelConflict();
		assertEquals(false ,conflictResult, "Couldn't return correct answer when changed to false");
	
	}
	
	
	
	
//getChannelAnalysisTable tests
	
	/**
	 * Following tests show that getChannelAnalysisTable() isn't hard coded. The ProgramSchedule
	 * "finalTable" is made public in ChannelAnalysis.java so we can set it directly then test the
	 * given method. This is similar to isChannelConflict's test, done so we don't test 
	 * buildChannelAnalysisTable() at the same time.
	 * 
	 * 
	 * Test1 checks basic functionality. 
	 */
	@Test
	void test1_getChannelAnalysisTable_basicGetTable() {
		/**Create arbitrary table with a random cell to see if it returns same value.*/
		ProgramSchedule expectedTable=new ProgramSchedule(2,2);
		expectedTable.set(0, 0, "Must be this answer");
		myChannelAnalysis.finalTable= expectedTable;
		
		/**Get the table and its value at entry (0,0) */
		ProgramSchedule returnTable=myChannelAnalysis.getChannelAnalysisTable();
		String answer=returnTable.get(0, 0);
		assertEquals("Must be this answer",answer, "Couldn't return correct table after being set");
	}
	
	/**
	 * Test showing that getChannelAnalysisTable can return null.
	 */
	@Test
	void test2_getChannelAnalysisTable_ableToGetNull() {
		/**Create a table that is null and see if getChannelAnalysisTable() can return it
		 * without issues*/
		ProgramSchedule expectedTable= null;
		myChannelAnalysis.finalTable= expectedTable;
		
		ProgramSchedule returnTable=myChannelAnalysis.getChannelAnalysisTable();
		
		assertNull(returnTable,"Couldn't return table that is considered null");
	}
	
	/**
	 * Wanted to make sure if was returning our actual analysis table and not just
	 * a copy of it.
	 */
	@Test
	void test3_getChannelAnalysisTable_doesntReturnCopy() {
		/**Create a table which will be our stand in, and put a value in it.*/
		ProgramSchedule beforeTable=new ProgramSchedule(5,5);
		beforeTable.set(0, 0, "Before");
		myChannelAnalysis.finalTable= beforeTable;
		
		/**Then get the table, and set its value to something else*/
		ProgramSchedule channelAnalysis1=myChannelAnalysis.getChannelAnalysisTable();
		channelAnalysis1.set(0, 0, "After");
		
		/**Call getChannelAnalysisTable() again and see if it changed finalTable, not just a copy of it*/
		ProgramSchedule channelAnalysis2=myChannelAnalysis.getChannelAnalysisTable();
		
		String result=channelAnalysis2.get(0, 0);
		
		/**See if the original table got modified or if it was just a copy.*/
		assertEquals("After",result,"When modifying the table the method returned, it didn't change original table, meaning"
														+ "it just returns a copy.");
	}

	
	
	
	
	
	
//Helpers
	
	/**
	 * A helper method to create and return the ProgramSchedule that results 
	 * from calling ChannelAnalysis's buildChannelAnalysisTable() method with the
	 * program schedule as its parameter.
	 * 
	 * @param myWarpSystem initialized containing the base program schedule.
	 * @return A ProgramSchedule object representing the constructed channel analysis table.
	 */
	private ProgramSchedule tableMaker(WarpSystem myWarpSystem) {
		/**Grab programSchedule from warpSystem to make table with buildAnalysisTable.*/
		ProgramSchedule programSchedule = myWarpSystem.getProgram().getSchedule();
				
		/**Use buildChannelAnalysisTable and grab its rows*/
		ProgramSchedule finalTable=myChannelAnalysis.buildChannelAnalysisTable(programSchedule);
		
		
		return finalTable;
	}
	
}
