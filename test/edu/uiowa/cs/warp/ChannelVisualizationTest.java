package edu.uiowa.cs.warp;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Timeout;
import java.util.concurrent.TimeUnit;



//Universal timeout for all tests (5 seconds)
//REMEMBER TO CHANGE VALUE=BACK TO 5000, 
@Timeout(value= 100000, unit = TimeUnit.MILLISECONDS)
class ChannelVisualizationTest {

	Options myOptions;
	WarpSystem myWarpSystem;
	ChannelVisualization myChannelVisualization;
	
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
		myOptions.setInputFile("ExampleX.txt");
		myWarpSystem=new WarpSystem(myOptions);
		
		myChannelVisualization= new ChannelVisualization(myWarpSystem);
		
		
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterEach
	void tearDown() throws Exception {
	}
	
	
//Actual tests

	
	@Test
	void test1_displayVisualization() {
		fail("Not yet implemented");
	}

	@Test
	void test1_createHeader() {
		fail("Not yet implemented");
	}

	@Test
	void test1_createColumnHeader() {
		fail("Not yet implemented");
	}

	@Test
	void test1_createVisualizationData() {
		fail("Not yet implemented");
	}
	
	
//Tests for createTitle
	@Test
	void test1_createTitle_basicFunctionalityWithExampleX() {
		
		String actualTitle= myChannelVisualization.createTitle();
		String expectedTitle= "Channel Analysis for graph ExampleX\n";
		
		assertEquals(expectedTitle,actualTitle,"Grabbing title string when input is Example.txt");
		
	}
	
	@Test
	void test2_createTitle_whenNoInputFileSet() {
		
		myOptions= new Options();
		myWarpSystem=new WarpSystem(myOptions);
		myChannelVisualization= new ChannelVisualization(myWarpSystem);
		
		String actualTitle= myChannelVisualization.createTitle();
		
		//Goddard's code is set to "Example.txt" by default in Options
		//" private static final String DEFAULT_INPUT_FILE = "Example.txt"; "
		String expectedTitle= "Channel Analysis for graph Example\n";

		assertEquals(expectedTitle,actualTitle,"Grabbing title string when there's no input file");
		
	}

	
	/*We dont need to do these. just our basic 5. We didn't need createFooter after all,
	 * and the rest are functions from other classes or are just vague in general -Brandon 
	 
	@Test
	void testCreateFooter() {
		fail("Not yet implemented");
	}
	
	@Test
	void testChannelVisualization() {
		fail("Not yet implemented");
	}

	@Test
	void testVisualizationWorkLoadString() {
		fail("Not yet implemented");
	}

	
	@Test
	void testVisualizationSystemAttributesString() {
		fail("Not yet implemented");
	}

	@Test
	void testVisualizationOptionsString() {
		fail("Not yet implemented");
	}

	@Test
	void testToDisplay() {
		fail("Not yet implemented");
	}

	@Test
	void testGetDisplay() {
		fail("Not yet implemented");
	}

	@Test
	void testToFile() {
		fail("Not yet implemented");
	}

	@Test
	void testGetFile() {
		fail("Not yet implemented");
	}

	@Test
	void testToString() {
		fail("Not yet implemented");
	}

	@Test
	void testSetNameExtension() {
		fail("Not yet implemented");
	}

	@Test
	void testAddNameExtension() {
		fail("Not yet implemented");
	}

	@Test
	void testSetOptions() {
		fail("Not yet implemented");
	}

	@Test
	void testGetOptions() {
		fail("Not yet implemented");
	}

	@Test
	void testVisualization() {
		fail("Not yet implemented");
	}

	@Test
	void testCreateFile() {
		fail("Not yet implemented");
	}

	@Test
	void testFileVisualization() {
		fail("Not yet implemented");
	}

	@Test
	void testCreateEnhancedGraphVisualization() {
		fail("Not yet implemented");
	}
	*/

}
