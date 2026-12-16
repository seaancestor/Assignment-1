
public class Course {


    private String courseName;
    private String instructor;
    private Student[] students;


    public Course(String courseName, String instructor, int size) {

        if (courseName == null || courseName.trim().isEmpty()
                || instructor == null || instructor.trim().isEmpty()
                || size <= 0) {
            throw new IllegalArgumentException("Invalid course data");
        }

        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }


    public void addStudent(Student s, int index) {

        if (index < 0 || index >= students.length || s == null) {
            throw new IllegalArgumentException("Invalid student or index");
        }

        students[index] = s;
    }


    public double courseAverageGPA() {

        double sum = 0;
        int count = 0;

        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        return sum / count;
    }


    public Student highestCreditStudent() {

        Student highest = null;

        for (Student s : students) {
            if (s != null) {
                if (highest == null ||
                        s.getCredits() > highest.getCredits()) {
                    highest = s;
                }
            }
        }

        return highest;
    }


    @Override
    public String toString() {

        int count = 0;

        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }

        return "Course: " + courseName
                + "\nInstructor: " + instructor
                + "\nNumber of students: " + count;
    }
}
