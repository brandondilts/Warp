package edu.uiowa.cs.warp;

import java.util.ArrayList;

import edu.uiowa.cs.warp.WarpDSL.InstructionParameters;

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

  /**Program from warp that contains scheduling table utilized later. */
  private Program program;
  /**
   * Table for schedule of WARP program
   */
  private ProgramSchedule programTable;
  /**
   * Determines if a conflict exists. Also made public for testing conflictExists getter.
   */
  public Boolean conflictExists;

  
  //added stuff Sprint3
  /**
   * This is where we'll will build the cells of visualization, from programTable. Also made public to access
   * it in test file. Realized this is better so we aren't testing buildChannelAnalysisTable and a getter method
   * in a single test this way. Keeps tests isolated and testing only one thing.
   */
  public ProgramSchedule finalTable;
  
  
  /**
   * Allows for a Channel analysis of the WARP program
   * 
   * @param warp The WARP program
   */
  ChannelAnalysis(WarpInterface warp) {
    this.program = warp.getProgram();
    this.programTable = program.getSchedule();
    conflictExists = false;
    
    
    //added stuff Sprint3
    /**Build the table that will be copied over to visualization.*/
    finalTable= buildChannelAnalysisTable(programTable);
    
  }
  
  /**This method is what creates the table that has all the actual channel analysis done. Iterates through
   * warp's program schedule and creates the table that will be shown in channel visualization, (minus the row+column
   * denoting what they stand for which is channel/timeslot in this case respectively). Should be private but is public for 
   * sake of testing.
   * 
   * @param programTable, this is warp's base program schedule used to mkae the finalTable
   * @return finalTable, ProgramSchedule that has the data that will be utilzied in the main chunk of ChannekVisualization's
   * table
   */
  public ProgramSchedule buildChannelAnalysisTable(ProgramSchedule programTable) {
	  /**grab number of channels and timeslots to iterate with later*/
	  int numTimeSlots = programTable.getNumRows();  
	  int numChannels  = program.getNumChannels();   

	  /**Get nodes/columns from programTable, so we can loop through it's cells.*/
	  int numNodes=programTable.getNumColumns();
	  
	  /**Create the main channel analysis table that will be copied to visualization*/
	  ProgramSchedule finalTable= new ProgramSchedule(numChannels,numTimeSlots);
	  
	  
	  /**Make dsl to parse strings*/
	  WarpDSL dsl =new WarpDSL();
	  
	  /**Loop through each cell of programTable first by rows then column and grab whats in that cell. */
	  for (int row=0;row < numTimeSlots;row++) {
		  for (int column=0;column<numNodes;column++) {
			  String cell = programTable.get(row, column);
			  
			  /**Get an array List where each value will contain instructionParameters. This will usually
			   * only be an arrayList of one except when looking at a cell in programTable that has an else/etc. 
			   */
			  ArrayList<InstructionParameters> instructionParameters = dsl.getInstructionParameters(cell);
			  
			  /**Loop through each of the given instructionParameters and get each all of their contents to make 
			   * strings later. 
			   */
			  for (InstructionParameters parameter : instructionParameters) {
				  
				  String name=parameter.getName();
				  String src=parameter.getSrc();
				  String snk=parameter.getSnk();
				  String coordinator=parameter.getCoordinator();
				  String channel=parameter.getChannel();
				  String flow=parameter.getFlow();
				  String listener =parameter.getListener();
				  
				  
				  /**If the name (basically the command) is pull/push, then make the string that contains
				   * the coordinator.
				   */
				  if (("pull".equals(name)) || ("push".equals(name))) {
					  String starterAnalysisCell= String.format("[%s]::%s:(%s:%s)", coordinator, flow, src, snk);
					  
					  /**If finalTable entry is null i.e. nothing has been placed yet, then 
					   * put the newly made string there.*/
					  if (finalTable.get(Integer.valueOf(channel), row) ==null) {
						  
						  finalTable.set(Integer.valueOf(channel), row, starterAnalysisCell);
						  
						  
						/**If not null, then there's an instruction already placed there i.e. a conflict.
						 * So instead append it and set conflict flag to true.
						 */
					  } else {
						  /**Grab whats there already.*/
						  String firstPartOfCell=finalTable.get(Integer.valueOf(channel), row);
						  
						  /**Make the appended part, which is the same thing as before but without the 
						   * coordinator restated.
						   */
						  String appendedPart= String.format("%s:(%s:%s)", flow, src, snk);
						  
						  /**Add them together, with correct formatting then set the table entry*/ 
						  String cellPostAppend=firstPartOfCell +", " +appendedPart;
						  
						  finalTable.set(Integer.valueOf(channel), row, cellPostAppend);
						  
						  /**Remember to set conflict to true*/
						  conflictExists = true;
					  }
					  
					  
					/**If the instruction in tht cell is "sleep" or "wait", then skip it. */  
				  } else {
					  continue;
				  }
				  
				  
			  }

		  }
		  
	  }
	  
	  
	  /**Return the final answer back to the constructor. */
	  return finalTable;
  }
  
  

  
  
  
  /**
   * Checks to see if there is a channel conflict.
   * 
   * @return true if there is a conflict, false if there isn't
   */
  public Boolean isChannelConflict() {
    return conflictExists;
  }
  
  /**
   * Schedule of WARP program.
   * 
   * @return finalTable, a ProgramSchedule that contains our ChannelAnalysis entries.
   */
  public ProgramSchedule getChannelAnalysisTable() {
        
	  /**Used to be return programTable but I wanted to keep programTable
	   * as is for reference so we made a new ProgramSchedule "finalTable"
	   * and that has our channelAnalysis instead, so this method reflects this */
	  return finalTable;
	  
     }
}
