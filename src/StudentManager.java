import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    //add student
    public boolean addStudent(Student student) {
        for (Student s : students) {
            if (s.getId() == student.getId() || s.getName().equalsIgnoreCase(student.getName())) {
                System.out.println("Error: ID or Name already exits!!");
                return false;

            }
        }
        students.add(student);
        System.out.println("student add sccesfully");
        return true;

    }


    //remove student by ID
    public boolean removeStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println("student removed succesfully!");
                return true;

            }
        }
        System.out.println("Student is not found!!");
        return false;
    }

    //update student by id
    public boolean updateStudent(int id, String newName, int newAge, String newGrade) {
        for (Student s : students) {
            if (s.getId() == id) {
                // check if new name conflicts with another student
                for (Student other : students) {
                    if (!other.equals(s) && other.getName().equalsIgnoreCase(newName)) {
                        System.out.println("Error : Name already exists!!");
                        return false;
                    }
                }
                s.setName(newName);
                s.setAge(newAge);
                s.setGrade(newGrade);
                System.out.println("Student updated successfully");
                return true;
            }
        }
        System.out.println("student not found!!");
        return false;
    }

    //display all students
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("no students found");
        } else {
            System.out.println("\n Students list:  ");
            for (Student s : students) {
                System.out.println(s.toString());
            }
        }
    }

    // helper method : find student by ID
    private Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public void studentManager(Student student) {
    }
}
