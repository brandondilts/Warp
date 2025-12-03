package edu.uiowa.cs.warp;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;


//Universal timeout for all tests (6 seconds)
//REMEMBER TO CHANGE VALUE=BACK TO 6000, 
@Timeout(value= 100000, unit = TimeUnit.MILLISECONDS)
class ChannelAnalysisTest {

	Options myOptions;
	WarpSystem myWarpSystem;
	ChannelAnalysis myChannelAnalysis;
	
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

	/**Set up before each test. Essentially creating a Channel Analysis 
	 * with input of ExampleX. 
	 * 
	 * @throws java.lang.Exception
	 */
	@BeforeEach
	void setUp() throws Exception {
		myOptions= new Options();
		myOptions.setInputFile("ExampleX.txt");
		myWarpSystem=new WarpSystem(myOptions);
		
		myChannelAnalysis= new ChannelAnalysis(myWarpSystem);
		
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterEach
	void tearDown() throws Exception {
	}

	
	
	
//buildChannelAnalysisTable tests
	@Test
	void test1_buildChannelAnalysisTable_checkingCornerValues() {
		
		
		fail("Not yet implemented");
	}

	

//isChannelConflict tests
	
	/**Directly setting conflictExists to a value and seeing if the method
	 * can get it correctly. To show isChannelConflict doesn't return hard coded
	 * answer.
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
	@Test
	void test1_getChannelAnalysisTable() {
		fail("Not yet implemented");
	}

}
