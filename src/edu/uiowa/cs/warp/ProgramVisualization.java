package edu.uiowa.cs.warp;

/**
 * Builds a visualization of the Warp program. The 
 * program is sometimes called a scheduled because
 * it defines the order in which flows transmit their
 * messages through the sensor network. 
 * The display graph is created with GraphStream.
 * 
 * @author sgoddard
 * @version 2.0 Fall 2025
 * 
 */
public class ProgramVisualization extends Visualization {

/**
 * Suffix for output files
 */
  private static final String SOURCE_SUFFIX = ".dsl";
  /**
   * Table for schedule of WARP program
   */
  private ProgramSchedule sourceCode;
  /**
   * Schedule of WARP program
   */
  private Program program;
  /**
   * Determines if the deadlines for all flows are met
   */
  private Boolean deadlinesMet;
  /**
   * Options object to allow system to function
   */
  private Options warpOptions;

  /**
   * Allows for the setup for the visualization of the WARP program
   * @param warp The WARP Program
   */
  ProgramVisualization(WarpInterface warp) {
    super(warp, SOURCE_SUFFIX);
    this.program = warp.getProgram();
    this.sourceCode = program.getSchedule();
    this.deadlinesMet = warp.deadlinesMet();
    this.warpOptions = warp.getOptions();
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
    header.add(String.format("Scheduler Name: %s\n", program.getSchedulerName()));

    /* The following parameters are output based on a special schedule or the fault model */
    if (program.getNumFaults() > 0) { // only specify when deterministic fault model is assumed
      header.add(String.format("numFaults: %d\n", program.getNumFaults()));
    }
    header.add(String.format("M: %s\n", String.valueOf(program.getMinPacketReceptionRate())));
    header.add(String.format("E2E: %s\n", String.valueOf(program.getE2E())));
    header.add(String.format("nChannels: %d\n", program.getNumChannels()));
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

    if (deadlinesMet) {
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
    var orderedNodes = program.toWorkLoad().getNodeNamesOrderedAlphabetically();
    String[] columnNames = new String[orderedNodes.length + 1];
    columnNames[0] = "Time Slot"; // add the Time Slot column header first
    /* loop through the node names, adding each to the header */
    for (int i = 0; i < orderedNodes.length; i++) {
      columnNames[i + 1] = orderedNodes[i];
    }
    return columnNames;
  }

  /**
   * Sets up the data to be displayed in each of the rows and columns in the Visualization
   */
  @Override
  protected String[][] createVisualizationData() {
    if (visualizationData == null) {
      int numRows = sourceCode.getNumRows();
      int numColumns = sourceCode.getNumColumns();
      visualizationData = new String[numRows][numColumns + 1];

      for (int row = 0; row < numRows; row++) {
        visualizationData[row][0] = String.format("%s", row);
        for (int column = 0; column < numColumns; column++) {
          visualizationData[row][column + 1] = sourceCode.get(row, column);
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
    return String.format("WARP program for graph %s\n", program.getName());
  }
}
