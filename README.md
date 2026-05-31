# College Management System (CMS) - BN231 Assignment 2

## Structure
```
cms/
├── pom.xml                          # Maven build file
├── Bootstrap.java                   # Self-contained compile+test runner
├── src/
│   ├── main/java/cms/
│   │   ├── model/       Unit, Student, Instructor, UnitOffering, Enrolment
│   │   ├── view/        MainApp, MainFrame, UnitPanel, OfferingPanel,
│   │   │               InstructorPanel, StudentPanel, EnrolmentPanel, ReportPanel
│   │   ├── controller/  CMSController
│   │   └── util/        FileManager, SearchSort
│   └── test/java/cms/
│       ├── CMSControllerTest.java   (JUnit 4)
│       ├── ModelTest.java           (JUnit 4)
│       ├── SearchSortTest.java      (JUnit 4)
│       └── StandaloneTestRunner.java (no-dependency runner)
└── data/                            # Persisted .dat files (auto-created)
```

## How to run

### With Maven (recommended)
```bash
mvn test          # run JUnit tests
mvn package       # build jar
java -jar target/cms.jar   # launch GUI
```

### Without Maven (Java 11+)
```bash
java --add-modules jdk.compiler Bootstrap.java   # compile + run all tests
```

### Launch GUI after building
```bash
java -cp build/classes cms.view.MainApp
```

## Features
- Add/view units, unit offerings, instructors, students
- Enrol students in offerings
- Filter enrolment history by student or offering
- Reports: student enrolments & class allocations
- File persistence (serialization to data/ folder)
- Linear search & bubble sort algorithms
- MVC architecture

## Algorithms implemented (Q9)
- **Linear Search** – student by ID, unit by code, enrolments by student/offering
- **Bubble Sort** – students by name, units by code
