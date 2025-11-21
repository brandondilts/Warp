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
    
    
    //added
    this.warpOptions = warp.getOptions();
    this.program=warp.getProgram();
    
  }
  
  
  
  /**
   * Displays the VIsualization of the WARP Program. If we weren't testing it, it should be protected not public.
   * 
   * @return GuiWindow, this is what is ultimately displayed for channel Visualization
   */
  
  @Override
  public GuiWindow displayVisualization() {
    return new GuiWindow(warpOptions, createTitle(), createColumnHeader(), createVisualizationData());
  }

  
  /**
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
    
    
    if(warpOptions.getNumFaults()>0) {
    	header.add(String.format("numFaults: %d\n", warpOptions.getNumFaults()));
    }	else {
    	//added stuff
    	header.add(String.format("M: %s\n", String.valueOf(program.getMinPacketReceptionRate())));
    	header.add(String.format("E2E: %s\n", String.valueOf(program.getE2E())));
    	header.add(String.format("nChannels: %d\n", program.getNumChannels()));
    	//end of added stuff
    
    }
    
    return header;
  }

  
  
  
  
  /**
   * Creates Headers for each of the columns in the Visualization I.E. the first row of the table.
   * First column header is "Channel/Time Slot", and the rest are the time slots. If we weren't testing,
   * this would probably be protected not public.
   * 
   * @return columnNames, the first row of the table, that serves to show what each column is.
   */
  @Override
  public String[] createColumnHeader() {
	  
	/**Grab the amount of timeslots necessary and create a single row. */
	int timeslots = program.toWorkLoad().getHyperPeriod();
    String[] columnNames = new String[timeslots + 1];
    
    /**Make (0,0) entry equal to the string below to show what each column/row represent */
    columnNames[0] = "Channel/Time Slot"; 
    
    /**Loop through initilized row, adding each respective timeslot to each column, which is just the numbers up to 
     * the hyperperiod but in string format. 
     */
    for (int i = 0; i < timeslots; i++) {
      columnNames[i + 1] = String.valueOf(i);
    }
    return columnNames;
  }
  

  /**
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
      int numColumns = program.toWorkLoad().getHyperPeriod();
      visualizationData = new String[numRows][numColumns + 1];

      /**Iterate through every entry and set them equal to correct entry from Channel Analysis table */
      for (int row = 0; row < numRows; row++) {
        visualizationData[row][0] = String.format("%s", row);
        for (int column = 0; column < numColumns; column++) {
        	
        	/**Loop through each row and column entry and place its value in the table that ChannelVisualization makes.
        	*Currently, this is a dummy value, but in Sprint 3, we will have better implementation actually substituting values
        	*from channel analysis or leave as "-" if the value is NULL
        	*/
          visualizationData[row][column + 1] = "-";
        }
      }
    }
    return visualizationData;
  }

  /**
   * Creates a title to be used in the Header of the Visualization. If we weren't testing,
   * this would be protected not public.
   * 
   * @return, string that will name the graph/window
   */
  public String createTitle() {
    return String.format("Channel Analysis for graph %s\n", program.getName());
  }
  
  
  
  
  
  
  
  
  
}
