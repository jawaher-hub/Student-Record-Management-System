import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LoadDetails {

    // Method to load data into the student record system
    public void loadCSVToDataStructure(StudentRecordManagement studentRecords) {
        try {
            File file = new File("src/students-details.csv");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(",");

                // Check if the data format matches the required fields
                if (data.length == 5) {
                    int id = Integer.parseInt(data[0].trim());
                    String lastName = data[1].trim().toLowerCase();
                    String firstName = data[2].trim().toLowerCase();
                    String dateOfBirth = data[3].trim();
                    String level = data[4].trim().toUpperCase(); // Convert to uppercase for consistency

                    // Create a Student object and add it to the record system
                    Student student = new Student(id, firstName, lastName, dateOfBirth, level);
                    studentRecords.addStudent(student);
                }
            }
            scanner.close();
            System.out.println("Data is loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error in data format: " + e.getMessage());
        }
    }
}
