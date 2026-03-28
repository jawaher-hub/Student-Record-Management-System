public class Student {
    // defining the variables for the student record
    private int id;
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private String universityLevel;
    // student constructor
    public Student(int id, String firstName,String lastName, String dateOfBirth, String universityLevel){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.universityLevel = universityLevel;
    }
    // getters
    public int getId(){
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getUniversityLevel() {
        return universityLevel;
    }
    // setters

    public void setId(int id) {
        this.id = id;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName.trim().toLowerCase();
    }

    public void setLastName(String lastName) {
        this.lastName = lastName.trim().toLowerCase();
    }

    public void setUniversityLevel(String universityLevel) {
        this.universityLevel = universityLevel;
    }

    @Override
    public String toString(){
        return "Student: "+id+", "+lastName+", "+firstName+", "+dateOfBirth+", "+universityLevel;
    }
}
