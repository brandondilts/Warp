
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
	documentation often more detailed compared to the higher level README. Goes over the major completed
	sections of this assignment, and has explanations for each of what had been added or planned.
	Right now it has slides on:
		- The New Methods (ChannelVisualization)
		- Updates to the Sequence Diagram
		- Updates to Class Diagrams
		- Our current JUnits tests (ChannelVisualization)
		- Our current Sprint3 plans, derived from the deliverables

# Important Document: ChannelVisualization JUnit file ("test" folder under cs2820-fall25)

	Contains all tests currently written for the new methods of 
	ChannelVisualization.
	Has tests for:
		- displayVisualization()
		- createHeader()
		- createColumnHeader()
		- createVisualizationData()
		- createTitle()

# Important Documents: JavaDoc html files (Design Folder -> Java Doc -> edu/uiowa/cs/warp)
	Javadoc comments have been added the modified ChannelVisualization as well as the created JUnit 
	ChannelVisualizationTest. New html files are of course created and found by the path above.
	These JavaDoc comments make our code more,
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
		test4 for createColumnHeader, test3 for createHeader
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
