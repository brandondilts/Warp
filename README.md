# CS2820 Fall 2025 WARP Project Code
This version 2.0 code base will be used for the University of Iowa 
CS 2820 Introduction to Software Development course. The code was 
developed by Steve Goddard for the WARP sensor network research project. 
It was first written in Swift and rewritten in Java. It was then 
rewritten again in an object-oriented programming style. It was a quick
hack, and it needs a lot of cleanup and refactoring. A perfect code base to teach
the value of software developement fundamentals!
<p>
This latest version (2.0) contains a full Graphical User Interface (GUI) and 
updated windows for displaying reports, tables, and GraphStream graphs. This 
version has also undergone signficant refactoring of GUI-related code, Warp.java, 
and the factory classes.
<br>

<p>
HW0-Sep 2: Set up our repositories on gitlab and installed eclipse+git to our machines.
Practiced using different run configurations, formatted the generated excel file, and updated
this read me to reflect these changes.
<br>

<p>
HW1-Sep 16: Made HW1 branch, and added a main to WorkLoad.java. Added additional functionality
to create an Options object and use it with an input file to create a Workload to do various requirements.
Added comments to make it easier to understand. Pushed changes on HW1, and merged to main and pushed as well. 
<br>

<p>
HW2-Sep 23: Worked with partner to add Java documentation to warp codes various files.
Files with added JavaDocs
-Warp.java
-Channels.java
-ChannelAnalysis.java
-ProgramVisualization.java
-VisualizationFactory.java
-WorkLoad.java
-Program.java

Below is the break down of work each partner did.

Brandon Dilts:
-part 2) Warp.java
-part 6) VisualizationFactory.java 
-part 7) WorkLoad.java
-part 8) Program.java


Carter Veen:
-part 3) Channels.java 
-part 4) ChannelAnalysis.java
-part 5) ProgramVisualization.java

<br>

<p>
HW3-Oct 7: Created HW3 branch and worked with partner to create Junit tests for
WorkLoad.java and Channel.java in the test files WorkLoadTest.java and ChannelsTest.java
respectively.

Below is the break down of work each partner did.

Brandon Dilts
-setup (make test files/folder)
-all of WorkLoadTest.java


Carter Veen
-all of ChannelsTest.java

<br>

<p>
HW4-Oct 7: Made HW4 branch and made a new top level folder "UML_LAB" where we created 
UML documents for the warp code (as well as their screenshots). These files include:
Visualization.uml, WorkLoad.uml, and Channel.uml



<br>

<p>
HW5-Oct 28: Made HW5 branch and refactored code for findNextAvailableChannel() in program.java. We also made 
new javaDoc comments as well as remade WorkLoad.uml/.umlcd to reflect these changes. 

Below is the break down of work each partner did.

Brandon Dilts
-Initialized javaDoc comments for entire base file program.java
-Added removeChannels(), and started its javaDoc.
-Checked uml, saved screenshot



Connor Pospisil
-Added updateChannel(), and started its javaDoc.
-Added findNewChannel(), and started its javaDoc.



<br>

# Sprint1-Nov 11: 
# Important Document: Sequence Diagram 
	Explanantion:
	- Generally speaking, low interest/relevant attribute sets/gets are not detailed.​

	- Also, ".getOptions()" calls are denoted only for the first few instances, then is forgone for
	  every other to reduce clutter​

	- Sequence diagram and its source code can be found in the top level folder named "Design
	  Folder"

# Important Document: Power Point
	Explanation: 
	General capturing of what we are planning to do. For example, it discusses the tasks to be done, a simple timeline to show order,
	a list of Who will do what, our testing plan, how we intend to document, and a simple explanation of important documents of a 
	sprint. 
	- Can be found in the "Design Folder"

# Readme's specific high-level overview

Made high level plan to execute in future sprints. Made a UML sequence diagram showing 
warp's process for 'ca' option. Also initialized UML class diagrams for ChannelAnalysis/Visualization. A
powerpoint explaining what our general workflow (i.e. explaining how each public method and it's potential 
public helpers will have at least one JUnit test to test functionality, java Doc will be utilized extensibly 
describing inputs/outputs/general logic, etc).

# Visualization Methods
	ChannelVisualization will need these methods:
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

<p>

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
		Now has features a much more detailed program flow with ChannelVisualization,
		better showing its interactions. Particularly the various calls made to it, 
		where it is getting some of its parameters, where it sends its response, as 
		well as illustrating the calls the our newly written methods.
	
	ChannelVisualization Class Diagram 
		Now Reflects added methods:
		 - displayVisualization()
		 - createHeader()
		 - createColumnHeader()
		 - createVisualizationData()
		 - createTitle()

# Important Document: Powerpoint (Design Folder)
	
	Overview document of the completed sections of this assignment,
	and has explanations for each of what had been added or planned. 

# Important Document: ChannelVisualization JUnit file (Test folder)

	Contains all tests currently written for the new methods of 
	ChannelVisualization. 

# Below is the break down of work each partner did (Sprint2):

	Brandon Dilts
	- Updataed the sequence diagram
	- Updated/double checked UML class diagrams are correct
	- Updated source code of channelVisualization, to have what is required for Sprint2
	- Gave Junit test the beforeEach setup/timer/basic framework.
	- Made test1&2 for createTitle()
	
	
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
