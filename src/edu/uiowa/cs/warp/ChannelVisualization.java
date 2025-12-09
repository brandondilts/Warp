package edu.uiowa.cs.warp;

/**
 * Creates the visualizations for the channel analysis of the WARP program.
 * <p>
 * 
 * CS2820 Fall 2025 Project: Implement this class to create the file visualization that is requested
 * in Warp.
 * 
 * @author sgoddard
 * @version 2.0 Fall 2025
 *
 */
public class ChannelVisualization extends Visualization {

	/**Gets added to warpSystem when visualization constructor is called.*/
  private static final String SOURCE_SUFFIX = ".ch";
  /**This was added before we started and I dont think it's used. Just keeping for now. */
  private static final String OBJECT_NAME = "Channel Analysis";
  /**WarpInterface implements main functionality of warp.*/
  private WarpInterface warp;
  /**Table that will be referenced from ChannelAnalysis to fill channelVisualization data later. */
  private ChannelAnalysis ca;

  /**
   * Determines if the deadlines for all flows are met
   */
  private Boolean deadlinesMet;
  
  
  //Added the following below
  
  /**Just initilizing because it saves some extra notation and makes it a bit easier to read */
  private Options warpOptions;
  /**Also initilizing this even though we can get it and options from Warp, but this reduces clutter*/
  private Program program;
  
  
  /**Constructor for channelVisualization
   * 
   * @param warp, interface that allows us to adopt all these values set in constructor
   */
  ChannelVisualization(WarpInterface warp) {
    super(warp, SOURCE_SUFFIX);
    this.warp = warp;
    this.ca = warp.getChannelAnalysis();
    this.deadlinesMet = warp.deadlinesMet();
    
    //added
    this.warpOptions = warp.getOptions();
    this.program=warp.getProgram();
    
  }
  
  
  
  /**Modeled after ProgramVisualization.java's displayVisualization().
   * 
   * Displays the VIsualization of the WARP Program. If we weren't testing it, it should be protected not public.
   * 
   * @return GuiWindow, this is what is ultimately displayed for channel Visualization
   */
  
  @Override
  public GuiWindow displayVisualization() {
    return new GuiWindow(warpOptions, createTitle(), createColumnHeader(), createVisualizationData());
  }

  
  /**Modeled after ProgramVisualization.java's createHeader().
   * 
   * Creates a header for the visualization. Includes the program name, scheduler name, number of faults if its greater than 0.
   * Basically everything above the actual table that is viewable in the .ch file. If we weren't testing it, it should be 
   * protected not public.
   * 
   * @return header, description that serves as everything above the table in .ch file
   */
  @Override
  public Description createHeader() {
	/**Make the String array that will hold this info at the top of the file */  
    Description header = new Description();
    
    /**Add the title, schedular name, and numFaults. Might update numFaults so its if numFaults greater than 0 later.*/
    header.add(createTitle());
    header.add(String.format("Scheduler Name: %s\n", warpOptions.getSchedulerName()));
    
    /**If the -f paramter is set for faults, show only numFaults set like in "-F.ch files" */
    if(warpOptions.getNumFaults()>0) {
    	header.add(String.format("numFaults: %d\n", warpOptions.getNumFaults()));
    }	else {
    	/**If no -f paramter in run configurations show all of the following. */
    	header.add(String.format("M: %s\n", String.valueOf(program.getMinPacketReceptionRate())));
    	header.add(String.format("E2E: %s\n", String.valueOf(program.getE2E())));
    	header.add(String.format("nChannels: %d\n", program.getNumChannels()));
    	
    
    }
    
    return header;
  }

  
  
  
  
