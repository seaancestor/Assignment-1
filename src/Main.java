
public class SMain {

    public static void main(String[] args) {


        Student s1 = new Student("Ali", "001", "IT");
        Student s2 = new Student("Dana", "002", "IT");
        Student s3 = new Student("Arman", "003", "IT");
        Student s4 = new Student("Aruzhan", "004", "IT");
        Student s5 = new Student("Dias", "005", "IT");

        s1.updateGPA(3.8);
        s2.updateGPA(3.2);
        s3.updateGPA(3.9);
        s4.updateGPA(3.5);
        s5.updateGPA(2.8);


        s1.addCredits(60);
        s2.addCredits(45);
        s3.addCredits(75);
        s4.addCredits(55);
        s5.addCredits(40);


        Student[] students = {s1, s2, s3, s4, s5};


        System.out.println("=== STUDENT INFORMATION ===");

        for (Student s : students) {
            System.out.println(s.toString());
        }


        Course course = new Course(
                "Programming", "Mr. Smith", 5);


        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }


        System.out.println("\n=== COURSE INFORMATION ===");

        System.out.println(course.toString());

        System.out.printf("Average GPA: %.2f%n",
                course.courseAverageGPA());

        System.out.println("Highest credit student: "
                + course.highestCreditStudent().getName());


        System.out.println("\n=== STUDENT STATISTICS ===");

        System.out.println("Highest GPA student: "
                + getTopStudent(students).getName());

        System.out.println("Number of honors students: "
                + countHonors(students));

        System.out.println("Total credits: "
                + totalCredits(students));

        System.out.println("\n=== ERROR HANDLING TEST ===");

        try {
            s1.updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            s1.addCredits(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            course.addStudent(s1, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    public static Student getTopStudent(Student[] arr) {

        Student top = null;

        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }

        return top;
    }


    public static int countHonors(Student[] arr) {

        int count = 0;

        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }

        return count;
    }


    public static int totalCredits(Student[] arr) {

        int total = 0;

        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }

        return total;
    }
}
