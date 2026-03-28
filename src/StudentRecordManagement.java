import java.util.*;
public class StudentRecordManagement {
    // defining map variables for the indicies
    public Map<Integer, Student> studentIndexID = new HashMap<>();
    public Map<String,List<Student>> indexLastName = new TreeMap<>();
    public Map<String,List<Student>> indexFirstName = new TreeMap<>();
    public Map<String,List<Student>> indexLevel = new TreeMap<>();
    // searching student by id
    public Student searchById(int id){
        return studentIndexID.get(id);
    }
    // searching by last name
    public List<Student> searchByLastName(String lastName) {
        String fixedLastName = lastName.toLowerCase().trim();
        System.out.println("searching for last name: " + fixedLastName);
        if (indexLastName.containsKey(fixedLastName)){
            return indexLastName.get(fixedLastName);
        } else {
            return new ArrayList<>();
        }
    }

    public List<Student> searchByFirstName(String firstName) {
        String fixedFirstName = firstName.toLowerCase().trim();
        System.out.println("searching for first name: " + fixedFirstName);
        if (indexFirstName.containsKey(fixedFirstName)){
            return indexFirstName.get(fixedFirstName);
        } else {
            return new ArrayList<>();
        }
    }

    // searching by academic level
    public List<Student> searchByLevel(String level){
        List<Student> result = indexLevel.get(level);
        if (result == null){
            return new ArrayList<>();
        }
        else{
            return new ArrayList<>(result);
        }
    }
    // adding a student
    public void addStudent(Student student) {
        // fix names to lowercase and trim
        // fix names into one format
        String fixedLastName = student.getLastName().trim().toLowerCase();
        String fixedFirstName = student.getFirstName().trim().toLowerCase();

        // adding the id
        studentIndexID.put(student.getId(), student);

        // adding the last name
        if (!indexLastName.containsKey(fixedLastName)) {
            indexLastName.put(fixedLastName, new ArrayList<>());
        }
        indexLastName.get(fixedLastName).add(student);

        // adding the first name
        if (!indexFirstName.containsKey(fixedFirstName)){
            indexFirstName.put(fixedFirstName, new ArrayList<>());
        }
        indexFirstName.get(fixedFirstName).add(student);

        // adding the university level
        if (!indexLevel.containsKey(student.getUniversityLevel())){
            indexLevel.put(student.getUniversityLevel(), new ArrayList<>());
        }
        indexLevel.get(student.getUniversityLevel()).add(student);

        //System.out.println("adding student: " + student);


    }



    // deleting a student
    public boolean deleteStudent(int id) {
        Student s = studentIndexID.remove(id);
        // there is no student with the given id
        if (s == null) {
            return false;
        }
        // also should remove from the last name index
        List<Student> lastNameList = indexLastName.get(s.getLastName());
        if (lastNameList != null) {
            lastNameList.remove(s);
            if (lastNameList.isEmpty()) {
                indexLastName.remove(s.getLastName());
            }
        }
        // the same as lastname index removing
        List<Student> firstNameList = indexFirstName.get(s.getFirstName());
        if (firstNameList != null) {
            firstNameList.remove(s);
            if (firstNameList.isEmpty()) {
                indexFirstName.remove(s.getFirstName());
            }
        }
        // removing the university level index
        List<Student> levelList = indexLevel.get(s.getUniversityLevel());
        if (levelList != null) {
            levelList.remove(s);
            if (levelList.isEmpty()) {
                indexLevel.remove(s.getUniversityLevel());
            }
        }
        return true;
    }

    // to remove the student with old details and add with the new
    public void updateIndexes(Student student) {
        deleteStudent(student.getId());
        addStudent(student);
    }

}