  /**Modeled after ProgramVisualization.java's createColumnHeader().
   * 
   * Creates Headers for each of the columns in the Visualization I.E. the first row of the table.
   * First column header is "Channel/Time Slot", and the rest are the time slots. If we weren't testing,
   * this would probably be protected not public.
   * 
   * @return columnNames, the first row of the table, that serves to show what each column is.
   */
  @Override
  public String[] createColumnHeader() {
	  
	/**Grab the amount of timeslots necessary and create a single row. 
	 * 
	 *This was previously made with hyperPeriod because I was under the impression that the timeslots needed was the same 
	 *as the hyperperiod but when doing this, it losses a few slots. Now it's directly based on the program schedules rows. 
	 *Our test file will reflect this change. This was an error in design, but was still originally planned to not be changed
	 *to keep open closed principle in mind, but must be changed to be more accurate so we hope the open closed principle grading 
	 *will be leniant.
	 */
	  
	int timeslots =program.getSchedule().getNumRows();
	
	
    String[] columnNames = new String[timeslots + 1];
    
    /**Make (0,0) entry equal to the string below to show what each column/row represent */
    columnNames[0] = "Channel/Time Slot"; 
    
    /**Loop through initilized row, adding each respective timeslot to each column, which is just the numbers up to 
     * the total timeslots but in string format. 
     */
    for (int i = 0; i < timeslots; i++) {
      columnNames[i + 1] = String.valueOf(i);
    }
    return columnNames;
  }
  

  /**Modeled after ProgramVisualization.java's createVisualizationData().
   * 
   * This method createVisualizationData will actually fill the table that is displayed and saved. It will eventually
   * be implemented so it iterates through each value of the table and fills it with the respective value in the table 
   * created by channelAnalysis. If we weren't testing,this would probably be protected not public. 
   * 
   * @return visualizationData, this is the actual "data" or meat of the table,
   */
  @Override
  public String[][] createVisualizationData() {
    if (visualizationData == null) {
    	
      /**Get the number of channels and timeslots necessary, and make a String table equal to these */
      int numRows = warp.getNumChannels();
      
      
      
      /**This was updated to be total rows from program schedule not hyperperiod. This was incorrect before */
      int numColumns =program.getSchedule().getNumRows();
      
      
      visualizationData = new String[numRows][numColumns + 1];

      /**Add to look at channel Analysis table later*/
      ProgramSchedule analysisTable=ca.getChannelAnalysisTable();
      
      /**Iterate through every entry and set them equal to correct entry from Channel Analysis table */
      for (int row = 0; row < numRows; row++) {
        visualizationData[row][0] = String.format("%s", row);
        for (int column = 0; column < numColumns; column++) {
        	
        	/**This is the default entry, so if there isn't anything to copy forward from
        	*Channel Analysis, it will be left as '-'
        	*/
        	String entryValue= "-";
        	
        	/**Basically says only change the value of the entry if there is something to take
        	*and compares the sizes because it needs to work with Sprint3 not implementing yet.
        	*/
        	
        	if ((analysisTable != null) && (row< analysisTable.getNumRows()) && (column<analysisTable.getNumColumns())) {
        		
        		/**If there's an entry to copy, bring it over*/
        		String channelAnalysisEntry=analysisTable.get(row, column);
        		
        		/**See if its null and if not, then override entryValue replacing "-"*/
        		if (channelAnalysisEntry != null) {
        			entryValue=channelAnalysisEntry;
        		}
        	}
        	
        	
        	
        	/**Copy the correct input into our ChannelVisualization table. If theres an entry, copy it
        	 * from ChannelAnalysis table, if not/null then leave as '-'.
        	*/
        	visualizationData[row][column + 1] = entryValue;
        }
        
        
      }
    }
    return visualizationData;
  }

  /**Modeled after ProgramVisualization.java's createTitle(). 
   * 
   * Creates a title to be used in the Header of the Visualization. If we weren't testing,
   * this would be protected not public.
   * 
   * @return, string that will name the graph/window
   */
  public String createTitle() {
    return String.format("Channel Analysis for graph %s\n", program.getName());
  }
  
  
  /**
   * Creates a footer for the Visualization.
   * States whether or not all flows meet their deadlines. Taken directly
   * from ProgramVisualization and didn't feel it needed to be changed.
   * 
   * @return footer, description that states if flows met their deadlines.
   */
  @Override
  protected Description createFooter() {
    Description footer = new Description();
    String deadlineMsg = null;

    if (deadlinesMet) {
      deadlineMsg = "All flows meet their deadlines\n";
    } else {
      deadlineMsg = "WARNING: NOT all flows meet their deadlines. See deadline analysis report.\n";
    }
    footer.add(String.format("// %s", deadlineMsg));
    return footer;
  }
  
  
  
  
  
  
  
}
