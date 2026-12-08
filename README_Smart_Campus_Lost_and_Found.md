# Smart Campus Lost & Found Management System

A JavaFX desktop application that helps students and faculty members
report, search for, and recover belongings misplaced within a college
campus.

## Project Overview

Items such as identity cards, books, bags, water bottles, and electronic
accessories can be misplaced in classrooms, laboratories, libraries,
canteens, and other campus locations. This application provides a
centralized desktop interface for recording lost and found reports and
managing them in an organized way.

Users can submit lost-item or found-item reports, view all reports,
search and filter records, identify possible matches, mark items as
returned, and delete selected reports.

## Features

-   **Report Lost Items:** Record the item name, colour, category,
    last-seen location, date, description, and reporter name.
-   **Report Found Items:** Record the item details, found location,
    date, description, and finder name.
-   **View All Reports:** Display records in a table with report ID,
    type, item name, colour, category, location, date, and status.
-   **Search Reports:** Search using report ID, item name, colour,
    category, location, or description.
-   **Filter Reports:** Filter records by `ALL`, `LOST`, `FOUND`, or
    `RETURNED`.
-   **Find Possible Matches:** Compare open lost and found reports using
    item name, colour, and category (case-insensitive).
-   **Mark as Returned:** Update a selected report's status from `OPEN`
    to `RETURNED`.
-   **Delete Reports:** Remove a selected report after confirmation.
-   **Dashboard Summary:** Display total reports, lost items, found
    items, and returned items.
-   **Local Data Persistence:** Save and load records using Java object
    serialization.

## Technologies Used

  -----------------------------------------------------------------------
  Technology / Concept                Purpose
  ----------------------------------- -----------------------------------
  Java (JDK 21 target)                Core programming language and
                                      runtime

  JavaFX 21                           Graphical user interface and event
                                      handling

  Maven                               Dependency management and project
                                      build/run configuration

  ArrayList                           Stores item objects in memory

  ObservableList                      Keeps JavaFX table data
                                      synchronized with collection
                                      changes

  FilteredList                        Applies search and report filters

  Object Serialization                Saves and restores item records

  Exception Handling                  Handles file access and application
                                      errors
  -----------------------------------------------------------------------

## Project Structure

``` text
SmartCampusLostFound/
├── pom.xml
└── src/
    └── main/
        └── java/
            └── com/
                └── smartcampus/
                    ├── SmartCampusApp.java
                    ├── model/
                    │   ├── Item.java
                    │   ├── LostItem.java
                    │   └── FoundItem.java
                    └── data/
                        └── CampusData.java
```

### Main Classes

-   **`SmartCampusApp.java`** --- Main JavaFX application. Builds the
    dashboard, report form, search and filter controls, table, and
    action buttons.
-   **`Item.java`** --- Abstract parent class containing common item
    fields, getters, status setter, and matching method.
-   **`LostItem.java`** --- Extends `Item`, stores the reporter name,
    and identifies the report type as `LOST`.
-   **`FoundItem.java`** --- Extends `Item`, stores the finder name, and
    identifies the report type as `FOUND`.
-   **`CampusData.java`** --- Loads and saves the list of item objects
    using Java serialization.

## Object-Oriented Programming Concepts

-   **Abstraction:** `Item` is an abstract class and declares
    `getType()` as an abstract method.
-   **Encapsulation:** Item fields are private and accessed through
    public getter methods and a controlled status setter.
-   **Inheritance:** `LostItem` and `FoundItem` extend the common `Item`
    class.
-   **Polymorphism:** Both subclasses implement `getType()`, and the
    application stores both through `Item` references.

## Requirements

-   JDK 21
-   Apache Maven
-   Visual Studio Code (recommended) with the **Extension Pack for
    Java**
-   JavaFX 21 dependencies, which are configured through the project's
    Maven `pom.xml`

## Setup and Run

1.  Install JDK 21 and Apache Maven.

2.  Verify the installations in a new terminal:

    ``` bash
    java -version
    mvn -version
    ```

3.  Open the project folder containing `pom.xml` in Visual Studio Code
    or a terminal.

4.  Ensure the Java source files are placed in the package paths shown
    in the project structure.

5.  Run the application from the project root directory:

    ``` bash
    mvn clean javafx:run
    ```

Maven downloads the dependencies declared in `pom.xml` and launches
`com.smartcampus.SmartCampusApp`.

## How to Use

1.  Launch the application.
2.  Choose the report type: `LOST` or `FOUND`.
3.  Enter the item details, including name, colour, category, location,
    date, description, and reporter/finder name.
4.  Submit the report.
5.  Use the search field or filter control to locate reports.
6.  Use the possible-match action to compare open lost and found
    reports.
7.  Select a report to mark it as returned or delete it.

## Data Storage

The application stores records locally in a file named:

``` text
campus-items.dat
```

`CampusData` uses `ObjectOutputStream` to save the item list and
`ObjectInputStream` to load it when the application starts. The file is
created in the application's working directory when records are saved.

**Note:** The current version stores data on the computer where it is
run. It does not synchronize records between multiple devices. Keep a
backup of `campus-items.dat` if the records need to be preserved.

## Testing

The project documentation lists 10 functional test scenarios, including
report creation, required-field validation, searching, filtering,
matching, marking an item as returned, deletion, and persistence after
restarting the application.

The documentation marks these test cases as **Not Run**. They should be
executed in the development environment before being reported as passed.

## Current Limitations

-   Records are stored locally on one computer.
-   Matching requires item name, colour, and category to match exactly,
    ignoring case.
-   No user login or role-based access is included.
-   No email or in-app notifications are included.
-   Existing reports cannot currently be edited.
-   File-save errors are reported in the terminal rather than through
    the graphical interface.

## Future Enhancements

-   Add edit and update functionality for existing reports.
-   Support image uploads for item photographs.
-   Improve matching using partial text similarity and additional item
    attributes.
-   Add login and roles for students, staff, and administrators.
-   Add email or in-app notifications for possible matches.
-   Use a shared database or web service for multi-user access.
-   Add CSV or PDF report export.

## Academic Project Details

-   **Project:** The Smart Campus Lost & Found System
-   **Course:** Object Oriented Programming in Java
-   **Year / Semester:** Second Year B.Tech, First Semester
-   **Institution:** Vasireddy Venkatadri International Technological
    University (VVITU)
-   **Academic Year:** 2026--27
-   **Guide:** Mr. K. Mohan Krishna

### Project Team

-   2025DCSBT10016 --- Akkisetti B S Rama Chaitanya
-   2025DCSBT10076 --- Ballepuri Rohith Kumar
-   2025DCSBT10044 --- Amruthapudi Simonu
-   2025DCSBT10020 --- Akurathi Sumanth
-   2025DCSBT10011 --- Addepalli Charan Siddhartha

## References

-   Oracle --- [Java Platform
    Documentation](https://docs.oracle.com/en/java/)
-   OpenJFX --- [JavaFX Documentation](https://openjfx.io/)
-   Apache Maven --- [Maven
    Documentation](https://maven.apache.org/guides/)
-   Eclipse Adoptium --- [Temurin JDK Downloads](https://adoptium.net/)
-   Visual Studio Code --- [Java in Visual Studio
    Code](https://code.visualstudio.com/docs/languages/java)
