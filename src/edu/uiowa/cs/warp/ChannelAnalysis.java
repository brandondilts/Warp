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

  private Program program;
  /**
   * Table for schedule of WARP program
   */
  private ProgramSchedule programTable;
  /**
   * Determines if a conflict exists
   */
  private Boolean conflictExists;

  
  //added stuff Sprint3
  /**This is where we'll will build the cells of visualization, from programTable*/
  private ProgramSchedule finalTable;
  
  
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
    finalTable= buildChannelAnalysisTable(programTable);
    
  }
  
  
  public ProgramSchedule buildChannelAnalysisTable(ProgramSchedule programTable) {
	  //grab timeslots which is rows for programTable
	  int numTimeSlots = programTable.getNumRows();  
	  //get num of channels
	  int numChannels  = program.getNumChannels();   

	  //=get nodes/columns for programTable, which is 3 i.e. [A,B,C]
	  int numNodes=programTable.getNumColumns();
	  
	  //create the new object that will be copied to visualization
	  ProgramSchedule finalTable= new ProgramSchedule(numChannels,numTimeSlots);
	  
	  
	  //Make dsl to parse strings
	  WarpDSL dsl =new WarpDSL();
	  
	  for (int row=0;row < numTimeSlots;row++) {
		  for (int column=0;column<numNodes;column++) {
			  String cell = programTable.get(row, column);
			  
			  ArrayList<InstructionParameters> instructionParameters = dsl.getInstructionParameters(cell);
			  
			  for (InstructionParameters parameter : instructionParameters) {
				  
				  String name=parameter.getName();
				  String src=parameter.getSrc();
				  String snk=parameter.getSnk();
				  String coordinator=parameter.getCoordinator();
				  //channel is one less than it should be, need to figure why this thing aint workin
				  String channel=parameter.getChannel();
				  String flow=parameter.getFlow();
				  String listener =parameter.getListener();
				  
				  
				  
				  if (("pull".equals(name)) || ("push".equals(name))) {
					  String starterAnalysisCell= String.format("[%s]::%s:(%s:%s)", coordinator, flow, src, snk);
					  
					  //if finalTable entry is null, then put in instruction,
					  if (finalTable.get(Integer.valueOf(channel), row) ==null) {
						  
						  finalTable.set(Integer.valueOf(channel), row, starterAnalysisCell);
						  
						  
						//if theres something, there, then we need to append it
					  } else {
						  //grab whats there already
						  String firstPartOfCell=finalTable.get(Integer.valueOf(channel), row);
						  //make the next part
						  String appendedPart= String.format("%s:(%s:%s)", flow, src, snk);
						  
						  //add them together then set the table entry 
						  String cellPostAppend=firstPartOfCell +", " +appendedPart;
						  
						  finalTable.set(Integer.valueOf(channel), row, cellPostAppend);
						  
						  //set conflicts to true
						  conflictExists = true;
					  }
					  
					  
					  
				  } else {
					  continue;
				  }
				  //String starterAnalysisCell= String.format("[%s]::%s:(%s:%s)", coordinator, flow, src, snk);
				  
				  
				  Integer weiner =1+1;
				  
			  }
			  
			  
	

		  }
		  
	  }
	  
	  
	  
	  return finalTable;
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
	  
	  //return programTable;
	  return finalTable;
	  
     }
}
