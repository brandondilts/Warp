package edu.uiowa.cs.warp;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Timeout;
import java.util.concurrent.TimeUnit;


/**
 * Tests for the ChannelVisualization class, which is responsible for
 * assembling and displaying the channel analysis table in a GUI.
 * This class verifies the correctness of the visualization's header, column headers,
 * data array structure, footer, and the display method itself.
 * 
 * Universal timeout for all tests (6 seconds)
 */
@Timeout(value= 6000, unit = TimeUnit.MILLISECONDS)
class ChannelVisualizationTest {

	/**Options that we'll pass our input to  */
	Options myOptions;
	/**Main object that allows for warp to operate, taking in an Options */
	WarpSystem myWarpSystem;
	/**Creates our channelVisualization for us to create tests on */
	ChannelVisualization myChannelVisualization;
	/**Need to create a ca so we can "get" channelAnalysis table to ensure
	 * the entries in channelVisualization are being filled in the correct places
	 */
	ChannelAnalysis ca;

	

	/**
	 * Set up that runs before each test execution, using "ExampleX.txt" by default.
	 * @throws java.lang.Exception if any initialization step, such as reading the input file,
	 * encounters an error.
	 */
	@BeforeEach
	void setUp() throws Exception {
		
		myOptions= new Options();
		myOptions.setInputFile("ExampleX.txt");
		myWarpSystem=new WarpSystem(myOptions);
		
		myChannelVisualization= new ChannelVisualization(myWarpSystem);
		
		
	}
	
	
	
	
//Actual tests

	/**
	 * Verifies that {@link ChannelVisualization#displayVisualization()}
     * returns a non-null {@link GuiWindow} and does not throw an exception. 
	 */
	@Test
	void test1_displayVisualization_nonNullGuiWindow() {
		GuiWindow window = myChannelVisualization.displayVisualization();

        //should not return null and should not throw.
        assertNotNull(window, "displayVisualization() should return a non-null GuiWindow");
	}

	
	
	/**
	 * Verifies that {@link ChannelVisualization#createHeader()} does not
     * return {@code null}.
	 */
	@Test
	void test1_createHeader_notNull() {
		//Description header = myChannelVisualization.createHeader();
        assertNotNull(createHeaderHelper(), "createHeader() should not return null");
    
	}
	
	/**
	 * Verifies that the header produced by {@link ChannelVisualization#createHeader()}
     * contains the expected title line for the program {@code ExampleX}.
	 */
	@Test
	void test2_createHeader_titleLineFromExampleX() {
        String headerText = createHeaderHelper().toString();

        // Title line should include program name "ExampleX"
        assertTrue(
            headerText.contains("Channel Analysis for graph ExampleX"),
            "Header should contain the visualization title with program name"
        );
	}
	
	/**
	 * Verifies that the header produced by {@link ChannelVisualization#createHeader()}
     * contains the expected title line for the program {@code ExampleX}.
	 */
	@Test
	void test3_createHeader_titleLineFromDifferentInputFile() {
		
		//Use helper to change input file. Reduces repetition.
		myChannelVisualization= channelVisualizationMaker("StressTest.txt");
		
		//Create the header
        String headerText = createHeaderHelper().toString();

        // Title line should include program name "Example"
        assertTrue(
            headerText.contains("Channel Analysis for graph StressTest"),
            "Header should contain the visualization title with program name"
        );
	}
	
	
	/**
	 * Verifies that the header includes the scheduler name from {@link Options}.
	 */
	@Test
	void test4_createHeader_scheduleNameFromOptions() {
        // Scheduler name should match whatever Options is using
		String headerText = createHeaderHelper().toString();
        String expectedSchedulerName = myOptions.getSchedulerName();
        assertTrue(
            headerText.contains("Scheduler Name: " + expectedSchedulerName),
            "Header should include the scheduler name from Options"
        );
	}
	
	
	/**
	 * Verifies that the header includes the correct number of faults reported by {@link Options}.
	 * Since the output files seem to indicate it wants different header displays depending on if
	 * -f parameter is set.
	 * 
	 */
	@Test
	void test5_createHeader_whenNoFaultsSet() {

		/**Make the header, in (BeforeEach setup no faults are set)*/
		String headerText = createHeaderHelper().toString();
		
        int expectedFaults = myOptions.getNumFaults();
        
        //The numFaults line shouldn't be present since it numfaults = 0
        assertFalse(headerText.contains("numFaults: " + expectedFaults), 
        			"Header should include the numFaults from Options");
	}

