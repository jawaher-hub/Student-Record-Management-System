import java.util.*;
public class ProgramInterface {
    // to take input from user
    public static Scanner sr = new Scanner(System.in);
    private static StudentRecordManagement studentRecords = new StudentRecordManagement();
    // main menu appears to the user
    public void mainMenu() {
        System.out.println("\n ✧₊⁺ Student Management System ✧₊⁺");
        System.out.println(" 1. search student");
        System.out.println(" 2. add new student");
        System.out.println(" 3. show students in a certain academic level");
        System.out.println(" 4. Exit");
        System.out.println("enter your choice: ");
    }

    // for validating the user input
    public int validChoice(int min, int max) {
        while (true) {
            try {
                int choice = Integer.parseInt(sr.nextLine());
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("your choice must be between " + min + " and " + max);
            } catch (NumberFormatException e) {
                System.out.println("invalid input. you must enter a number");
            }
        }
    }
    // to load data and our structure

    public static void main(String[] args) {
        ProgramInterface program = new ProgramInterface();
        LoadDetails csv = new LoadDetails();
        csv.loadCSVToDataStructure(studentRecords);
        program.start();
    }

    public void start() {
        while (true) {
            mainMenu();
            int choice = validChoice(1, 4);
            switch (choice) {
                case 1 -> toSearchStudent();
                case 2 -> toAddStudent();
                case 3 -> toShowByLevel();
                case 4 -> {
                    System.out.println("Exiting the program ִֶָ࣪☾... ִֶָ࣪");
                    return;
                }
            }
        }
    }
    public void toSearchStudent() {
        System.out.println("\nSearch by:");
        System.out.println("1. ID");
        System.out.println("2. last name");
        System.out.println("3. first name");
        System.out.println("4. back to Main menu");
        int searchChoice = validChoice(1, 4);  // Validate the user choice for search type
        if (searchChoice == 4) {
            return;  // If the user chooses 4 go back to the main menu
        }

        String specific = "";
        switch (searchChoice) {
            case 1 -> {
                System.out.println("Enter the student ID: ");
                specific = sr.nextLine().trim();
            }
            case 2 -> {
                System.out.println("Enter last name: ");
                specific = sr.nextLine().trim().toLowerCase();
            }
            case 3 -> {
                System.out.println("Enter first name: ");
                specific = sr.nextLine().trim().toLowerCase();
            }
        }

        handleSearch(specific, searchChoice);
    }

    private void handleSearch(String specific, int searchChoice) {
        List<Student> foundStudents = new ArrayList<>();  // List to hold found students

        // If the search is by ID
        if (searchChoice == 1) {
            try {
                int id = Integer.parseInt(specific);
                Student student = studentRecords.searchById(id);
                if (student != null) {
                    foundStudents.add(student);
                }
            } catch (NumberFormatException e) {
                System.out.println("invalid ID format, enter a number");
                return;  // If the ID is not a valid number we exit the search
            }
        }
        // If the search is by last name
        else if (searchChoice == 2) {
            String fixedLastName = specific.trim().toLowerCase();
            List<Student> lastnamefounds = studentRecords.searchByLastName(fixedLastName);
            foundStudents.addAll(lastnamefounds);
        }
        // If the search is by first name
        else if (searchChoice == 3) {
            String fixedFirstName = specific.trim().toLowerCase();
            List<Student> firstnamesfound = studentRecords.searchByFirstName(fixedFirstName);
            foundStudents.addAll(firstnamesfound);

        }

        // If no students were found inform the user and return
        if (foundStudents.isEmpty()) {
            System.out.println("no students found for " + specific);
            return;
        }

        // If students are found, display them
        System.out.println("found students:");
        for (Student s : foundStudents) {
            System.out.println(s);
        }

        // If search is by ID, offer choices to edit, delete, or return
        if (searchChoice == 1) {
            System.out.println("\nChoose an action for the student:");
            System.out.println("1. edit the student");
            System.out.println("2. delete the student");
            System.out.println("3. return to main menu");
            int actionChoice = validChoice(1, 3);
            switch (actionChoice) {
                case 1 -> handleEditStudent(foundStudents.get(0));
                case 2 -> handleDeleteStudent(foundStudents.get(0));
                case 3 -> {return;
                }  // Return to the main menu
            }
        }
        // if search is by name, we ask the user to select a specific student by the id
        else {
            System.out.print("\nenter the ID of the student you want to edit or delete: ");
            String input = sr.nextLine().trim();

            try {
                int selectedId = Integer.parseInt(input);
                Student selectedStudent = studentRecords.searchById(selectedId);
                if (selectedStudent == null || !foundStudents.contains(selectedStudent)) {
                    System.out.println("invalid ID, choose an ID from the list");
                    return;
                }
                //  for editing or deleting the selected student
                handleStudentActions(selectedStudent);
            } catch (NumberFormatException e) {
                System.out.println("invalid input, enter a valid student ID");
            }
        }
    }
    // the case after search is done
    private void handleStudentActions(Student student) {
        System.out.println("choose an action:");
        System.out.println("1. edit the student");
        System.out.println("2. delete the student");
        System.out.println("3. return to Main Menu");
        int actionChoice = validChoice(1, 3);
        switch (actionChoice) {
            case 1 -> handleEditStudent(student);
            case 2 -> handleDeleteStudent(student);
            case 3 -> {return;}  // Return to the main menu
        }
    }

