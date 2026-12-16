void main() {


    class Student {

        // Private fields
        private String name;
        private String id;
        private String major;
        private double gpa;
        private int credits;

        // Constructor
        public Student(String name, String id, String major) {
            setName(name);
            setId(id);
            setMajor(major);
            this.gpa = 0.0;
            this.credits = 0;
        }

        // Getters
        public String getName() {
            return name;
        }

        public String getId() {
            return id;
        }

        public String getMajor() {
            return major;
        }

        public double getGpa() {
            return gpa;
        }

        public int getCredits() {
            return credits;
        }

        // Setters
        public void setName(String name) {
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid name");
            }
            this.name = name;
        }

        public void setId(String id) {
            if (id == null || id.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid ID");
            }
            this.id = id;
        }

        public void setMajor(String major) {
            if (major == null || major.trim().isEmpty()) {
                throw new IllegalArgumentException("Invalid major");
            }
            this.major = major;
        }

        public void setGpa(double gpa) {
            if (gpa >= 0.0 && gpa <= 4.0) {
                this.gpa = gpa;
            } else {
                throw new IllegalArgumentException("Invalid GPA");
            }
        }

        public void setCredits(int credits) {
            if (credits >= 0) {
                this.credits = credits;
            } else {
                throw new IllegalArgumentException("Invalid credits");
            }
        }

        // Add credits
        public void addCredits(int c) {
            if (c < 0) {
                throw new IllegalArgumentException("Invalid credits");
            }
            setCredits(credits + c);
        }

        // Update GPA
        public void updateGPA(double newGPA) {
            setGpa(newGPA);
        }

        // Check honors status
        public boolean isHonors() {
            return gpa >= 3.5;
        }

        // Display student information
        @Override
        public String toString() {
            return "Name: " + name
                    + ", ID: " + id
                    + ", Major: " + major
                    + ", GPA: " + gpa
                    + ", Credits: " + credits;
        }
    }
}
