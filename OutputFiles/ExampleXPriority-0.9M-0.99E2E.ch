Channel Analysis for graph ExampleX
Scheduler Name: Priority
M: 0.9
E2E: 0.99
nChannels: 16
Channel/Time Slot	0	1	2	3	4	5	6	7	8	9	10	11	12
0	-	-	-	-	-	-	-	-	-	-	-	-	-
1	[A]::F0:(A:B)	-	-	-	[C]::F1:(C:B)	-	-	-	-	-	-	-	-
2	-	[B]::F0:(B:C), F0:(A:B)	-	-	-	-	-	-	-	-	-	-	-
3	-	-	[B]::F0:(B:C), F0:(A:B)	-	-	-	-	-	-	[C]::F1:(C:B)	-	-	-
4	-	-	-	[B]::F0:(B:C)	-	[A]::F0:(A:B)	-	-	-	-	-	-	-
5	-	-	-	-	-	-	[B]::F0:(B:C), F0:(A:B)	-	-	-	-	-	-
6	-	-	-	-	-	-	-	[B]::F0:(B:C), F0:(A:B)	-	-	-	-	-
7	-	-	-	-	-	-	-	-	[B]::F0:(B:C), F1:(C:B)	-	-	-	-
8	-	-	-	-	-	-	-	-	-	-	[B]::F1:(B:A)	-	-
9	-	-	-	-	-	-	-	-	-	-	-	[B]::F1:(B:A)	-
10	-	-	-	-	-	-	-	-	-	-	-	-	[B]::F1:(B:A)
11	-	-	-	-	-	-	-	-	-	-	-	-	-
12	-	-	-	-	-	-	-	-	-	-	-	-	-
13	-	-	-	-	-	-	-	-	-	-	-	-	-
14	-	-	-	-	-	-	-	-	-	-	-	-	-
15	-	-	-	-	-	-	-	-	-	-	-	-	-
// WARNING: NOT all flows meet their deadlines. See deadline analysis report.