    private void handleEditStudent(Student student) {
        while (true) {
            // show the current details of the student
            System.out.println("1. ID (current: " + student.getId() + ")");
            System.out.println("2. last name (current: " + student.getLastName() + ")");
            System.out.println("3. first name (current: " + student.getFirstName() + ")");
            System.out.println("4. Date of Birth (current: " + student.getDateOfBirth() + ")");
            System.out.println("5. university level (current: " + student.getUniversityLevel() + ")");
            System.out.println("6. done editing");

            System.out.println("choose the detail u want to edit:");
            int editChoice = validChoice(1, 6);

            switch (editChoice) {
                case 1 -> {
                    System.out.println("enter new ID:");
                    int newId = validID();
                    student.setId(newId); // update ID
                }
                case 2 -> {
                    System.out.println("enter new last name:");
                    String newLastName = sr.nextLine().trim();
                    student.setLastName(newLastName); // update
                }
                case 3 -> {
                    System.out.println("enter new first name:");
                    String newFirstName = sr.nextLine().trim();
                    student.setFirstName(newFirstName); // update
                }
                case 4 -> {
                    System.out.println("enter new date of birth:");
                    String newdob = validDateOfBirth();
                    student.setDateOfBirth(newdob); // update
                }
                case 5 -> {
                    String newLevel = validLevel();
                    student.setUniversityLevel(newLevel); // Update Level
                }
                case 6 -> {
                    System.out.println("done editing the student.");
                    studentRecords.updateIndexes(student); // update indexes
                    return; // exit the edit menu
                }
            }
        }
    }




    private void handleDeleteStudent(Student student) {
        // ask user to confirm deletion
        System.out.print("are you sure you want to delete this student " + student.getFirstName() + " " + student.getLastName() + "? (yes/no): ");
        String confirm = sr.nextLine().trim();
        if (confirm.equalsIgnoreCase("yes")) {
            boolean delete = studentRecords.deleteStudent(student.getId());
            if (delete) {
                System.out.println("student deleted successfully!");
            } else {
                System.out.println("error: Student could not be deleted, please try again");
            }
        } else {
            System.out.println("deletion cancelled");
        }
    }
    private void toAddStudent(){
        // take the new student data
        int id = validID();
        System.out.println("enter student last name: ");
        String lastName = sr.nextLine().toLowerCase().trim();
        System.out.println("enter student first name: ");
        String firstName = sr.nextLine().toLowerCase().trim();
        String dob = validDateOfBirth();
        String level = validLevel();

        // adding the new student object
        Student newSt = new Student(id, firstName, lastName,dob,level );
        studentRecords.addStudent(newSt);
        System.out.println("student added successfully!!");
    }
    // in order to validate the id entered by the user
    public int validID(){
        while (true){
            try{
                System.out.println("enter the student ID: ");
                int id = Integer.parseInt(sr.nextLine());
                if(String.valueOf(id).length()!=5){
                    System.out.println("ID MUST be 5 digits");
                    continue;
                }
                if (studentRecords.searchById(id) != null){
                    System.out.println("a students with this id alraedy exsits");
                    continue;
                }
                return id;
            } catch (NumberFormatException e){
                System.out.println("ID should consist of numbers only");
            }
        }
    }
    private String validDateOfBirth() {
        while (true) {
            System.out.println("enter date of birth (dd/mm/yyyy):");
            String dob = sr.nextLine();
            // spliting the date into day, month, and year
            String[] parts = dob.split("/");
            int day, month, year;
            // check if the format is correct (dd/mm/yyyy)
            if (parts.length != 3) {
                System.out.println("wrong date format, Please enter in dd/mm/yyyy format.");
                continue;
            }


            try {
                day = Integer.parseInt(parts[0]);
                month = Integer.parseInt(parts[1]);
                year = Integer.parseInt(parts[2]);

                // Check if the month and day are valid
                if (month < 1 || month > 12 || day < 1 || day > 31) {
                    System.out.println("Invalid date, check the day and month");
                    continue;
                }
                return dob; // its a valid date
            } catch (NumberFormatException e) {
                System.out.println("Invalid date format, enter numbers in same format.");
            }
        }
    }

    private void toShowByLevel(){
        // asking user which level
        String level = validLevel();
        List<Student> s = studentRecords.searchByLevel(level);
        if (s.isEmpty()){
            System.out.println("no students in this level");
        } else {
            System.out.println("students at level "+level+": ");
            for (Student student : s){
                System.out.println(student);
            }
        }

    }
    public String validLevel() {
        while (true) {
            System.out.println("enter the university level (JR, FR, SO, SR):");
            String level = sr.nextLine().toUpperCase();

            if (level.equals("JR") || level.equals("FR") || level.equals("SO") || level.equals("SR")) {
                return level; // the level is valid
            } else {
                System.out.println("Invalid level. write it in this form: JR, FR, SO, SR.");
            }
        }
    }
}

