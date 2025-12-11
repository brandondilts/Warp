# Sprint3-Dec 12
# Readme High Level Overview 
Sprint 3 finalized the ChannelAnalysis and ChannelVisualization components, completing the system as specified. With Sprint 1
and Sprint 2 having already established the design, UML structure, core functionality, and early testing foundation, this sprint
focused on finishing all required features and preparing the project for final delivery. The remaining logic for both ChannelAnalysis
and ChannelVisualization was completed, ensuring that channel allocation, formatting, and conflict handling behaved exactly as defined
in the specification. JUnit testing was expanded to fully cover both classes, including edge cases and channel conflict scenarios.
JavaDoc documentation was finished, and HTML output was generated for the entire package. UML Class and Sequence diagrams were updated
one final time to reflect the completed implementation. All feedback from Sprint 2 was addressed, and necessary updates were implemented.
At the end of this sprint, the codebase reached its final state—fully functional, tested, and documented.


# Sprint 3 – High-Level Plans

- Finalize ChannelAnalysis and ChannelVisualization functionality

- Complete logic for channel allocation, formatting, and conflict detection

- Finalize implementation of all helper/internal methods introduced in prior sprints as needed

- Expand JUnit testing to fully cover both classes (including edge and conflict cases) and validate our classes
  against expected .ch outputs. 

- Complete JavaDoc comments for all classes and generate final HTML documentation

- Update UML Class and Sequence diagrams to reflect final implementation and runtime flow

- Address remaining feedback from Sprint 2 and resolve outstanding issues

- Ensure final code is clean, consistent with the style guide, and fully operational

- Prepare repository for final submission, fully tested and documented

# Sprint3 Completion Status  
	
	- Correction of Sprint2 ChannelVisualization: Completed
	
	- Correction of Sprint2 ChannelVisualizationTest: Completed
	
	- channelAnalysis code: Completed
	
	- UML Sequnce and Class Diagram Updates: Completed
	
	- Javadoc comments (ChannelAnalysis): Completed
	
	- Javadoc comments (ChannelAnalysis Tests): Completed
	
	- JUnit tests (ChannelAnalysis): Completed
	
	- Readme: Completed
	
	- Documentation Powerpoint: Completed

# Important Document: Powerpoint (Design Folder)
	
	Simple overview powerpoint originating from Sprint1, now with the additions of Sprint2 and Sprint3. It provides a overhead
	documentation often more detailed compared to the higher level README, goes over the major completed
	sections of this assignment, and has explanations for both of what has been added or planned.
	
	A Sprint3 section has be added, and it now has slides covering:
		- Updates from what Sprint2 had
		- The New Methods (ChannelAnalysis)
		- Updates to the Sequence Diagram
		- Updates to Class Diagrams
		- Our current JUnits tests (ChannelAnalysis)
		- Our JavaDocs


# Important Documents: Sequence Diagram and Class Diagrams (Design Folder)
	
	- Sequence Diagram
	
		In general, the sequence diagram will represent the lifespan/instantiation time
		of any object/class. It gives a visual representation of what is happening when
		in this code.​​
		
		We added​ more details to the section of the sequence diagram that covers when 
		getChannelAnalysis is called in VisualizationFactory. This includes when DSL is made,
		etc. More details are covered in the presentation. 
	
	- ChannelAnalysis Class Diagram 
	
		Diagram now Reflects:
			1) Added method:
				buildChannalAnalysisTable
				
			2) ChannelAnalysis's interactions with the ProgramSchedule and Program

