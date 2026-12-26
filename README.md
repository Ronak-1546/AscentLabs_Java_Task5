# Report Card Generator

Reads names and three marks (out of 100) from `marks.txt`, calculates percentage and grade, and writes `report.txt`. Invalid lines are reported and skipped.

Grades: A+ 90, A 75, B 60, C 40, otherwise F.

## How to run

```
javac ReportCardGenerator.java
java ReportCardGenerator
```

## Sample run

```
$ java ReportCardGenerator
===== REPORT CARD =====
Ronak     84.33%  Grade A
Amit      95.00%  Grade A+
Line 3 skipped: invalid mark (abc)
Priya     35.00%  Grade F
Line 5 skipped: mark out of range (120)

Report saved to report.txt

$ java ReportCardGenerator missing.txt
File not found: missing.txt
```
