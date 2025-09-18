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
-part 2) pretty much finished. Get one issue but i think its a problem with the professor's code not java doc comment

-part 6) VisualizationFactory.java is commented. But it has one issue with 

	"C:\Users\ddilt\git\cs2820-bdilts\src\edu\uiowa\cs\warp\VisualizationFactory.java:14: warning: use of default constructor, which does not provide a comment
	public class VisualizationFactory {"

	Which is the exact same issue part 2 was having despite both of them having 
	comments. I'll need to work that out
       
-part 7) WorkLoad.java
	-constructor done
	-setFlowsInDMorder() done
	-getFlowNamesInPriorityOrder() done
		-getFlowNamesInOriginalOrder() done-by accident not needed
	-setFlowsInRMorder() done
	-getNodesInFlow() done
	-setFlowNamesInOriginalOrder() done
		-setFlowNamesinPriorityOrder() also done by accident
	-setFlowsInPriorityOrder() done
	-getflowpriority done
	-setFlowPriority done
	-getFlowDeadline done
	
-part 8) Program.java looks good.

I'll go back over all of these and give them another pass over and make additional 
comments within each method if necessary

Carter Veen:
-
-

<br>

<p>
unfinished for HW2

3)develop comments for summary, attributes, and methods in Channels.java
4)develop comments for attributes, and methods in ChannelAnalysis.java
5)develop comments for attributes, and methods in ProgramVisualization.java.

<br>