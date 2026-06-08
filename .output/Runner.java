public class Runner {
    public static void main(String[] args) {
        Bootcamp bc = new Bootcamp("Software Engineers", "Java Coding", 10);

        bc.hire("Sir Farhan");
        bc.hire("Mr. Zain Khan Tareen");
        bc.hire("Ms. Ayesha");
        bc.hire("Mr. Adnan Ali Memon");

        bc.enroll("Datha sab");
        bc.enroll("Adeel");
        bc.enroll("Hassan Raza");
        bc.enroll("Ali Raza");
        bc.enroll("Umer Farooq");
        bc.enroll("Hamza Tariq");
        bc.enroll("Ammar");
        bc.enroll("Saad Bin Tariq");

        System.out.println("Bootcamp Name: " + bc.name());
        System.out.println("Bootcamp Slogan: " + bc.slogan());
        System.out.println("Teachers: " + bc.teachers());
        System.out.println("Students: " + bc.students());
        System.out.println("Is 'Adeel' enrolled? " + bc.isEnrolled("Adeel"));
        System.out.println("Is 'John Doe' enrolled? " + bc.isEnrolled("John Doe"));
        System.out.println("Student to Teacher Ratio: " + bc.studentToTeacherRatio());
    }
}
