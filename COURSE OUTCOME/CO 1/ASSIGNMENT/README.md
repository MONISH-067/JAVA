# CSA09 – Programming in Java | Assignment 1 (CO1)

**Student:** MONISH.L  **Register number:** 1972260035  **Institution:** SIMATS Engineering
**Repository:** https://github.com/MONISH-067/JAVA.git
**Java version:** JDK 21 (any JDK 17 or later works)
**Scenario:** Community Health-Centre Appointment and Queue Management System

## How to compile and run
Open a terminal inside a question folder.

| Folder | Compile | Run |
|---|---|---|
| q1 | `javac -d out BusinessRulesCheck.java` | `java -cp out BusinessRulesCheck` |
| q2 | `javac -d out DataRepresentation.java` | `java -cp out DataRepresentation` |
| q3 | `javac -d out PseudocodeTest.java` | `java -cp out PseudocodeTest` |
| q4 | `javac -d out ClassDesignDemo.java` | `java -cp out ClassDesignDemo` |
| q5 | `javac -d out StaticLifeCycleDemo.java` | `java -cp out StaticLifeCycleDemo` |
| q6 | `javac -d out InheritanceDemo.java` | `java -cp out InheritanceDemo` |
| q7 | `javac -d out PolymorphismDemo.java` | `java -cp out PolymorphismDemo` |
| q8 | `javac -d out AbstractionDemo.java` | `java -cp out AbstractionDemo` |
| q9 | `javac -d out $(find src -name "*.java")` | `java -cp out hc.app.Main` |
| q10 | `javac -d out $(find src -name "*.java")` | `java -cp out hc.app.Main` and `java -cp out hc.test.TestRunner` |

On Windows use `dir /s /b src\*.java > files.txt` then `javac -d out @files.txt`.

## Result for each question
| Q | Content | Evidence |
|---|---|---|
| Q1 | Inputs/outputs, classes, business rules, assumptions | `q1/analysis.md`, `q1/output.txt` |
| Q2 | Data types, arrays, validation, precision/overflow demo | `q2/output.txt`, `q2/output_screenshot.png` |
| Q3 | Pseudocode for slot allocation and next-patient selection | `q3/pseudocode.md`, `q3/output.txt` (15/15 pass) |
| Q4 | Patient, Doctor, Appointment, Bill; overloading, this, super | `q4/output.txt` |
| Q5 | Static token counter and patient count; object life cycle | `q5/output.txt` |
| Q6 | Patient hierarchy, UML, constructor order | `q6/uml_class_diagram.png`, `q6/output.txt` |
| Q7 | Overriding, overloading, dynamic dispatch, equals/hashCode | `q7/output.txt` |
| Q8 | Abstract class, two interfaces, default and static methods | `q8/output.txt` |
| Q9 | model/service/app packages, access control, validation | `q9/output.txt` |
| Q10 | Integrated prototype, 21 tests, tele-consultation and subsidy extension | `q10/test_output_base.txt` (16/16), `q10/test_output_extended.txt` (21/21), `q10/output_main.txt` |

Every question folder holds its source code (or analysis), `input_data.txt` (the input used; q10 reads `q10/input/patients.csv`) and output/test evidence. Each `output.txt` is the captured console output of the program in that folder. The `*_screenshot.png` files are images rendered from that captured text.
