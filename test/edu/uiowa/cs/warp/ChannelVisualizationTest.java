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
		GuiWindow window = myChannelVisualization.displayVisualization();

        //should not return null and should not throw.
        assertNotNull(window, "displayVisualization() should return a non-null GuiWindow");
	}

	@Test
	void test1_createHeader() {
		//Description header = myChannelVisualization.createHeader();
        assertNotNull(createHeaderHelper(), "createHeader() should not return null");
    
	}
	
	@Test
	void test_titleLine() {
        String headerText = createHeaderHelper().toString();

        // Title line should include program name "ExampleX"
        assertTrue(
            headerText.contains("Channel Analysis for graph ExampleX"),
            "Header should contain the visualization title with program name"
        );
	}
	@Test
	void test_scheduleName() {
        // Scheduler name should match whatever Options is using
		String headerText = createHeaderHelper().toString();
        String expectedSchedulerName = myOptions.getSchedulerName();
        assertTrue(
            headerText.contains("Scheduler Name: " + expectedSchedulerName),
            "Header should include the scheduler name from Options"
        );
	}
	@Test
	void test_numFaults() {
        // numFaults line should reflect Options.getNumFaults()
		String headerText = createHeaderHelper().toString();
        int expectedFaults = myOptions.getNumFaults();
        assertTrue(
            headerText.contains("numFaults: " + expectedFaults),
            "Header should include the numFaults from Options"
        );
	}

	@Test
	void test1_createColumnHeader() {
		String[] columnHeader = myChannelVisualization.createColumnHeader();

        // Get hyperperiod from the real system so we don't hard-code any numbers
        int hyperPeriod = myWarpSystem.getProgram().toWorkLoad().getHyperPeriod();

        // Length should be hyperPeriod + 1 (first col = label, rest = time slots)
        assertEquals(hyperPeriod + 1, columnHeader.length,
            "Column header length should be hyperPeriod + 1");

        // First column label
        assertEquals("Channel/Time Slot", columnHeader[0],
            "First header should be 'Channel/Time Slot'");

        // Remaining column headers should be "0", "1", ..., hyperPeriod - 1
        for (int i = 0; i < hyperPeriod; i++) {
            assertEquals(String.valueOf(i), columnHeader[i + 1],
                "Header at index " + (i + 1) + " should be time slot " + i);
        };
	}

	@Test
	void test1_createVisualizationData() {
		String[][] data = myChannelVisualization.createVisualizationData();

        int numChannels = myWarpSystem.getNumChannels();
        int hyperPeriod = myWarpSystem.getProgram().toWorkLoad().getHyperPeriod();

        // Rows: one per channel
        assertEquals(numChannels, data.length,
            "Number of rows should equal number of channels");

        // Columns: hyperPeriod + 1 (first column is channel index)
        assertTrue(data.length > 0, "There should be at least one row of data");
        assertEquals(hyperPeriod + 1, data[0].length,
            "Number of columns should be hyperPeriod + 1");

        // First column in each row should be the channel index "0", "1", ...
        for (int row = 0; row < numChannels; row++) {
            assertEquals(String.valueOf(row), data[row][0],
                "First column of row " + row + " should be the channel index");
        }

        // All time-slot cells should be initialized to "-"
        for (int row = 0; row < numChannels; row++) {
            for (int col = 1; col <= hyperPeriod; col++) {
                assertEquals("-", data[row][col],
                    "Cell [" + row + "," + col + "] should be initialized to '-'");
            }
        }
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

	//Helper Methods
	private Description createHeaderHelper() {
		Description header = myChannelVisualization.createHeader();
		return header;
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