# Important Document: ChannelAnalysis JUnit file ("test" folder under cs2820-fall25)

	Contains all tests currently written for all of the existing methods of ChannelAnalysis. The general purpose
	is to certify the that our current implemetation of our methods in ChannelAnalysis has no obvious
	errors or flaws and correctly handles boundary conditions as well as multiple different imputs. 
	Has tests for:
		- buildChannelAnalysisTable()
		- isChannelConflict()
		- getChannelAnalysisTable()
		
	General Channel Analysis Testing Criteria:
		- Dimensionality: Verify correct row and column counts for all input files.	
		- Scaling: Ensure correct column counts for large-scale input files.
		- Data Accuracy: Check accurate cell formatting and content in edge positions.	
		- Input Robustness: Ensure table supports unusual flow and node names.	
		- Conflict Detection:	
			- Detect conflicts when present.
			- Confirm no conflicts when input has none.	
		- Conflict Reporting: Validate isChannelConflict returns true/false correctly.	
		- Table Retrieval:
			- Confirm table retrieval method works.
			- Ensure the method returns a direct reference (not a copy) to the table.

# Important Documents: JavaDoc html files (Design Folder -> Java Doc -> edu/uiowa/cs/warp)
	Javadoc comments have been added to the modified ChannelAnalysis as well as the created JUnit 
	ChannelAnalysisTest. New html files are of course created and found by the path above.
	These JavaDoc comments make our code more:
		- Readable
		- Maintainable
		- Understable
		- Cleaner

# Below is the break down of work each partner did (Sprint3):

	Brandon Dilts
	- Updated the UML Sequence and Class Diagrams
	- Wrote code for ChannelAnalysis
	- Wrote all JUnit tests in ChannelAnalysisTest except for getChannelAnalysisTable
	- Updated channelVisualization to have createFooter() method and made tests for it
	- Broke up ChannelVisualizationTest's createVisualizationData() to multiple smaller tests.
	- Made java doc for everything above. 
	- Leader of Project Coding
	
	Connor Pospisil
	- Wrote the Readme
	- Created new Powerpoint Documentation
	- Rechecked all Javadoc html files and comments, correcting any that were missing
	- Wrote some more tests for ChannelVisualizationTest
	- Leader of Project Documentation 

	
	Sean Mukunza 
	- Wrote JUnit Tests for getChannelAnalysisTable
	- Helped double check work and following of requirements and deliverables 

	Dallas Jackson
	- Helped double check work and following of requirements

<br>



# Sprint2-Nov 21
# Readme High Level Overview 
Sprint 2 was focused on advancing the visualization component and establishing the foundation
required for full channel analysis in Sprint 3. During this sprint, the ChannelVisualization
class was implemented to a functional state, allowing output to be generated and displayed using
both the -d and -gui runtime options. Core method structures were developed, and helper methods were
introduced and documented. Both UML Class and Sequence Diagrams were updated to reflect the new methods
and the evolving program flow. JUnit tests were written to validate visualization behavior and ensure early
correctness during development. JavaDoc comments were expanded and HTML pages regenerated to keep documentation
accurate and accessible. In addition, a progress update and overview as well as a future task breakdown were added 
to the README and documentation powerpoint, outlining responsibilities and work remaining for the final sprint.
By the end of Sprint 2, ChannelVisualization pipeline was operational, documented, and ready for integration with
what will be completed ChannelAnalysis logic in Sprint 3.
# Sprint2 Completion Status  
	
	- channelVisualization code: Complete
	
	- UML Sequnce and Class Diagram Updates: Complete
	
	- Javadoc comments (ChannelVisualization): Complete
	
	- Javadoc comments (ChannelVisualization Tests): Complete
	
	- JUnit tests (ChannelVisualization Tests): Complete 
	
	- Plan for Sprint3: Complete
	
	- Readme: Complete
	
	- Documentation Powerpoint: Complete 

# Important Documents: Sequence Diagram and Class Diagrams (Design Folder)
	
	Sequence Diagram
	
		In general, the sequence diagram will represent the lifespan/instantiation time
		of any object/class. It gives a visual representation of what is happening when
		in this code.​​
		
		The Sequence diagram has been updated to better reflect what is happening in
		executeVisualization, specifically toFile() and toDisplay. These parts of
		createVisualization(warp, "..".CHANNEL) that are being invoked,
		heavily interact with our new overloaded methods in channelVisualization, and
		the sequence diagram reflects this.​
	
	ChannelVisualization Class Diagram 
		Now Reflects added methods:
		 - displayVisualization()
		 - createHeader()
		 - createColumnHeader()
		 - createVisualizationData()
		 - createTitle()

