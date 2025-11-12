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

  private static final String SOURCE_SUFFIX = ".ch";
  private static final String OBJECT_NAME = "Channel Analysis";
  private WarpInterface warp;
  private ChannelAnalysis ca;

  
  
  //added
  private Options warpOptions;
  private Program program;
  
  ChannelVisualization(WarpInterface warp) {
    super(warp, SOURCE_SUFFIX);
    this.warp = warp;
    this.ca = warp.getChannelAnalysis();
    
    
    //added
    this.warpOptions = warp.getOptions();
    this.program=warp.getProgram();
    
  }
  
  
  
  /**
   * Displays the VIsualization of the WARP Program
   */
  @Override
  protected GuiWindow displayVisualization() {
    return new GuiWindow(warpOptions, createTitle(), createColumnHeader(), createVisualizationData());
  }

  /**
   * Creates a header for the visualization.
   * Includes the program name, scheduler name, 
   * number of faults, min packet reception rate, 
   * end to end reliability, and number of channels
   */
  @Override
  protected Description createHeader() {
    Description header = new Description();

    header.add(createTitle());
    header.add(String.format("Scheduler Name: %s\n", warpOptions.getSchedulerName()));

    /* The following parameters are output based on a special schedule or the fault model */
    //if (warpOptions.getNumFaults() > 0) { // only specify when deterministic fault model is assumed
      //header.add(String.format("numFaults: %d\n", warpOptions.getNumFaults()));
    //}
    header.add(String.format("numFaults: %d\n", warpOptions.getNumFaults()));
    //header.add(String.format("M: %s\n", String.valueOf(warpOptions.getMinPacketReceptionRate())));
    //header.add(String.format("E2E: %s\n", String.valueOf(warpOptions.getE2E())));
    header.add(String.format("nChannels: %d\n", warpOptions.getNumChannels()));
    return header;
  }

  /**
   * Creates a footer for the Visualization.
   * States whether or not all flows meet their deadlines
   */
  @Override
  protected Description createFooter() {
    Description footer = new Description();
    String deadlineMsg = null;

    if (warp.deadlinesMet()) {
      deadlineMsg = "All flows meet their deadlines\n";
    } else {
      deadlineMsg = "WARNING: NOT all flows meet their deadlines. See deadline analysis report.\n";
    }
    footer.add(String.format("// %s", deadlineMsg));
    return footer;
  }

  /**
   * Creates Headers for each of the columns in the Visualization.
   * First column header is "Time Slot", and the rest are the node names
   */
  @Override
  protected String[] createColumnHeader() {
    //var orderedNodes = program.toWorkLoad().getNodeNamesOrderedAlphabetically();
	int timeslots = program.toWorkLoad().getHyperPeriod();
    String[] columnNames = new String[timeslots + 1];
    columnNames[0] = "Channel/Time Slot"; // add the Time Slot column header first
    /* loop through the node names, adding each to the header */
    for (int i = 0; i < timeslots; i++) {
      columnNames[i + 1] = String.valueOf(i);
    }
    return columnNames;
  }

  /**
   * Sets up the data to be displayed in each of the rows and columns in the Visualization
   */
  @Override
  protected String[][] createVisualizationData() {
    if (visualizationData == null) {
      //int numRows = program.getSchedule().getNumRows();
      int numRows = warp.getNumChannels();
      int numColumns = program.toWorkLoad().getHyperPeriod();
      visualizationData = new String[numRows][numColumns + 1];

      for (int row = 0; row < numRows; row++) {
        visualizationData[row][0] = String.format("%s", row);
        for (int column = 0; column < numColumns; column++) {
          visualizationData[row][column + 1] = "-";
        }
      }
    }
    return visualizationData;
  }

  /**
   * Creates a title to be used in the Header of the Visualization
   * @return States the name of the program the visualization is for
   */
  private String createTitle() {
    return String.format("Channel Analysis for graph %s\n", program.getName());
  }
  
  
  
  
  
  
  
  
  
}
