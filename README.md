# Student Record Management System

A JavaFX-based desktop application developed for managing student records. This project focuses on efficient data handling using specialized data structures for searching and sorting operations.

## Key Features
* **High Performance Search:** Utilizes HashMap for O(1) constant-time lookups by Student ID and TreeMap for alphabetical sorting.
* **Interactive Dashboard:** Provides a visual interface with real-time statistics including total student counts and breakdowns by academic level (FR, SO, JR, SR).
* **Full CRUD Operations:** Supports adding, editing, and deleting student records with automatic synchronization of internal indexes.
* **Data Persistence:** Automatically loads and stores student data using CSV file integration.
* **Input Validation:** Includes logic to verify ID formats, name entries, and date strings to prevent data corruption.

## How to Run
1. **Prerequisites:** * Install Java JDK (version 21 or higher recommended).
   * Download the JavaFX SDK compatible with your operating system.
2. **Clone the Project:**
3. **Compile and Execute:** * Use the following command in your terminal, replacing the path with your local JavaFX library location: `java --module-path "C:/path/to/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml -cp "src;." StudentManagementGUI`
4. **Run the GUI java file**
   
## CSV Database Format
The application expects a students-details.csv file with the following header structure:
ID,FirstName,LastName,DateOfBirth,Level

## Project Structure
- src/StudentManagementGUI.java: Manages the JavaFX stage, scene, and event listeners.

- src/StudentRecordManagement.java: Contains the logic for the HashMaps and TreeMaps used for indexing.

- src/Student.java: The object model containing student attributes and getter/setter methods.

- src/LoadDetails.java: Logic for parsing the CSV file and populating the data structures.