# Important Document: Powerpoint (Design Folder)
	
	Simple overview powerpoint from Sprint1, now with the additions of Sprint2. It provides a overhead
	documentation often more detailed compared to the higher level README, goes over the major completed
	sections of this assignment, and has explanations for both of what has been added or planned.
	
	A Sprint2 section has be added, and it now has slides covering:
		- The New Methods (ChannelVisualization)
		- Updates to the Sequence Diagram
		- Updates to Class Diagrams
		- Our current JUnits tests (ChannelVisualization)
		- Our current Sprint3 plans, derived from the deliverables

# Important Document: ChannelVisualization JUnit file ("test" folder under cs2820-fall25)

	Contains all tests currently written for the new methods of ChannelVisualization. The general purpose
	is to certify the that our current implemetation of our methods in ChannelVisualization has no obvious
	errors or flaws and correctly handles boundary condition as well as multiple different imputs. 
	Has tests for:
		- displayVisualization()
		- createHeader()
		- createColumnHeader()
		- createVisualizationData()
		- createTitle()

# Important Documents: JavaDoc html files (Design Folder -> Java Doc -> edu/uiowa/cs/warp)
	Javadoc comments have been added to the modified ChannelVisualization as well as the created JUnit 
	ChannelVisualizationTest. New html files are of course created and found by the path above.
	These JavaDoc comments make our code more:
		- Readable
		- Maintainable
		- Understable
		- Cleaner

# Below is the break down of work each partner did (Sprint2):

	Brandon Dilts
	- Updated the sequence diagram
	- Updated source code of channelVisualization, to have most of what is required for Sprint2
	- Gave Junit test the beforeEach setup/timer/basic framework.
	- Made test1/2/3 for createTitle(), channelVisualizationMaker helper function in test file, 
		test4 for createColumnHeader, test3/4/5 for createHeader, and fixed last part of test1 createVisualizationData()
	- Updated UML class diagrams
	- Added minor details on presentation
	
	Connor Pospisil
	- Wrote the Readme
	- Overall Documentation, updated powerpoint
	- Updated Class Diagrams and uploaded images
	
	Sean Mukunza 
	- created Junit test file
	- Wrote tests for displayVisualization(), createHeader(),
	  createColumnHeader(), createVisualizationData()
	- Test file JavaDocs
	
	Dallas Jackson
	- 

# Our current plans for Sprint3

### Finalize Documentation (README & Presentation) - (Connor)
	A Sprint 3 README will be added to the project and our powerpoint will be updated with new Sprint 3 information.
	​

### Write and Finalize all JavaDoc comments  - (Connor/Sean/Brandon)

	​Javadoc comments and files will be written and made for the following in Sprint 3:
		- All code in new ChannelAnalysis:
			Code primarily in the form of a method buildChannelAnalysis() and other existing methods
			  isChannelConflict() and getChannelAnalysisTable().
			  
		- All code in the new test file for ChannelAnalysis				
			- Refering to all of the tests for buildChannelAnalysis(), isChannelConflict(), and getChannelAnalysisTable()
	
		- All updates made to ChannelVisualization
			
		- All updates made to ChannelVisualizationTest
		
	This will be done collaboratively 

### Update and Finalize UML (Sequence/Class) Diagrams - (Brandon)

    Relevent Class Diagrams (ChannelAnalysis) will be created and uploaded:
		-New changes to ChannelAnalysis will be reflected with updates to the class Diagram
​
	This will be done largely by Brandon

### Write and Finalize code for ChannelAnalysis - (Brandon/Sean/Connor)

	Code will be written to get ChannelAnalysis functionality. This will consist of a new primary method buildChannelAnalysisTable,
    and may also feature some changes to the methods isChannelConflict and getChannelAnalysisTable if we consider it needed.
    	- Brandon will take charge in buildChannelAnalysisTable, Sean and Connor will overlook and debug if needed.  
    
    This will be collaborative 