	/**
	 * Verifies that the header includes the number of faults line reported by {@link Options}.
	 * As this is a branching path of createHeader we opted to test for it when -f parameter
	 * is set.
	 * 
	 */
	@Test
	void test6_createHeader_whenFaultsHaveSetAmount() {

		/**Create new visualization but with set faults */
		myOptions= new Options();
		myOptions.setNumFaults(5);
		myWarpSystem=new WarpSystem(myOptions);
		myChannelVisualization= new ChannelVisualization(myWarpSystem);
		
		
		/**Make the header with helper*/
		String headerText = createHeaderHelper().toString();
		
        int expectedFaults = myOptions.getNumFaults();
        
        /**The numFault line should be present since numFaults>0 */
        assertTrue(headerText.contains("numFaults: " + expectedFaults), 
        			"Header should include the numFaults from Options");
	}
	
	/**
     * Verifies that multiple calls to ChannelVisualization's createHeader() returns
     * exactly the same content, ensuring the internal state used to generate the header is stable.
     */
    @Test
    void test7_CreateHeaderImmutability() {
        Description header1 = myChannelVisualization.createHeader();
        Description header2 = myChannelVisualization.createHeader();

        assertEquals(header1.toString(), header2.toString(),
                "Multiple calls to createHeader() should return consistent content.");
    }
	
	
	
	/**
	 * Verifies that the column header has length equal to the hyper period
     * plus one (for the leading {@code "Channel/Time Slot"} column).
	 */
	@Test
	void test1_createColumnHeader_lengthTimeSlotsPlusOne() {
        // Get timeslots from the real system so we don't hard-code any numbers
        // Length should be timeSlots + 1 (first col = label, rest = time slots)
        assertEquals(timeSlotHelper() + 1, columnHeaderHelper().length,
            "Column header length should be timeSlots + 1");
	}
	
	
	/**
	 * Verifies that the first column header label is {@code "Channel/Time Slot"}.
	 */
	@Test
	void test2_createColumnHeader_channelTimeSlotColumn() {
        // First column label
        assertEquals("Channel/Time Slot", columnHeaderHelper()[0],
            "First header should be 'Channel/Time Slot'");
	}
	
	
	/**
	 * Verifies that the remaining column headers are the time-slot indices:
     * {@code "0"}, {@code "1"}, ..., {@code "timeSlots - 1"}.
	 */
	@Test
	void test3_createColumnHeader_columnZeroToTimeSlotsMinusOne() {
        // Remaining column headers should be "0", "1", ..., timeSlots - 1
        for (int i = 0; i < timeSlotHelper(); i++) {
            assertEquals(String.valueOf(i), columnHeaderHelper()[i + 1],
                "Header at index " + (i + 1) + " should be time slot " + i);
        }
	}
	
	/**
	 * This is the same as the previous test, checking if there is the correct column
	 * headers but with a different input. Showing it works with another input file other than 
	 * 
	 */
	@Test
	void test4_createColumnHeader_checkingLastPreviousTestWithNewInput() {
		/**Set new Channel Visualization with StressTest4.txt instead of ExampleX.txt*/
		myChannelVisualization= channelVisualizationMaker("StressTest4.txt");
		
        /** Remaining column headers should be "0", "1", ..., timeSlots - 1*/
        for (int i = 0; i < timeSlotHelper(); i++) {
            assertEquals(String.valueOf(i), columnHeaderHelper()[i + 1],
                "Header at index " + (i + 1) + " should be time slot " + i);
        }
	}
	
