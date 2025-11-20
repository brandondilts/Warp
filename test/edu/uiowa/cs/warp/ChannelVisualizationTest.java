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
@Timeout(value= 5000, unit = TimeUnit.MILLISECONDS)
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

	/**
	 * Verifies that {@link ChannelVisualization#displayVisualization()}
     * returns a non-null {@link GuiWindow} and does not throw an exception. 
	 */
	@Test
	void test1_displayVisualization() {
		GuiWindow window = myChannelVisualization.displayVisualization();

        //should not return null and should not throw.
        assertNotNull(window, "displayVisualization() should return a non-null GuiWindow");
	}

	/**
	 * Verifies that {@link ChannelVisualization#createHeader()} does not
     * return {@code null}.
	 */
	@Test
	void test1_createHeader() {
		//Description header = myChannelVisualization.createHeader();
        assertNotNull(createHeaderHelper(), "createHeader() should not return null");
    
	}
	
	/**
	 * Verifies that the header produced by {@link ChannelVisualization#createHeader()}
     * contains the expected title line for the program {@code ExampleX}.
	 */
	@Test
	void test_titleLine() {
        String headerText = createHeaderHelper().toString();

        // Title line should include program name "ExampleX"
        assertTrue(
            headerText.contains("Channel Analysis for graph ExampleX"),
            "Header should contain the visualization title with program name"
        );
	}
	
	/**
	 * Verifies that the header includes the scheduler name from {@link Options}.
	 */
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
	
	/**
	 * Verifies that the header includes the number of faults reported by {@link Options}.
	 */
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

	/**
	 * Verifies that the column header has length equal to the hyper period
     * plus one (for the leading {@code "Channel/Time Slot"} column).
	 */
	@Test
	void test1_createColumnHeader() {
        // Get hyper period from the real system so we don't hard-code any numbers
       
        // Length should be hyperPeriod + 1 (first col = label, rest = time slots)
        assertEquals(hyperPeriodHelper() + 1, columnHeaderHelper().length,
            "Column header length should be hyperPeriod + 1");
	}
	
	/**
	 * Verifies that the first column header label is {@code "Channel/Time Slot"}.
	 */
	@Test
	void test_firstColumn() {
        // First column label
        assertEquals("Channel/Time Slot", columnHeaderHelper()[0],
            "First header should be 'Channel/Time Slot'");
	}
	
	/**
	 * Verifies that the remaining column headers are the time-slot indices:
     * {@code "0"}, {@code "1"}, ..., {@code "hyperPeriod - 1"}.
	 */
	@Test
	void test_allColumns() {
        // Remaining column headers should be "0", "1", ..., hyperPeriod - 1
        for (int i = 0; i < hyperPeriodHelper(); i++) {
            assertEquals(String.valueOf(i), columnHeaderHelper()[i + 1],
                "Header at index " + (i + 1) + " should be time slot " + i);
        }
	}

	/**
	 * Verifies that {@link ChannelVisualization#createVisualizationData()}:
     * <ul>
     *   <li>Creates one row per channel.</li>
     *   <li>Creates {@code hyperPeriod + 1} columns (first column is channel index).</li>
     *   <li>Labels the first column with channel indices.</li>
     *   <li>Initializes all time-slot cells to {@code "-"}.</li>
     * </ul>
	 */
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
	
	/**
	 * Verifies that {@link ChannelVisualization#createTitle()} uses the
     * program name derived from {@code ExampleX.txt}.
	 */
	@Test
	void test1_createTitle_basicFunctionalityWithExampleX() {
		
		String actualTitle= myChannelVisualization.createTitle();
		String expectedTitle= "Channel Analysis for graph ExampleX\n";
		
		assertEquals(expectedTitle,actualTitle,"Grabbing title string when input is Example.txt");
		
	}
	
	/**
	 * Verifies that {@link ChannelVisualization#createTitle()} uses the default
     * program name when no input file is explicitly set in {@link Options}.
	 */
	@Test
	void test2_createTitle_whenNoInputFileSet() {
		
		myOptions= new Options();
		myWarpSystem=new WarpSystem(myOptions);
		myChannelVisualization= new ChannelVisualization(myWarpSystem);
		
		String actualTitle= myChannelVisualization.createTitle();
		
		//Original source code is set to "Example.txt" by default in Options
		//" private static final String DEFAULT_INPUT_FILE = "Example.txt"; "
		String expectedTitle= "Channel Analysis for graph Example\n";

		assertEquals(expectedTitle,actualTitle,"Grabbing title string when there's no input file");
		
	}

	//Helper Methods
	/**
	 * Helper that calls {@link ChannelVisualization#createHeader()}
     * on the current {@link #myChannelVisualization} instance.
     *
     * @return the {@link Description} header created by {@link ChannelVisualization}
	 */
	private Description createHeaderHelper() {
		Description header = myChannelVisualization.createHeader();
		return header;
	}
	
	/**
	 * Helper that calls {@link ChannelVisualization#createColumnHeader()}
     * on the current {@link #myChannelVisualization} instance.
     *
     * @return the array of column header labels for the visualization
	 */
	private String[] columnHeaderHelper() {
		String[] columnHeader = myChannelVisualization.createColumnHeader();
		return columnHeader;
	}
	
	/**
	 * Helper that returns the hyper period of the current WARP program.
     * This is obtained from {@code myWarpSystem.getProgram().toWorkLoad().getHyperPeriod()}.
     *
     * @return the hyper period of the current program
	 */
	private int hyperPeriodHelper() {
		int hyperPeriod = myWarpSystem.getProgram().toWorkLoad().getHyperPeriod();
		return hyperPeriod;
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
