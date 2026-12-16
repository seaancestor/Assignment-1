
public class Main {
    public static void main(String[] args) {

        Student s1 = new Student("Ali", "001", "IT");

        s1.updateGPA(3.8);
        s1.addCredits(60);

        System.out.println(s1.toString());
        System.out.println("Honors: " + s1.isHonors());
    }
}