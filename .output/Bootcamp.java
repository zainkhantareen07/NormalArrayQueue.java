import java.util.*;

public class Bootcamp {
    String name;
    String slogan;
    int student_capacity;
    ArrayList<String> teachers;
    ArrayList<String> students;

    public Bootcamp(String name, String slogan, int student_capacity) {
        this.name = name;
        this.slogan = slogan;
        this.student_capacity = student_capacity;
        this.teachers = new ArrayList<>();
        this.students = new ArrayList<>();
    }
    public String name() {
        return this.name;
    }
    public String slogan() {
        return this.slogan;
    }
    public ArrayList<String> teachers() {
        return this.teachers;
    }
    public ArrayList<String> students() {
        return this.students;
}
    public boolean hire(String name){
        this.teachers.add(name);
        return true;
    }
    public boolean enroll(String name){
        if (this.students.size() < this.student_capacity) {
            this.students.add(name);
            return true;
        }
        return false;
    }
        public boolean isEnrolled(String name) {
            return this.students.contains(name);
        }
        public int studentToTeacherRatio() {
            if (this.teachers.size() == 0) {
                return 0;
            }
            return this.students.size() / this.teachers.size();
        }
    }