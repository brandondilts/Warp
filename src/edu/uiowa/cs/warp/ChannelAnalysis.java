package edu.uiowa.cs.warp;

/**
 * Performs a channel analysis of the WARP program.
 * <p>
 * 
 * CS2820 Fall 2025 Project: Implement this class to analyze the use of
 * channels by the Warp program. A channel analysis table is created that
 * shows the nodes and flows using each channel in each time slot.
 * 
 * @author sgoddard
 * @version 2.0 Fall 2025
 *
 */
public class ChannelAnalysis {

  private Program program;
  /**
   * Table for schedule of WARP program
   */
  private ProgramSchedule programTable;
  /**
   * Determines if a conflict exists
   */
  private Boolean conflictExists;

  /**
   * Allows for a Channel analysis of the WARP program
   * 
   * @param warp The WARP program
   */
  ChannelAnalysis(WarpInterface warp) {
    this.program = warp.getProgram();
    this.programTable = program.getSchedule();
    conflictExists = false;
  }

  /**
   * Checks to see if there is a channel conflict
   * 
   * @return true if there is a conflict, false if there isn't
   */
  public Boolean isChannelConflict() {
    return conflictExists;
  }
  
  /**
   * Schedule of WARP program
   */
  public ProgramSchedule getChannelAnalysisTable() {
        // TODO implement this operation
        //throw new UnsupportedOperationException("not implemented");
	  return programTable;
     }
}
