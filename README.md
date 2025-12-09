# Sprint3-Dec 12
# Readme High Level Overview 
Sprint 3 will finalize the ChannelAnalysis and ChannelVisualization components and complete the full system as specified. 
With Sprint 1 and Sprint 2 already covering initial design, UML structure, partial implementation, and early testing, this
final sprint will focus on finishing all required functionality and preparing the project for full delivery. The team will
complete the remaining logic for both ChannelAnalysis and ChannelVisualization, ensuring that channel allocation, formatting,
and conflict handling behave exactly as defined in the specification. JUnit testing will be expanded to fully cover both classes,
including edge cases, channel conflict scenarios, ect. JavaDoc documentation will be completed and HTML output generated for the
entire package. UML Class and Sequence diagrams will be updated one last time to reflect the final implementation. All feedback
from Sprint 2 will be attended to and resulting updates/additions will be made. At the end of the sprint the codebase will be final. 
# Sprint3 Completion Status  
	
	- Correct Sprint2 code: Completed
	
	- channelAnalysis code: Completed
	
	- UML Sequnce and Class Diagram Updates: Completed
	
	- Javadoc comments (ChannelAnalysis): Completed
	
	- Javadoc comments (ChannelAnalysis Tests): Completed
	
	- JUnit tests (ChannelAnalysis): Completed
	
	- Readme: Completed
	
	- Documentation Powerpoint: Completed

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


# Important Document: ChannelAnalysis JUnit file ("test" folder under cs2820-fall25)

	Contains all tests currently written for all of the existing methods of ChannelAnalysis. The general purpose
	is to certify the that our current implemetation of our methods in ChannelAnalysis has no obvious
	errors or flaws and correctly handles boundary conditions as well as multiple different imputs. 
	Has tests for:
		- buildChannelAnalysisTable()
		- isChannelConflict()
		- getChannelAnalysisTable()
		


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
	- Wrote JUnit test 1-4 for buildChannelAnalysisTable, test 1&2 for isChannelConflict
	- Made java doc for everything above. 
	
	Connor Pospisil
	- Wrote the Readme
	- Created new Powerpoint Documentation
	- Rechecked all Javadoc html files and comments
	- Leader of Project Documentation 

	
	Sean Mukunza 
	- Wrote JUnit Tests for

	Dallas Jackson
	- Helped double check work.

<br>



# Sprint2-Nov 21
# Readme High Level Overview 
Made Sprint2 branch, where we will be primarily working ChannelVisualization. Our goal is to mimic
most of what ProgramVisualization is doing, and use it as a skeleton to create ChannelVisualization and for it to be 
implemented when -ca parameter is utilized. This sprint will be accompanied with updates to our UML class diagrams
and sequence diagrams. All code that will be written for channelVisualization will have extensive java doc
comments to explain implementation and each method will be supplied with Junit tests that show possible use/edge cases.
A Documentation powerpoint will be created to discuss things in more detail, located in the "Design" folder.
The JUnit file in which we will be conducting all JUnit tests is named "ChannelVisualizationTest.java" will be in 
the "Test" folder. 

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

Finalize Documentation (README & Presentation) - Connor​

Write and Finalize all JavaDoc comments  - Collaborative​

Update and Finalize UML (Sequence/Class) Diagrams - Brandon​

Write and Finalize code for ChannelAnalysis - Collaborative​

Add/Finalize JUnit Tests (ChannelVisualization) - Collaborative​

Write/Finalize JUnit Tests (ChannelAnalysis) - Collaborative​

Regression Testing – Brandon/Connor​

Ensure Code Correctness and Following of All Requirements - Sean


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