### Add/Finalize JUnit Tests (ChannelVisualization) - (Brandon) 

	- New tests for ChannelVisualization will continue to be added to in our test file or existing ones will simply be updated
	  as needed to responed to new ideas and or feedback.
	  
	  This will largely be done by Brandon. ​

### Write/Finalize JUnit Tests (ChannelAnalysis) - (Brandon/Sean)

	JUnit test file will be created for ChannelAnalysis, containing all tests for the methods buildChannelAnalysis(),
	isChannelConflict(), and getChannelAnalysisTable(). 
	
	Testing Criteria:
		- Table must match ChannelAnalysis output
		- Conflicts must be detected and handled
		- GUI must render without errors
		- Table must be built correctly (Same format)

	Testing will be done by Brandon and Sean, reviewed by Connor​

### Regression Testing – (Brandon/Connor)

	Once the code is all finalized, regression tests will be run with multiple example files such as exampleX, 
	StessTest4, ect to ensure entire codebase still works as intened.
	
	This will be done by both Brandon and Connor​

### Ensure Code Correctness and Following of All Requirements - (Dallas)
	Requirements will be double checked and verification will be attempted
	
	This will be done mostly by Dallas

<br>


# Sprint1-Nov 11: 

# Readme's specific high-level overview
Made high level plan to execute in future sprints. Made a UML sequence diagram showing 
warp's process for 'ca' option. Also initialized UML class diagrams for ChannelAnalysis/Visualization. A
powerpoint explaining what our general workflow (i.e. explaining how each public method and it's potential 
public helpers will have at least one JUnit test to test functionality, java Doc will be utilized extensibly 
describing inputs/outputs/general logic, etc).

# Sprint1 Completion Status
	
	- Readme: Complete
	
	- UML Sequence Diagram: Complete
	
	- Documentation Powerpoint: Complete


# Important Document: Sequence Diagram (Design Folder) 

	In general, the sequence diagrams purpose will be to represent the lifespan/instantiation
	time of any object/class. The content gives a visual representation of what is happening when
	in this code, such as the calls and responses, documenting the complicated interactions of
	various classes, interfaces, and so on. 
	
	Notes:
	- Generally speaking, low interest/relevant attribute sets/gets are not detailed.​

	- Also, ".getOptions()" calls are denoted only for the first few instances, then is forgone for
	  every other to reduce clutter​



# Important Document: Power Point (Design Folder)
	Simple overview powerpoint, serving the purpose of a design/project plan document. It provides a overhead
	documentation often more detailed compared to the higher level README, goes over the major completed
	sections of this assignment, and has explanations for both of what has been added or planned. It will
	be continuously added to as sprints progress. 
	
	Right now it has slides covering:
		- Our current plans for the general task breakdown and assignment
		- Project Timeline
		- UML Sequence Diagram
		- How documentation for the project will be done
		- How testing for the project will be done
		- Our current brainstormed methods to ChannelVisualization
		- Other usful documents (UML Class Diagrams)
	
# Brainstormed Methods for ChannelVisualization
	Below are all of the methods we currently believe ChannelVisualization will
	need in future implementation. These are largely inspired by the very similar
	class ProgramVisualization.
	
	Methods:
		- displayVisualization()
		- createHeader()
		- createFooter()
		- createColumnHeader()
		- createVizualizationData()
		- createTitle()


# Below is the break down of work each partner did (Sprint1) 

	Brandon Dilts
	- Created the Sequence Diagram 
	- created uml diagrams for later sprints.

	Connor Pospisil
	- Documentation: Power point and Readme
	- Created UML Class diagram (potential future use)
	
	Sean Mukunza 
	- Documentation: Power point and Readme
	
	Dallas Jackson
	- Documentation: Power point

<br>