	/**
     * Verifies the immutability of the array returned by ChannelVisualization's createColumnHeader().
     * Modifying the returned array should not change the result of subsequent calls.
     */
    @Test
    void test5_ColumnHeaderImmutability() {
        String[] header1 = myChannelVisualization.createColumnHeader();
        
        // Ensure the array is long enough to modify.
        if (header1.length > 0) {
            String original = header1[0];
            
            // Attempt to modify the returned array.
            header1[0] = "MODIFIED_TEST_VALUE"; 

            // Get the header again. It should be the original, unmodified value.
            String[] header2 = myChannelVisualization.createColumnHeader(); 
            
            assertEquals(original, header2[0],
                "Modifying the returned column header array should not affect the internal state or subsequent returns.");
            
            // Also ensure the lengths remain consistent.
            assertEquals(header1.length, header2.length, 
                "Repeated calls should return arrays of the same length.");
        }
    }

	
	
	/**
	 * Verifies that {@link ChannelVisualization#createVisualizationData()} maps correctly
	 * to the table created in ChannelAnalysis. Doesn't necessarily check the "data", just that
	 * it's in the correct place. Used to check one row, but we lost points for that so now it 
	 * checks whole table.
	 */
	@Test
	void test1_createVisualizationData() {
		String[][] data = myChannelVisualization.createVisualizationData();

		
		int numChannels = myWarpSystem.getNumChannels();
		
        /** Want it to go through and compare each entry to make sure it has the correct cells/entries 
         * copied over from channel analysis table in the correct place, not so much what those values are.
         * So for each table entry from get channel analysis, check the corresponding entry in 
         * channelVisualizationData's table to make sure it's in the correct spot.
         */
        
        ProgramSchedule analysisTable= myWarpSystem.getChannelAnalysis().getChannelAnalysisTable();
        int columnNum=analysisTable.getNumColumns();
        for (int row=1;row<numChannels;row++) {
        	
        	for (int column=1; column<columnNum;column++) {
        		String analysisCell=analysisTable.get(row, column);
        		String visualizationCell=data[row][column+1];
        	
        	
        		/**This was changed. So i thought in Sprint2 we are copying exactly, but as it is now, I fill boxes
        		 * in analysis table with nothing being null, and those same boxes in Visualization table with "-", so we
        		 * can't just assertEquals across because those values that don't have a push or pull actually have different values
        		 * indicating this, ie. null vs "-". So either change the code in Visualization/Analysis, or here in the test so 
        		 * I chose here. Again, design oversight which can't really account for. Otherwise this was made for open close 
        		 * principle, but updated to be correct.
        		 * 
        		 */
        		if (analysisCell==null) {
        			assertEquals("-", visualizationCell, "Each cell that is null in analysis of the first row should be - in the "
        					+ "visualization entries");
        		
        		}else {
        			assertEquals(analysisCell, visualizationCell, "Each cell/entry of the first row should be"
        						+ " same as Channel Analyis");
        		
        		}
        	}
        }
	}
	
	
	
	
	
	
	/**Checks to see if the correct amount of rows are present, which corresponds to channels.
	 * 
	 */
	@Test
	void test2a_createVisualizationData_correctNumberOfRows() {
		String[][] data = myChannelVisualization.createVisualizationData();

        int numChannels = myWarpSystem.getNumChannels();
        /** Rows: one per channel*/
        assertEquals(numChannels, data.length, "Number of rows should equal number of channels");
	
	}
	
