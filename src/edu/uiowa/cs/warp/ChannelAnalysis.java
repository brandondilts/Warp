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
  /**Initialized program from program.java with initialized schdule and more  */
  private Program program;
  /**Made from programschedule.java that extends table, makes a schedule table */
  private ProgramSchedule programTable;
  /**Boolean value that gets set false by ChannelAnalysis if there isn't a conflict  */
  private Boolean conflictExists;

  
  /**Gets initializes this program to grab warp.getprogram as set its programTable
   * equal to program.getSchedule
   * 
   * @param warp interface that extends functionality to other classes
   */
  ChannelAnalysis(WarpInterface warp) {
    this.program = warp.getProgram();
    this.programTable = program.getSchedule();
    conflictExists = false;
  }
  
  /**Getter for private Boolean conflictExists. 
   *
   * @return conflictExists Boolean value that returns false if there is no conflict
   */
  public Boolean isChannelConflict() {
    return conflictExists;
  }
}