	/**Checks to see if the correct amount of rows are present, which corresponds to channels.
	 * 
	 */
	@Test
	void test2b_createVisualizationData_correctNumRowsWithDifferentInput() {
		/**Set new input file to Example1a.txt using helper method*/
		myChannelVisualization= channelVisualizationMaker("Example1a.txt");
		
		String[][] data = myChannelVisualization.createVisualizationData();

        int numChannels = myWarpSystem.getNumChannels();
        /** Rows: one per channel*/
        assertEquals(numChannels, data.length, "Checking numRows with Example1a.txt");
	
	}
	
	
	/**Checks to see if there is at least a single column, because even if there's 0 timeslots, there
	 * should be a column for channel numbers.
	 * 
	 */
	@Test
	void test3_createVisualizationData_atLeastOneColumn() {
		String[][] data = myChannelVisualization.createVisualizationData();
        

        /** Columns: timeslots + 1 (first column is channel index)*/
        assertTrue(data.length > 0, "There should be at least one row of data");	
	
	}
	
	/**See if there is the correct number of columns in general.
	 * 
	 */
	@Test
	void test4_createVisualizationData_correctNumberOfColumns() {
		String[][] data = myChannelVisualization.createVisualizationData();

       
        /** Was hyperperiod, changed to correct total timeslots */
        int timeSlots = myWarpSystem.getProgram().getSchedule().getNumRows();
        
        /**Correct number of columns*/
        assertEquals(timeSlots + 1, data[0].length,
            "Number of columns should be timeslots + 1");

	}
	
	
	/**See if there is the correct number of columns with a new input to show its not hard coded
	 * to ExampleX.
	 * 
	 */
	@Test
	void test4a_createVisualizationData_correctNumColumnsWithDifferentInput() {
		/**Set new input file to Example1a.txt using helper method*/
		myChannelVisualization= channelVisualizationMaker("Example1a.txt");
		
		String[][] data = myChannelVisualization.createVisualizationData();

        
        /**Was hyperperiod, changed to correct total timeslots */
        int timeSlots = myWarpSystem.getProgram().getSchedule().getNumRows();
        
        /**Correct number of columns*/
        assertEquals(timeSlots + 1, data[0].length,
            "Showing number of columns when input set to Example1a");

	}
	
	
	
	
	/**See if the start of each column is represented by it's correct timeslot that it's
	 * representing.
	 */
	@Test
	void test5_createVisualizationData_startOfEachColumnShouldBeTimeslot() {
		String[][] data = myChannelVisualization.createVisualizationData();

        int numChannels = myWarpSystem.getNumChannels();

        /** First column in each row should be the channel index "0", "1", ... */
        for (int row = 0; row < numChannels; row++) {
            assertEquals(String.valueOf(row), data[row][0],
                "First column of row " + row + " should be the channel index");
        }
	
	}
	
	
	//I'm not sure what to do with this, it seems to find an error
	
	
	/**
     * Verifies the immutability of the 2D array returned by ChannelVisualization's createVisualizationData().
     * Modifying a cell in the returned array must not affect the result of subsequent calls.
     */
    @Test
    void test6_VisualizationDataImmutability() {
        String[][] DATA_1 = myChannelVisualization.createVisualizationData();
        String[][] DATA_2 = myChannelVisualization.createVisualizationData();
        
        assertEquals(DATA_1.length, DATA_2.length,
        		"The height should be the same for these two calls");
        
        // Ensure the matrix is large enough to modify a cell.
        if (DATA_1.length > 0 && DATA_1[0].length > 0) {
            String originalValue = DATA_1[0][0];
            
            // Attempt to modify a cell in the returned matrix.
            DATA_1[0][0] = "TEST_MODIFIED"; 

            // Get the data again. The cell should hold the original value.
            String[][] DATA_3 = myChannelVisualization.createVisualizationData();
            
            assertEquals(originalValue, DATA_3[0][0],
                "Modifying the returned visualization data matrix should not expose internal state or have an affect.");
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
		
		/**Original source code is set to "Example.txt" by default in Options
		" private static final String DEFAULT_INPUT_FILE = "Example.txt"; "*/
		String expectedTitle= "Channel Analysis for graph Example\n";

		assertEquals(expectedTitle,actualTitle,"Grabbing title string when there's no input file");
		
	}
	
	/**
	 * Verifies that {@link ChannelVisualization#createTitle()} can display different
	 * input file names and isn't just working with our main file ExampleX.txt.
	 */
	@Test
	void test3_createTitle_differentInputFile() {
		
		/**Set new input file to Example1a.txt using helper method*/
		myChannelVisualization= channelVisualizationMaker("Example1a.txt");
		
		String actualTitle= myChannelVisualization.createTitle();
		
		String expectedTitle= "Channel Analysis for graph Example1A\n";

		assertEquals(expectedTitle,actualTitle,"Grabbing title string when not ExampleX.txt");
		
	}
	
//Footer test
	
	/**Test if given an input, will the method createFooter generate the correct output.
	 * This is also with the knowledge that we have not fixed the option bug in our code.
	 * 
	 */
	@Test
	void test1_createFooter_withFileThatHasDeadLinesNotMet() {
		Description footer =myChannelVisualization.createFooter();
		Description expectedAnswer= new Description("// WARNING: NOT all flows meet their deadlines. "
																+ "See deadline analysis report.\n");
		
		assertEquals(expectedAnswer,footer,"Couldn't generate correct footer information");
	}
	
	/**Testing if footer accurately depicts if a input that meets its deadlines get represented correctly.
	 * Example2 has conflicts but technically still meets deadline.
	 */
	@Test
	void test2_createFooter_withFileThatMeetsDeadlines() {
		myChannelVisualization= channelVisualizationMaker("Example2.txt");
		Description footer =myChannelVisualization.createFooter();
		Description expectedAnswer= new Description("// All flows meet their deadlines");
		
		assertEquals(expectedAnswer,footer,"Couldn't generate correct footer information");
	}
	
	/**
     * Verifies that multiple calls to ChannelVisualization's createFooter() returns
     * exactly the same content, ensuring the internal state used to generate the footer is stable.
     */
    @Test
    void test3_CreateFooterImmutability() {
        Description footer1 = myChannelVisualization.createFooter();
        Description footer2 = myChannelVisualization.createFooter();

        assertEquals(footer1.toString(), footer2.toString(),
                "Multiple calls to createFooter() should return consistent content.");
    }
	
	
	//Helper Methods
	/**
	 * Helper that calls {@link ChannelVisualization#createHeader()}
     * on the current {@link #myChannelVisualization} instance.
     *
     * @return the {@link Description} header created by {@link ChannelVisualization}
	 */
	public Description createHeaderHelper() {
		Description header = myChannelVisualization.createHeader();
		return header;
	}
	
	/**
	 * Helper that calls {@link ChannelVisualization#createColumnHeader()}
     * on the current {@link #myChannelVisualization} instance.
     *
     * @return the array of column header labels for the visualization
	 */
	public String[] columnHeaderHelper() {
		String[] columnHeader = myChannelVisualization.createColumnHeader();
		return columnHeader;
	}
	
	/**
	 * Helper that returns the timeSlot of the current WARP program.
     * This is obtained from {@code myWarpSystem.getProgram().getSchedule().getNumRows()}.
     *
     * @return the hyper period of the current program
	 */
	private int timeSlotHelper() {
		/**This was updated from hyperPeriodHelper to timeSlotHelper to accommodate for design flaw in Sprint2 */
		
		int timeSlots = myWarpSystem.getProgram().getSchedule().getNumRows();
		
		
		return timeSlots;
	}
	
	/**Helper method to reduce repetition for setting new input files, for when we 
	 * want to test to make sure each method works on different inputs. 
	 * 
	 * @param input, input file you want for the system
	 * @return myChannelVisualization, new channelVis but has the new input 
	 */
	private ChannelVisualization channelVisualizationMaker(String input) {
		//set new input file 
		myOptions= new Options();
		myOptions.setInputFile(input);
		myWarpSystem=new WarpSystem(myOptions);
		myChannelVisualization= new ChannelVisualization(myWarpSystem);
		
		return myChannelVisualization;
	}
	

}
